package com.ruoyi.pet.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.pet.domain.PetApBill;
import com.ruoyi.pet.domain.PetPaymentOrder;
import com.ruoyi.pet.domain.PetPurchaseOrder;
import com.ruoyi.pet.mapper.PetApBillMapper;
import com.ruoyi.pet.mapper.PetPaymentOrderMapper;
import com.ruoyi.pet.mapper.PetPurchaseOrderMapper;
import com.ruoyi.pet.service.IPetPaymentOrderService;
import com.ruoyi.pet.service.impl.support.PetFinanceSyncSupport;

@Service
public class PetPaymentOrderServiceImpl implements IPetPaymentOrderService
{
    private static final String STATUS_DRAFT = "draft";
    private static final String STATUS_SETTLED = "settled";
    private static final String STATUS_APPROVED = "approved";
    private static final String SOURCE_TYPE_PURCHASE_ORDER = "PURCHASE_ORDER";
    private static final String PAY_METHOD_BANK = "BANK";

    @Autowired
    private PetPaymentOrderMapper paymentOrderMapper;

    @Autowired
    private PetPurchaseOrderMapper purchaseOrderMapper;

    @Autowired
    private PetApBillMapper apBillMapper;

    @Autowired
    private PetFinanceSyncSupport financeSyncSupport;

    @Override
    public PetPaymentOrder selectPetPaymentOrderById(Long paymentId)
    {
        return paymentOrderMapper.selectPetPaymentOrderById(paymentId);
    }

    @Override
    public List<PetPaymentOrder> selectPetPaymentOrderList(PetPaymentOrder paymentOrder)
    {
        return paymentOrderMapper.selectPetPaymentOrderList(paymentOrder);
    }

    @Override
    public boolean checkPaymentNoUnique(PetPaymentOrder paymentOrder)
    {
        if (StringUtils.isEmpty(paymentOrder.getPaymentNo()))
        {
            return true;
        }
        Long paymentId = StringUtils.isNull(paymentOrder.getPaymentId()) ? -1L : paymentOrder.getPaymentId();
        PetPaymentOrder info = paymentOrderMapper.checkPaymentNoUnique(paymentOrder.getPaymentNo());
        return StringUtils.isNull(info) || info.getPaymentId().longValue() == paymentId.longValue();
    }

    @Transactional
    @Override
    public int insertPetPaymentOrder(PetPaymentOrder paymentOrder)
    {
        prepareNewPaymentOrder(paymentOrder);
        return paymentOrderMapper.insertPetPaymentOrder(paymentOrder);
    }

    @Transactional
    @Override
    public int updatePetPaymentOrder(PetPaymentOrder paymentOrder)
    {
        PetPaymentOrder current = getRequiredPaymentOrder(paymentOrder.getPaymentId());
        assertDraft(current);
        prepareExistingPaymentOrder(paymentOrder, current);
        return paymentOrderMapper.updatePetPaymentOrder(paymentOrder);
    }

    @Transactional
    @Override
    public int deletePetPaymentOrderByIds(Long[] paymentIds)
    {
        for (Long paymentId : paymentIds)
        {
            assertDraft(getRequiredPaymentOrder(paymentId));
        }
        return paymentOrderMapper.deletePetPaymentOrderByIds(paymentIds);
    }

    @Transactional
    @Override
    public int settlePetPaymentOrder(Long paymentId, String updateBy)
    {
        PetPaymentOrder paymentOrder = getRequiredPaymentOrder(paymentId);
        assertDraft(paymentOrder);
        financeSyncSupport.syncPayableBillByPurchaseOrder(paymentOrder.getSourceId(), updateBy);
        PetApBill apBill = getOpenApBill(paymentOrder.getSourceId());
        BigDecimal settleAmount = normalizeAmount(paymentOrder.getAmount());
        if (settleAmount.compareTo(BigDecimal.ZERO) <= 0)
        {
            throw new ServiceException("付款金额必须大于0");
        }
        if (settleAmount.compareTo(normalizeAmount(apBill.getBalanceAmount())) > 0)
        {
            throw new ServiceException("付款金额不能大于应付余额");
        }
        paymentOrder.setSettledAmount(settleAmount);
        paymentOrder.setStatus(STATUS_SETTLED);
        paymentOrder.setUpdateBy(updateBy);
        paymentOrderMapper.updatePetPaymentOrderStatus(paymentOrder);
        financeSyncSupport.syncPayableBillByPurchaseOrder(paymentOrder.getSourceId(), updateBy);
        return 1;
    }

    private void prepareNewPaymentOrder(PetPaymentOrder paymentOrder)
    {
        if (StringUtils.isEmpty(paymentOrder.getPaymentNo()))
        {
            paymentOrder.setPaymentNo(generatePaymentNo());
        }
        if (!checkPaymentNoUnique(paymentOrder))
        {
            throw new ServiceException("付款单号已存在");
        }
        paymentOrder.setStatus(STATUS_DRAFT);
        paymentOrder.setSettledAmount(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP));
        fillPaymentSource(paymentOrder);
    }

    private void prepareExistingPaymentOrder(PetPaymentOrder paymentOrder, PetPaymentOrder current)
    {
        paymentOrder.setPaymentNo(current.getPaymentNo());
        paymentOrder.setStatus(current.getStatus());
        paymentOrder.setSettledAmount(current.getSettledAmount());
        if (paymentOrder.getPaymentDate() == null)
        {
            paymentOrder.setPaymentDate(current.getPaymentDate());
        }
        if (StringUtils.isEmpty(paymentOrder.getPayMethod()))
        {
            paymentOrder.setPayMethod(current.getPayMethod());
        }
        fillPaymentSource(paymentOrder);
    }

    private void fillPaymentSource(PetPaymentOrder paymentOrder)
    {
        if (paymentOrder.getSourceId() == null)
        {
            throw new ServiceException("来源采购订单不能为空");
        }
        paymentOrder.setSourceType(SOURCE_TYPE_PURCHASE_ORDER);
        PetPurchaseOrder purchaseOrder = purchaseOrderMapper.selectPetPurchaseOrderById(paymentOrder.getSourceId());
        if (StringUtils.isNull(purchaseOrder))
        {
            throw new ServiceException("来源采购订单不存在");
        }
        if (!StringUtils.equals(STATUS_APPROVED, purchaseOrder.getApprovalStatus()))
        {
            throw new ServiceException("只有已审核采购订单才能生成付款单");
        }
        financeSyncSupport.syncPayableBillByPurchaseOrder(purchaseOrder.getOrderId(), paymentOrder.getUpdateBy());
        PetApBill apBill = getOpenApBill(purchaseOrder.getOrderId());
        BigDecimal balanceAmount = normalizeAmount(apBill.getBalanceAmount());
        if (paymentOrder.getAmount() == null)
        {
            paymentOrder.setAmount(balanceAmount);
        }
        if (normalizeAmount(paymentOrder.getAmount()).compareTo(BigDecimal.ZERO) <= 0)
        {
            throw new ServiceException("付款金额必须大于0");
        }
        if (normalizeAmount(paymentOrder.getAmount()).compareTo(balanceAmount) > 0)
        {
            throw new ServiceException("付款金额不能大于应付余额");
        }
        if (paymentOrder.getPaymentDate() == null)
        {
            paymentOrder.setPaymentDate(DateUtils.getNowDate());
        }
        if (StringUtils.isEmpty(paymentOrder.getPayMethod()))
        {
            paymentOrder.setPayMethod(PAY_METHOD_BANK);
        }
        paymentOrder.setSourceNo(purchaseOrder.getOrderNo());
        paymentOrder.setSupplierId(purchaseOrder.getSupplierId());
        paymentOrder.setSupplierName(purchaseOrder.getSupplierName());
        paymentOrder.setPurchaserId(purchaseOrder.getPurchaserId());
        paymentOrder.setPurchaserName(purchaseOrder.getPurchaserName());
        paymentOrder.setAmount(normalizeAmount(paymentOrder.getAmount()));
    }

    private PetApBill getOpenApBill(Long sourceId)
    {
        PetApBill apBill = apBillMapper.selectPetApBillBySource(SOURCE_TYPE_PURCHASE_ORDER, sourceId);
        if (StringUtils.isNull(apBill) || normalizeAmount(apBill.getBalanceAmount()).compareTo(BigDecimal.ZERO) <= 0)
        {
            throw new ServiceException("当前采购订单没有可核销的应付余额");
        }
        return apBill;
    }

    private PetPaymentOrder getRequiredPaymentOrder(Long paymentId)
    {
        PetPaymentOrder paymentOrder = paymentOrderMapper.selectPetPaymentOrderById(paymentId);
        if (StringUtils.isNull(paymentOrder))
        {
            throw new ServiceException("付款单不存在");
        }
        return paymentOrder;
    }

    private void assertDraft(PetPaymentOrder paymentOrder)
    {
        if (!StringUtils.equals(STATUS_DRAFT, paymentOrder.getStatus()))
        {
            throw new ServiceException("当前付款单状态不允许修改、删除或核销");
        }
    }

    private BigDecimal normalizeAmount(BigDecimal value)
    {
        return value == null ? BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP) : value.setScale(2, RoundingMode.HALF_UP);
    }

    private String generatePaymentNo()
    {
        return "PM" + DateUtils.dateTimeNow("yyyyMMddHHmmss") + IdUtils.fastSimpleUUID().substring(0, 4).toUpperCase();
    }
}
