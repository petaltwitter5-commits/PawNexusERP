package com.ruoyi.pet.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.pet.domain.PetApprovalLog;
import com.ruoyi.pet.domain.PetProduct;
import com.ruoyi.pet.domain.PetPurchaseOrder;
import com.ruoyi.pet.domain.PetPurchaseOrderItem;
import com.ruoyi.pet.domain.PetSupplier;
import com.ruoyi.pet.domain.PetWarehouse;
import com.ruoyi.pet.mapper.PetProductMapper;
import com.ruoyi.pet.mapper.PetPurchaseOrderMapper;
import com.ruoyi.pet.mapper.PetSupplierMapper;
import com.ruoyi.pet.mapper.PetWarehouseMapper;
import com.ruoyi.pet.service.IPetApprovalLogService;
import com.ruoyi.pet.service.IPetPurchaseOrderService;

@Service
public class PetPurchaseOrderServiceImpl implements IPetPurchaseOrderService
{
    private static final String STATUS_DRAFT = "draft";
    private static final String STATUS_SUBMITTED = "submitted";
    private static final String STATUS_APPROVED = "approved";
    private static final String STATUS_REJECTED = "rejected";
    private static final String APPROVAL_PENDING = "pending";
    private static final String RECEIPT_PENDING = "pending";
    private static final String BIZ_TYPE_PURCHASE_ORDER = "PURCHASE_ORDER";
    private static final String ACTION_SUBMIT = "submit";
    private static final String ACTION_APPROVE = "approve";
    private static final String ACTION_REJECT = "reject";

    @Autowired
    private PetPurchaseOrderMapper purchaseOrderMapper;

    @Autowired
    private PetSupplierMapper supplierMapper;

    @Autowired
    private PetProductMapper productMapper;

    @Autowired
    private PetWarehouseMapper warehouseMapper;

    @Autowired
    private IPetApprovalLogService approvalLogService;

    @Override
    public PetPurchaseOrder selectPetPurchaseOrderById(Long orderId)
    {
        PetPurchaseOrder purchaseOrder = purchaseOrderMapper.selectPetPurchaseOrderById(orderId);
        if (StringUtils.isNotNull(purchaseOrder))
        {
            purchaseOrder.setItemList(purchaseOrderMapper.selectPetPurchaseOrderItemList(orderId));
            purchaseOrder.setApprovalLogList(approvalLogService.selectPetApprovalLogList(BIZ_TYPE_PURCHASE_ORDER, orderId));
        }
        return purchaseOrder;
    }

    @Override
    public List<PetPurchaseOrder> selectPetPurchaseOrderList(PetPurchaseOrder purchaseOrder)
    {
        return purchaseOrderMapper.selectPetPurchaseOrderList(purchaseOrder);
    }

    @Override
    public boolean checkOrderNoUnique(PetPurchaseOrder purchaseOrder)
    {
        if (StringUtils.isEmpty(purchaseOrder.getOrderNo()))
        {
            return true;
        }
        Long orderId = StringUtils.isNull(purchaseOrder.getOrderId()) ? -1L : purchaseOrder.getOrderId();
        PetPurchaseOrder info = purchaseOrderMapper.checkOrderNoUnique(purchaseOrder.getOrderNo());
        return StringUtils.isNull(info) || info.getOrderId().longValue() == orderId.longValue();
    }

    @Transactional
    @Override
    public int insertPetPurchaseOrder(PetPurchaseOrder purchaseOrder)
    {
        prepareNewPurchaseOrder(purchaseOrder);
        purchaseOrderMapper.insertPetPurchaseOrder(purchaseOrder);
        insertPurchaseOrderItems(purchaseOrder);
        return 1;
    }

    @Transactional
    @Override
    public int updatePetPurchaseOrder(PetPurchaseOrder purchaseOrder)
    {
        PetPurchaseOrder current = getRequiredPurchaseOrder(purchaseOrder.getOrderId());
        assertEditable(current);
        prepareExistingPurchaseOrder(purchaseOrder, current);
        purchaseOrderMapper.updatePetPurchaseOrder(purchaseOrder);
        purchaseOrderMapper.deletePetPurchaseOrderItemByOrderId(purchaseOrder.getOrderId());
        insertPurchaseOrderItems(purchaseOrder);
        return 1;
    }

    @Transactional
    @Override
    public int deletePetPurchaseOrderByIds(Long[] orderIds, String updateBy)
    {
        for (Long orderId : orderIds)
        {
            assertEditable(getRequiredPurchaseOrder(orderId));
        }
        purchaseOrderMapper.deletePetPurchaseOrderItemByOrderIds(orderIds);
        return purchaseOrderMapper.deletePetPurchaseOrderByIds(orderIds, updateBy);
    }

    @Transactional
    @Override
    public int submitPetPurchaseOrder(Long orderId, String updateBy)
    {
        PetPurchaseOrder purchaseOrder = getRequiredPurchaseOrder(orderId);
        assertEditable(purchaseOrder);
        List<PetPurchaseOrderItem> itemList = purchaseOrderMapper.selectPetPurchaseOrderItemList(orderId);
        if (itemList == null || itemList.isEmpty())
        {
            throw new ServiceException("采购订单明细不能为空");
        }
        if (StringUtils.isEmpty(purchaseOrder.getOrderNo()))
        {
            purchaseOrder.setOrderNo(generateOrderNo());
        }
        if (!checkOrderNoUnique(purchaseOrder))
        {
            throw new ServiceException("采购单号已存在");
        }
        purchaseOrder.setItemList(itemList);
        String fromStatus = purchaseOrder.getApprovalStatus();
        purchaseOrder.setStatus(STATUS_SUBMITTED);
        purchaseOrder.setApprovalStatus(APPROVAL_PENDING);
        purchaseOrder.setReviewById(null);
        purchaseOrder.setReviewByName(null);
        purchaseOrder.setReviewTime(null);
        purchaseOrder.setUpdateBy(updateBy);
        int rows = purchaseOrderMapper.updatePetPurchaseOrderStatus(purchaseOrder);
        if (rows > 0)
        {
            insertApprovalLog(purchaseOrder, ACTION_SUBMIT, fromStatus, APPROVAL_PENDING, null, updateBy);
        }
        return rows;
    }

    @Transactional
    @Override
    public int approvePetPurchaseOrder(Long orderId, String updateBy, String opinion)
    {
        PetPurchaseOrder purchaseOrder = getRequiredPurchaseOrder(orderId);
        assertPendingApproval(purchaseOrder);
        String fromStatus = purchaseOrder.getApprovalStatus();
        purchaseOrder.setStatus(STATUS_APPROVED);
        purchaseOrder.setApprovalStatus(STATUS_APPROVED);
        purchaseOrder.setReviewById(SecurityUtils.getUserId());
        purchaseOrder.setReviewByName(getCurrentOperatorName());
        purchaseOrder.setReviewTime(new Date());
        purchaseOrder.setUpdateBy(updateBy);
        int rows = purchaseOrderMapper.updatePetPurchaseOrderStatus(purchaseOrder);
        if (rows > 0)
        {
            insertApprovalLog(purchaseOrder, ACTION_APPROVE, fromStatus, STATUS_APPROVED, opinion, updateBy);
        }
        return rows;
    }

    @Transactional
    @Override
    public int rejectPetPurchaseOrder(Long orderId, String updateBy, String opinion)
    {
        PetPurchaseOrder purchaseOrder = getRequiredPurchaseOrder(orderId);
        assertPendingApproval(purchaseOrder);
        opinion = StringUtils.trim(opinion);
        if (StringUtils.isEmpty(opinion))
        {
            throw new ServiceException("驳回原因不能为空");
        }
        String fromStatus = purchaseOrder.getApprovalStatus();
        purchaseOrder.setStatus(STATUS_REJECTED);
        purchaseOrder.setApprovalStatus(STATUS_REJECTED);
        purchaseOrder.setReviewById(SecurityUtils.getUserId());
        purchaseOrder.setReviewByName(getCurrentOperatorName());
        purchaseOrder.setReviewTime(new Date());
        purchaseOrder.setUpdateBy(updateBy);
        int rows = purchaseOrderMapper.updatePetPurchaseOrderStatus(purchaseOrder);
        if (rows > 0)
        {
            insertApprovalLog(purchaseOrder, ACTION_REJECT, fromStatus, STATUS_REJECTED, opinion, updateBy);
        }
        return rows;
    }

    private void prepareNewPurchaseOrder(PetPurchaseOrder purchaseOrder)
    {
        if (StringUtils.isEmpty(purchaseOrder.getOrderNo()))
        {
            purchaseOrder.setOrderNo(generateOrderNo());
        }
        if (!checkOrderNoUnique(purchaseOrder))
        {
            throw new ServiceException("采购单号已存在");
        }
        purchaseOrder.setStatus(STATUS_DRAFT);
        purchaseOrder.setApprovalStatus(STATUS_DRAFT);
        if (StringUtils.isEmpty(purchaseOrder.getReceiptStatus()))
        {
            purchaseOrder.setReceiptStatus(RECEIPT_PENDING);
        }
        fillHeaderDefaults(purchaseOrder);
        rebuildOrderAmount(purchaseOrder);
    }

    private void prepareExistingPurchaseOrder(PetPurchaseOrder purchaseOrder, PetPurchaseOrder current)
    {
        purchaseOrder.setOrderNo(current.getOrderNo());
        purchaseOrder.setStatus(current.getStatus());
        purchaseOrder.setApprovalStatus(current.getApprovalStatus());
        purchaseOrder.setReceiptStatus(current.getReceiptStatus());
        purchaseOrder.setPaidAmount(current.getPaidAmount());
        purchaseOrder.setReviewById(current.getReviewById());
        purchaseOrder.setReviewByName(current.getReviewByName());
        purchaseOrder.setReviewTime(current.getReviewTime());
        if (purchaseOrder.getOrderDate() == null)
        {
            purchaseOrder.setOrderDate(current.getOrderDate());
        }
        fillHeaderDefaults(purchaseOrder);
        rebuildOrderAmount(purchaseOrder);
    }

    private void fillHeaderDefaults(PetPurchaseOrder purchaseOrder)
    {
        if (purchaseOrder.getOrderDate() == null)
        {
            purchaseOrder.setOrderDate(DateUtils.getNowDate());
        }
        if (purchaseOrder.getPaidAmount() == null)
        {
            purchaseOrder.setPaidAmount(BigDecimal.ZERO);
        }
        fillSupplierInfo(purchaseOrder);
        fillWarehouseInfo(purchaseOrder);
        fillPurchaserInfo(purchaseOrder);
    }

    private void fillSupplierInfo(PetPurchaseOrder purchaseOrder)
    {
        PetSupplier supplier = supplierMapper.selectPetSupplierById(purchaseOrder.getSupplierId());
        if (StringUtils.isNull(supplier))
        {
            throw new ServiceException("供应商不存在或已删除");
        }
        purchaseOrder.setSupplierName(supplier.getSupplierName());
    }

    private void fillWarehouseInfo(PetPurchaseOrder purchaseOrder)
    {
        if (purchaseOrder.getWarehouseId() == null)
        {
            purchaseOrder.setWarehouseName(null);
            return;
        }
        PetWarehouse warehouse = warehouseMapper.selectPetWarehouseById(purchaseOrder.getWarehouseId());
        if (StringUtils.isNull(warehouse))
        {
            throw new ServiceException("仓库不存在或已删除");
        }
        purchaseOrder.setWarehouseName(warehouse.getWarehouseName());
    }

    private void fillPurchaserInfo(PetPurchaseOrder purchaseOrder)
    {
        if (purchaseOrder.getPurchaserId() == null)
        {
            purchaseOrder.setPurchaserId(SecurityUtils.getUserId());
        }
        if (StringUtils.isEmpty(purchaseOrder.getPurchaserName()))
        {
            purchaseOrder.setPurchaserName(getCurrentOperatorName());
        }
    }

    private void rebuildOrderAmount(PetPurchaseOrder purchaseOrder)
    {
        List<PetPurchaseOrderItem> itemList = purchaseOrder.getItemList();
        if (itemList == null || itemList.isEmpty())
        {
            throw new ServiceException("采购订单明细不能为空");
        }
        BigDecimal totalQty = BigDecimal.ZERO;
        BigDecimal totalAmount = BigDecimal.ZERO;
        int lineNo = 1;
        for (PetPurchaseOrderItem item : itemList)
        {
            fillItemInfo(item, lineNo++);
            totalQty = totalQty.add(item.getQty());
            totalAmount = totalAmount.add(item.getLineAmount());
        }
        BigDecimal paidAmount = defaultAmount(purchaseOrder.getPaidAmount()).setScale(2, RoundingMode.HALF_UP);
        if (paidAmount.compareTo(totalAmount) > 0)
        {
            throw new ServiceException("已付金额不能大于采购金额");
        }
        purchaseOrder.setTotalQty(totalQty.setScale(3, RoundingMode.HALF_UP));
        purchaseOrder.setTotalAmount(totalAmount.setScale(2, RoundingMode.HALF_UP));
        purchaseOrder.setPaidAmount(paidAmount);
    }

    private void fillItemInfo(PetPurchaseOrderItem item, int lineNo)
    {
        PetProduct product = productMapper.selectPetProductById(item.getProductId());
        if (StringUtils.isNull(product))
        {
            throw new ServiceException("订单明细中存在无效商品");
        }
        if (item.getQty() == null || item.getQty().compareTo(BigDecimal.ZERO) <= 0)
        {
            throw new ServiceException("订单明细采购数量必须大于0");
        }
        item.setLineNo(lineNo);
        item.setProductCode(product.getProductCode());
        item.setProductName(product.getProductName());
        item.setSpecModel(product.getSpecModel());
        item.setUnit(product.getUnit());
        item.setUnitPrice(defaultPurchasePrice(item.getUnitPrice(), product));
        item.setTaxRate(defaultAmount(item.getTaxRate()).setScale(2, RoundingMode.HALF_UP));
        item.setTaxAmount(defaultAmount(item.getTaxAmount()).setScale(2, RoundingMode.HALF_UP));
        item.setReceivedQty(defaultAmount(item.getReceivedQty()).setScale(3, RoundingMode.HALF_UP));
        item.setReturnedQty(defaultAmount(item.getReturnedQty()).setScale(3, RoundingMode.HALF_UP));
        item.setLineAmount(calculateLineAmount(item));
    }

    private BigDecimal defaultPurchasePrice(BigDecimal unitPrice, PetProduct product)
    {
        if (unitPrice != null)
        {
            return unitPrice.setScale(2, RoundingMode.HALF_UP);
        }
        if (product.getCostPrice() != null)
        {
            return product.getCostPrice().setScale(2, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal calculateLineAmount(PetPurchaseOrderItem item)
    {
        return item.getQty()
            .multiply(item.getUnitPrice())
            .add(item.getTaxAmount())
            .setScale(2, RoundingMode.HALF_UP);
    }

    private void insertPurchaseOrderItems(PetPurchaseOrder purchaseOrder)
    {
        for (PetPurchaseOrderItem item : purchaseOrder.getItemList())
        {
            item.setOrderId(purchaseOrder.getOrderId());
        }
        purchaseOrderMapper.batchPetPurchaseOrderItem(purchaseOrder.getItemList());
    }

    private PetPurchaseOrder getRequiredPurchaseOrder(Long orderId)
    {
        PetPurchaseOrder purchaseOrder = purchaseOrderMapper.selectPetPurchaseOrderById(orderId);
        if (StringUtils.isNull(purchaseOrder))
        {
            throw new ServiceException("采购订单不存在");
        }
        return purchaseOrder;
    }

    private void assertEditable(PetPurchaseOrder purchaseOrder)
    {
        if (!StringUtils.equalsAny(purchaseOrder.getApprovalStatus(), STATUS_DRAFT, STATUS_REJECTED))
        {
            throw new ServiceException("当前采购订单状态不允许修改或删除");
        }
    }

    private void assertPendingApproval(PetPurchaseOrder purchaseOrder)
    {
        if (!StringUtils.equals(APPROVAL_PENDING, purchaseOrder.getApprovalStatus()))
        {
            throw new ServiceException("当前采购订单不是待审批状态");
        }
    }

    private BigDecimal defaultAmount(BigDecimal value)
    {
        return value == null ? BigDecimal.ZERO : value;
    }

    private String getCurrentOperatorName()
    {
        String nickName = SecurityUtils.getLoginUser().getUser().getNickName();
        return StringUtils.isNotEmpty(nickName) ? nickName : SecurityUtils.getUsername();
    }

    private String generateOrderNo()
    {
        return "PO" + DateUtils.dateTimeNow() + IdUtils.fastSimpleUUID().substring(0, 4).toUpperCase();
    }

    private void insertApprovalLog(PetPurchaseOrder purchaseOrder, String action, String fromStatus, String toStatus, String opinion, String updateBy)
    {
        PetApprovalLog approvalLog = new PetApprovalLog();
        approvalLog.setBizType(BIZ_TYPE_PURCHASE_ORDER);
        approvalLog.setBizId(purchaseOrder.getOrderId());
        approvalLog.setBizNo(purchaseOrder.getOrderNo());
        approvalLog.setAction(action);
        approvalLog.setFromStatus(fromStatus);
        approvalLog.setToStatus(toStatus);
        approvalLog.setOpinion(StringUtils.trim(opinion));
        approvalLog.setApproverId(SecurityUtils.getUserId());
        approvalLog.setApproverName(getCurrentOperatorName());
        approvalLog.setActionTime(new Date());
        approvalLog.setCreateBy(updateBy);
        approvalLogService.insertPetApprovalLog(approvalLog);
    }
}
