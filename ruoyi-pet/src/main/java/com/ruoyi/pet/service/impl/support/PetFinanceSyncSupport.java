package com.ruoyi.pet.service.impl.support;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.pet.domain.PetApBill;
import com.ruoyi.pet.domain.PetArBill;
import com.ruoyi.pet.domain.PetPaymentOrder;
import com.ruoyi.pet.domain.PetPurchaseOrder;
import com.ruoyi.pet.domain.PetPurchaseReceipt;
import com.ruoyi.pet.domain.PetPurchaseReturn;
import com.ruoyi.pet.domain.PetReceiptOrder;
import com.ruoyi.pet.domain.PetSaleOrder;
import com.ruoyi.pet.domain.PetSaleReturn;
import com.ruoyi.pet.mapper.PetApBillMapper;
import com.ruoyi.pet.mapper.PetArBillMapper;
import com.ruoyi.pet.mapper.PetPaymentOrderMapper;
import com.ruoyi.pet.mapper.PetPurchaseOrderMapper;
import com.ruoyi.pet.mapper.PetPurchaseReceiptMapper;
import com.ruoyi.pet.mapper.PetPurchaseReturnMapper;
import com.ruoyi.pet.mapper.PetReceiptOrderMapper;
import com.ruoyi.pet.mapper.PetSaleOrderMapper;
import com.ruoyi.pet.mapper.PetSaleReturnMapper;

@Component
public class PetFinanceSyncSupport
{
    private static final String SOURCE_TYPE_SALE_ORDER = "SALE_ORDER";
    private static final String SOURCE_TYPE_PURCHASE_ORDER = "PURCHASE_ORDER";
    private static final String STATUS_APPROVED = "approved";
    private static final String STATUS_COMPLETED = "completed";
    private static final String STATUS_SETTLED = "settled";
    private static final BigDecimal ZERO_AMOUNT = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    @Autowired
    private PetSaleOrderMapper saleOrderMapper;

    @Autowired
    private PetSaleReturnMapper saleReturnMapper;

    @Autowired
    private PetPurchaseOrderMapper purchaseOrderMapper;

    @Autowired
    private PetPurchaseReceiptMapper purchaseReceiptMapper;

    @Autowired
    private PetPurchaseReturnMapper purchaseReturnMapper;

    @Autowired
    private PetReceiptOrderMapper receiptOrderMapper;

    @Autowired
    private PetPaymentOrderMapper paymentOrderMapper;

    @Autowired
    private PetArBillMapper arBillMapper;

    @Autowired
    private PetApBillMapper apBillMapper;

    @Transactional
    public void syncAllReceivableBills()
    {
        List<PetSaleOrder> saleOrders = saleOrderMapper.selectPetSaleOrderList(new PetSaleOrder());
        List<PetSaleReturn> saleReturns = saleReturnMapper.selectPetSaleReturnList(new PetSaleReturn());
        List<PetReceiptOrder> receiptOrders = receiptOrderMapper.selectPetReceiptOrderList(new PetReceiptOrder());
        Map<Long, BigDecimal> returnedAmountMap = new HashMap<>();
        Map<Long, BigDecimal> receiptAmountMap = new HashMap<>();

        for (PetSaleReturn saleReturn : saleReturns)
        {
            if (!StringUtils.equals(STATUS_COMPLETED, saleReturn.getStatus()) || saleReturn.getSaleOrderId() == null)
            {
                continue;
            }
            returnedAmountMap.merge(saleReturn.getSaleOrderId(), normalizeAmount(saleReturn.getOffsetReceivableAmount()), BigDecimal::add);
        }
        for (PetReceiptOrder receiptOrder : receiptOrders)
        {
            if (!StringUtils.equals(STATUS_SETTLED, receiptOrder.getStatus())
                || !StringUtils.equals(SOURCE_TYPE_SALE_ORDER, receiptOrder.getSourceType())
                || receiptOrder.getSourceId() == null)
            {
                continue;
            }
            receiptAmountMap.merge(receiptOrder.getSourceId(), normalizeAmount(receiptOrder.getSettledAmount()), BigDecimal::add);
        }

        Set<Long> activeSourceIds = new HashSet<>();
        for (PetSaleOrder saleOrder : saleOrders)
        {
            BigDecimal settledAmount = normalizeAmount(receiptAmountMap.get(saleOrder.getOrderId()));
            syncSaleOrderPaidAmount(saleOrder, settledAmount, "system");
            if (!StringUtils.equals(STATUS_APPROVED, saleOrder.getApprovalStatus()))
            {
                arBillMapper.deletePetArBillBySource(SOURCE_TYPE_SALE_ORDER, saleOrder.getOrderId());
                continue;
            }
            BigDecimal originalAmount = normalizeAmount(saleOrder.getReceivableAmount())
                .subtract(normalizeAmount(returnedAmountMap.get(saleOrder.getOrderId())));
            if (originalAmount.compareTo(BigDecimal.ZERO) < 0)
            {
                originalAmount = ZERO_AMOUNT;
            }
            if (originalAmount.compareTo(BigDecimal.ZERO) <= 0 && settledAmount.compareTo(BigDecimal.ZERO) <= 0)
            {
                arBillMapper.deletePetArBillBySource(SOURCE_TYPE_SALE_ORDER, saleOrder.getOrderId());
                continue;
            }
            upsertArBill(saleOrder, originalAmount, settledAmount, "system");
            activeSourceIds.add(saleOrder.getOrderId());
        }

        List<PetArBill> currentBills = arBillMapper.selectPetArBillList(new PetArBill());
        for (PetArBill arBill : currentBills)
        {
            if (StringUtils.equals(SOURCE_TYPE_SALE_ORDER, arBill.getSourceType())
                && (arBill.getSourceId() == null || !activeSourceIds.contains(arBill.getSourceId())))
            {
                arBillMapper.deletePetArBillBySource(arBill.getSourceType(), arBill.getSourceId());
            }
        }
    }

    @Transactional
    public void syncAllPayableBills()
    {
        List<PetPurchaseOrder> purchaseOrders = purchaseOrderMapper.selectPetPurchaseOrderList(new PetPurchaseOrder());
        List<PetPurchaseReceipt> purchaseReceipts = purchaseReceiptMapper.selectPetPurchaseReceiptList(new PetPurchaseReceipt());
        List<PetPurchaseReturn> purchaseReturns = purchaseReturnMapper.selectPetPurchaseReturnList(new PetPurchaseReturn());
        List<PetPaymentOrder> paymentOrders = paymentOrderMapper.selectPetPaymentOrderList(new PetPaymentOrder());
        Map<Long, BigDecimal> receiptAmountMap = new HashMap<>();
        Map<Long, BigDecimal> returnedAmountMap = new HashMap<>();
        Map<Long, BigDecimal> paymentAmountMap = new HashMap<>();

        for (PetPurchaseReceipt purchaseReceipt : purchaseReceipts)
        {
            if (!StringUtils.equals(STATUS_COMPLETED, purchaseReceipt.getStatus()) || purchaseReceipt.getPurchaseOrderId() == null)
            {
                continue;
            }
            receiptAmountMap.merge(purchaseReceipt.getPurchaseOrderId(), normalizeAmount(purchaseReceipt.getApAmount()), BigDecimal::add);
        }
        for (PetPurchaseReturn purchaseReturn : purchaseReturns)
        {
            if (!StringUtils.equals(STATUS_COMPLETED, purchaseReturn.getStatus()) || purchaseReturn.getPurchaseOrderId() == null)
            {
                continue;
            }
            returnedAmountMap.merge(purchaseReturn.getPurchaseOrderId(), normalizeAmount(purchaseReturn.getOffsetApAmount()), BigDecimal::add);
        }
        for (PetPaymentOrder paymentOrder : paymentOrders)
        {
            if (!StringUtils.equals(STATUS_SETTLED, paymentOrder.getStatus())
                || !StringUtils.equals(SOURCE_TYPE_PURCHASE_ORDER, paymentOrder.getSourceType())
                || paymentOrder.getSourceId() == null)
            {
                continue;
            }
            paymentAmountMap.merge(paymentOrder.getSourceId(), normalizeAmount(paymentOrder.getSettledAmount()), BigDecimal::add);
        }

        Set<Long> activeSourceIds = new HashSet<>();
        for (PetPurchaseOrder purchaseOrder : purchaseOrders)
        {
            BigDecimal settledAmount = normalizeAmount(paymentAmountMap.get(purchaseOrder.getOrderId()));
            syncPurchaseOrderPaidAmount(purchaseOrder, settledAmount, "system");
            if (!StringUtils.equals(STATUS_APPROVED, purchaseOrder.getApprovalStatus()))
            {
                apBillMapper.deletePetApBillBySource(SOURCE_TYPE_PURCHASE_ORDER, purchaseOrder.getOrderId());
                continue;
            }
            BigDecimal originalAmount = normalizeAmount(receiptAmountMap.get(purchaseOrder.getOrderId()))
                .subtract(normalizeAmount(returnedAmountMap.get(purchaseOrder.getOrderId())));
            if (originalAmount.compareTo(BigDecimal.ZERO) < 0)
            {
                originalAmount = ZERO_AMOUNT;
            }
            if (originalAmount.compareTo(BigDecimal.ZERO) <= 0 && settledAmount.compareTo(BigDecimal.ZERO) <= 0)
            {
                apBillMapper.deletePetApBillBySource(SOURCE_TYPE_PURCHASE_ORDER, purchaseOrder.getOrderId());
                continue;
            }
            upsertApBill(purchaseOrder, originalAmount, settledAmount, "system", findLatestReceiptDate(purchaseReceipts, purchaseOrder.getOrderId()));
            activeSourceIds.add(purchaseOrder.getOrderId());
        }

        List<PetApBill> currentBills = apBillMapper.selectPetApBillList(new PetApBill());
        for (PetApBill apBill : currentBills)
        {
            if (StringUtils.equals(SOURCE_TYPE_PURCHASE_ORDER, apBill.getSourceType())
                && (apBill.getSourceId() == null || !activeSourceIds.contains(apBill.getSourceId())))
            {
                apBillMapper.deletePetApBillBySource(apBill.getSourceType(), apBill.getSourceId());
            }
        }
    }

    @Transactional
    public void syncReceivableBillBySaleOrder(Long orderId, String updateBy)
    {
        if (orderId == null)
        {
            return;
        }
        PetSaleOrder saleOrder = saleOrderMapper.selectPetSaleOrderById(orderId);
        if (StringUtils.isNull(saleOrder))
        {
            arBillMapper.deletePetArBillBySource(SOURCE_TYPE_SALE_ORDER, orderId);
            return;
        }
        BigDecimal returnedAmount = ZERO_AMOUNT;
        List<PetSaleReturn> saleReturns = saleReturnMapper.selectPetSaleReturnList(new PetSaleReturn());
        for (PetSaleReturn saleReturn : saleReturns)
        {
            if (orderId.equals(saleReturn.getSaleOrderId()) && StringUtils.equals(STATUS_COMPLETED, saleReturn.getStatus()))
            {
                returnedAmount = returnedAmount.add(normalizeAmount(saleReturn.getOffsetReceivableAmount()));
            }
        }
        BigDecimal settledAmount = ZERO_AMOUNT;
        List<PetReceiptOrder> receiptOrders = receiptOrderMapper.selectPetReceiptOrderList(new PetReceiptOrder());
        for (PetReceiptOrder receiptOrder : receiptOrders)
        {
            if (orderId.equals(receiptOrder.getSourceId())
                && StringUtils.equals(SOURCE_TYPE_SALE_ORDER, receiptOrder.getSourceType())
                && StringUtils.equals(STATUS_SETTLED, receiptOrder.getStatus()))
            {
                settledAmount = settledAmount.add(normalizeAmount(receiptOrder.getSettledAmount()));
            }
        }
        syncSaleOrderPaidAmount(saleOrder, settledAmount, updateBy);
        if (!StringUtils.equals(STATUS_APPROVED, saleOrder.getApprovalStatus()))
        {
            arBillMapper.deletePetArBillBySource(SOURCE_TYPE_SALE_ORDER, orderId);
            return;
        }
        BigDecimal originalAmount = normalizeAmount(saleOrder.getReceivableAmount()).subtract(returnedAmount);
        if (originalAmount.compareTo(BigDecimal.ZERO) < 0)
        {
            originalAmount = ZERO_AMOUNT;
        }
        if (originalAmount.compareTo(BigDecimal.ZERO) <= 0 && settledAmount.compareTo(BigDecimal.ZERO) <= 0)
        {
            arBillMapper.deletePetArBillBySource(SOURCE_TYPE_SALE_ORDER, orderId);
            return;
        }
        upsertArBill(saleOrder, originalAmount, settledAmount, updateBy);
    }

    @Transactional
    public void syncPayableBillByPurchaseOrder(Long orderId, String updateBy)
    {
        if (orderId == null)
        {
            return;
        }
        PetPurchaseOrder purchaseOrder = purchaseOrderMapper.selectPetPurchaseOrderById(orderId);
        if (StringUtils.isNull(purchaseOrder))
        {
            apBillMapper.deletePetApBillBySource(SOURCE_TYPE_PURCHASE_ORDER, orderId);
            return;
        }
        BigDecimal receiptAmount = ZERO_AMOUNT;
        Date latestReceiptDate = purchaseOrder.getOrderDate();
        List<PetPurchaseReceipt> purchaseReceipts = purchaseReceiptMapper.selectPetPurchaseReceiptList(new PetPurchaseReceipt());
        for (PetPurchaseReceipt purchaseReceipt : purchaseReceipts)
        {
            if (orderId.equals(purchaseReceipt.getPurchaseOrderId()) && StringUtils.equals(STATUS_COMPLETED, purchaseReceipt.getStatus()))
            {
                receiptAmount = receiptAmount.add(normalizeAmount(purchaseReceipt.getApAmount()));
                if (latestReceiptDate == null || purchaseReceipt.getReceiptDate().after(latestReceiptDate))
                {
                    latestReceiptDate = purchaseReceipt.getReceiptDate();
                }
            }
        }
        BigDecimal returnedAmount = ZERO_AMOUNT;
        List<PetPurchaseReturn> purchaseReturns = purchaseReturnMapper.selectPetPurchaseReturnList(new PetPurchaseReturn());
        for (PetPurchaseReturn purchaseReturn : purchaseReturns)
        {
            if (orderId.equals(purchaseReturn.getPurchaseOrderId()) && StringUtils.equals(STATUS_COMPLETED, purchaseReturn.getStatus()))
            {
                returnedAmount = returnedAmount.add(normalizeAmount(purchaseReturn.getOffsetApAmount()));
            }
        }
        BigDecimal settledAmount = ZERO_AMOUNT;
        List<PetPaymentOrder> paymentOrders = paymentOrderMapper.selectPetPaymentOrderList(new PetPaymentOrder());
        for (PetPaymentOrder paymentOrder : paymentOrders)
        {
            if (orderId.equals(paymentOrder.getSourceId())
                && StringUtils.equals(SOURCE_TYPE_PURCHASE_ORDER, paymentOrder.getSourceType())
                && StringUtils.equals(STATUS_SETTLED, paymentOrder.getStatus()))
            {
                settledAmount = settledAmount.add(normalizeAmount(paymentOrder.getSettledAmount()));
            }
        }
        syncPurchaseOrderPaidAmount(purchaseOrder, settledAmount, updateBy);
        if (!StringUtils.equals(STATUS_APPROVED, purchaseOrder.getApprovalStatus()))
        {
            apBillMapper.deletePetApBillBySource(SOURCE_TYPE_PURCHASE_ORDER, orderId);
            return;
        }
        BigDecimal originalAmount = receiptAmount.subtract(returnedAmount);
        if (originalAmount.compareTo(BigDecimal.ZERO) < 0)
        {
            originalAmount = ZERO_AMOUNT;
        }
        if (originalAmount.compareTo(BigDecimal.ZERO) <= 0 && settledAmount.compareTo(BigDecimal.ZERO) <= 0)
        {
            apBillMapper.deletePetApBillBySource(SOURCE_TYPE_PURCHASE_ORDER, orderId);
            return;
        }
        upsertApBill(purchaseOrder, originalAmount, settledAmount, updateBy, latestReceiptDate);
    }

    private void syncSaleOrderPaidAmount(PetSaleOrder saleOrder, BigDecimal paidAmount, String updateBy)
    {
        BigDecimal normalizedPaid = normalizeAmount(paidAmount);
        if (normalizeAmount(saleOrder.getPaidAmount()).compareTo(normalizedPaid) == 0)
        {
            return;
        }
        saleOrder.setPaidAmount(normalizedPaid);
        saleOrder.setUpdateBy(getOperator(updateBy));
        saleOrderMapper.updatePetSaleOrder(saleOrder);
    }

    private void syncPurchaseOrderPaidAmount(PetPurchaseOrder purchaseOrder, BigDecimal paidAmount, String updateBy)
    {
        BigDecimal normalizedPaid = normalizeAmount(paidAmount);
        if (normalizeAmount(purchaseOrder.getPaidAmount()).compareTo(normalizedPaid) == 0)
        {
            return;
        }
        purchaseOrder.setPaidAmount(normalizedPaid);
        purchaseOrder.setUpdateBy(getOperator(updateBy));
        purchaseOrderMapper.updatePetPurchaseOrder(purchaseOrder);
    }

    private void upsertArBill(PetSaleOrder saleOrder, BigDecimal originalAmount, BigDecimal settledAmount, String updateBy)
    {
        PetArBill arBill = arBillMapper.selectPetArBillBySource(SOURCE_TYPE_SALE_ORDER, saleOrder.getOrderId());
        BigDecimal balanceAmount = originalAmount.subtract(settledAmount);
        if (balanceAmount.compareTo(BigDecimal.ZERO) < 0)
        {
            balanceAmount = ZERO_AMOUNT;
        }
        BigDecimal displaySettled = originalAmount.compareTo(settledAmount) < 0 ? originalAmount : settledAmount;
        if (StringUtils.isNull(arBill))
        {
            arBill = new PetArBill();
            arBill.setBillNo(generateBillNo("AR"));
            arBill.setCreateBy(getOperator(updateBy));
            arBill.setSourceType(SOURCE_TYPE_SALE_ORDER);
            arBill.setSourceId(saleOrder.getOrderId());
        }
        arBill.setSourceNo(saleOrder.getOrderNo());
        arBill.setCustomerId(saleOrder.getCustomerId());
        arBill.setCustomerName(saleOrder.getCustomerName());
        arBill.setBillDate(saleOrder.getOrderDate());
        arBill.setDueDate((Date) DateUtils.addDays(saleOrder.getOrderDate(), 30));
        arBill.setOriginalAmount(normalizeAmount(originalAmount));
        arBill.setSettledAmount(normalizeAmount(displaySettled));
        arBill.setBalanceAmount(normalizeAmount(balanceAmount));
        arBill.setStatus(resolveBillStatus(balanceAmount, settledAmount));
        arBill.setUpdateBy(getOperator(updateBy));
        if (arBill.getBillId() == null)
        {
            arBillMapper.insertPetArBill(arBill);
        }
        else
        {
            arBillMapper.updatePetArBill(arBill);
        }
    }

    private void upsertApBill(PetPurchaseOrder purchaseOrder, BigDecimal originalAmount, BigDecimal settledAmount, String updateBy, Date billDate)
    {
        PetApBill apBill = apBillMapper.selectPetApBillBySource(SOURCE_TYPE_PURCHASE_ORDER, purchaseOrder.getOrderId());
        BigDecimal balanceAmount = originalAmount.subtract(settledAmount);
        if (balanceAmount.compareTo(BigDecimal.ZERO) < 0)
        {
            balanceAmount = ZERO_AMOUNT;
        }
        BigDecimal displaySettled = originalAmount.compareTo(settledAmount) < 0 ? originalAmount : settledAmount;
        Date actualBillDate = billDate == null ? purchaseOrder.getOrderDate() : billDate;
        if (StringUtils.isNull(apBill))
        {
            apBill = new PetApBill();
            apBill.setBillNo(generateBillNo("AP"));
            apBill.setCreateBy(getOperator(updateBy));
            apBill.setSourceType(SOURCE_TYPE_PURCHASE_ORDER);
            apBill.setSourceId(purchaseOrder.getOrderId());
        }
        apBill.setSourceNo(purchaseOrder.getOrderNo());
        apBill.setSupplierId(purchaseOrder.getSupplierId());
        apBill.setSupplierName(purchaseOrder.getSupplierName());
        apBill.setBillDate(actualBillDate);
        apBill.setDueDate((Date) DateUtils.addDays(actualBillDate, 30));
        apBill.setOriginalAmount(normalizeAmount(originalAmount));
        apBill.setSettledAmount(normalizeAmount(displaySettled));
        apBill.setBalanceAmount(normalizeAmount(balanceAmount));
        apBill.setStatus(resolveBillStatus(balanceAmount, settledAmount));
        apBill.setUpdateBy(getOperator(updateBy));
        if (apBill.getBillId() == null)
        {
            apBillMapper.insertPetApBill(apBill);
        }
        else
        {
            apBillMapper.updatePetApBill(apBill);
        }
    }

    private Date findLatestReceiptDate(List<PetPurchaseReceipt> purchaseReceipts, Long orderId)
    {
        Date latestReceiptDate = null;
        for (PetPurchaseReceipt purchaseReceipt : purchaseReceipts)
        {
            if (orderId.equals(purchaseReceipt.getPurchaseOrderId()) && StringUtils.equals(STATUS_COMPLETED, purchaseReceipt.getStatus()))
            {
                if (latestReceiptDate == null || purchaseReceipt.getReceiptDate().after(latestReceiptDate))
                {
                    latestReceiptDate = purchaseReceipt.getReceiptDate();
                }
            }
        }
        return latestReceiptDate;
    }

    private String resolveBillStatus(BigDecimal balanceAmount, BigDecimal settledAmount)
    {
        if (balanceAmount.compareTo(BigDecimal.ZERO) <= 0)
        {
            return "closed";
        }
        return settledAmount.compareTo(BigDecimal.ZERO) > 0 ? "partial" : "open";
    }

    private String generateBillNo(String prefix)
    {
        return prefix + DateUtils.dateTimeNow("yyyyMMddHHmmss") + IdUtils.fastSimpleUUID().substring(0, 4).toUpperCase();
    }

    private String getOperator(String updateBy)
    {
        return StringUtils.isNotEmpty(updateBy) ? updateBy : "system";
    }

    private BigDecimal normalizeAmount(BigDecimal value)
    {
        return value == null ? ZERO_AMOUNT : value.setScale(2, RoundingMode.HALF_UP);
    }
}
