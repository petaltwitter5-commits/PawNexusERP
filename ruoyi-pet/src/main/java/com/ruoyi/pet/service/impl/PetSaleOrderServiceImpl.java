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
import com.ruoyi.pet.domain.PetCustomer;
import com.ruoyi.pet.domain.PetProduct;
import com.ruoyi.pet.domain.PetSaleOrder;
import com.ruoyi.pet.domain.PetSaleOrderItem;
import com.ruoyi.pet.domain.PetWarehouse;
import com.ruoyi.pet.mapper.PetCustomerMapper;
import com.ruoyi.pet.mapper.PetProductMapper;
import com.ruoyi.pet.mapper.PetSaleOrderMapper;
import com.ruoyi.pet.mapper.PetWarehouseMapper;
import com.ruoyi.pet.service.IPetApprovalLogService;
import com.ruoyi.pet.service.IPetSaleOrderService;

@Service
public class PetSaleOrderServiceImpl implements IPetSaleOrderService
{
    private static final String STATUS_DRAFT = "draft";
    private static final String STATUS_SUBMITTED = "submitted";
    private static final String STATUS_APPROVED = "approved";
    private static final String STATUS_REJECTED = "rejected";
    private static final String APPROVAL_PENDING = "pending";
    private static final String OUTBOUND_PENDING = "pending";
    private static final String BIZ_TYPE_SALE_ORDER = "SALE_ORDER";
    private static final String ACTION_SUBMIT = "submit";
    private static final String ACTION_APPROVE = "approve";
    private static final String ACTION_REJECT = "reject";

    @Autowired
    private PetSaleOrderMapper saleOrderMapper;

    @Autowired
    private PetCustomerMapper customerMapper;

    @Autowired
    private PetProductMapper productMapper;

    @Autowired
    private PetWarehouseMapper warehouseMapper;

    @Autowired
    private IPetApprovalLogService approvalLogService;

    @Override
    public PetSaleOrder selectPetSaleOrderById(Long orderId)
    {
        PetSaleOrder saleOrder = saleOrderMapper.selectPetSaleOrderById(orderId);
        if (StringUtils.isNotNull(saleOrder))
        {
            saleOrder.setItemList(saleOrderMapper.selectPetSaleOrderItemList(orderId));
            saleOrder.setApprovalLogList(approvalLogService.selectPetApprovalLogList(BIZ_TYPE_SALE_ORDER, orderId));
        }
        return saleOrder;
    }

    @Override
    public List<PetSaleOrder> selectPetSaleOrderList(PetSaleOrder saleOrder)
    {
        return saleOrderMapper.selectPetSaleOrderList(saleOrder);
    }

    @Override
    public boolean checkOrderNoUnique(PetSaleOrder saleOrder)
    {
        if (StringUtils.isEmpty(saleOrder.getOrderNo()))
        {
            return true;
        }
        Long orderId = StringUtils.isNull(saleOrder.getOrderId()) ? -1L : saleOrder.getOrderId();
        PetSaleOrder info = saleOrderMapper.checkOrderNoUnique(saleOrder.getOrderNo());
        return StringUtils.isNull(info) || info.getOrderId().longValue() == orderId.longValue();
    }

    @Transactional
    @Override
    public int insertPetSaleOrder(PetSaleOrder saleOrder)
    {
        prepareNewSaleOrder(saleOrder);
        saleOrderMapper.insertPetSaleOrder(saleOrder);
        insertSaleOrderItems(saleOrder);
        return 1;
    }

    @Transactional
    @Override
    public int updatePetSaleOrder(PetSaleOrder saleOrder)
    {
        PetSaleOrder current = getRequiredSaleOrder(saleOrder.getOrderId());
        assertEditable(current);
        prepareExistingSaleOrder(saleOrder, current);
        saleOrderMapper.updatePetSaleOrder(saleOrder);
        saleOrderMapper.deletePetSaleOrderItemByOrderId(saleOrder.getOrderId());
        insertSaleOrderItems(saleOrder);
        return 1;
    }

    @Transactional
    @Override
    public int deletePetSaleOrderByIds(Long[] orderIds, String updateBy)
    {
        for (Long orderId : orderIds)
        {
            assertEditable(getRequiredSaleOrder(orderId));
        }
        saleOrderMapper.deletePetSaleOrderItemByOrderIds(orderIds);
        return saleOrderMapper.deletePetSaleOrderByIds(orderIds, updateBy);
    }

    @Transactional
    @Override
    public int submitPetSaleOrder(Long orderId, String updateBy)
    {
        PetSaleOrder saleOrder = getRequiredSaleOrder(orderId);
        assertEditable(saleOrder);
        List<PetSaleOrderItem> itemList = saleOrderMapper.selectPetSaleOrderItemList(orderId);
        if (itemList == null || itemList.isEmpty())
        {
            throw new ServiceException("销售订单明细不能为空");
        }
        if (StringUtils.isEmpty(saleOrder.getOrderNo()))
        {
            saleOrder.setOrderNo(generateOrderNo());
        }
        if (!checkOrderNoUnique(saleOrder))
        {
            throw new ServiceException("销售单号已存在");
        }
        saleOrder.setItemList(itemList);
        String fromStatus = saleOrder.getApprovalStatus();
        saleOrder.setStatus(STATUS_SUBMITTED);
        saleOrder.setApprovalStatus(APPROVAL_PENDING);
        saleOrder.setReviewById(null);
        saleOrder.setReviewByName(null);
        saleOrder.setReviewTime(null);
        saleOrder.setUpdateBy(updateBy);
        int rows = saleOrderMapper.updatePetSaleOrderStatus(saleOrder);
        if (rows > 0)
        {
            insertApprovalLog(saleOrder, ACTION_SUBMIT, fromStatus, APPROVAL_PENDING, null, updateBy);
        }
        return rows;
    }

    @Transactional
    @Override
    public int approvePetSaleOrder(Long orderId, String updateBy, String opinion)
    {
        PetSaleOrder saleOrder = getRequiredSaleOrder(orderId);
        assertPendingApproval(saleOrder);
        String fromStatus = saleOrder.getApprovalStatus();
        saleOrder.setStatus(STATUS_APPROVED);
        saleOrder.setApprovalStatus(STATUS_APPROVED);
        saleOrder.setReviewById(SecurityUtils.getUserId());
        saleOrder.setReviewByName(getCurrentOperatorName());
        saleOrder.setReviewTime(new Date());
        saleOrder.setUpdateBy(updateBy);
        int rows = saleOrderMapper.updatePetSaleOrderStatus(saleOrder);
        if (rows > 0)
        {
            insertApprovalLog(saleOrder, ACTION_APPROVE, fromStatus, STATUS_APPROVED, opinion, updateBy);
        }
        return rows;
    }

    @Transactional
    @Override
    public int rejectPetSaleOrder(Long orderId, String updateBy, String opinion)
    {
        PetSaleOrder saleOrder = getRequiredSaleOrder(orderId);
        assertPendingApproval(saleOrder);
        opinion = StringUtils.trim(opinion);
        if (StringUtils.isEmpty(opinion))
        {
            throw new ServiceException("驳回原因不能为空");
        }
        String fromStatus = saleOrder.getApprovalStatus();
        saleOrder.setStatus(STATUS_REJECTED);
        saleOrder.setApprovalStatus(STATUS_REJECTED);
        saleOrder.setReviewById(SecurityUtils.getUserId());
        saleOrder.setReviewByName(getCurrentOperatorName());
        saleOrder.setReviewTime(new Date());
        saleOrder.setUpdateBy(updateBy);
        int rows = saleOrderMapper.updatePetSaleOrderStatus(saleOrder);
        if (rows > 0)
        {
            insertApprovalLog(saleOrder, ACTION_REJECT, fromStatus, STATUS_REJECTED, opinion, updateBy);
        }
        return rows;
    }

    private void prepareNewSaleOrder(PetSaleOrder saleOrder)
    {
        if (StringUtils.isEmpty(saleOrder.getOrderNo()))
        {
            saleOrder.setOrderNo(generateOrderNo());
        }
        if (!checkOrderNoUnique(saleOrder))
        {
            throw new ServiceException("销售单号已存在");
        }
        saleOrder.setStatus(STATUS_DRAFT);
        saleOrder.setApprovalStatus(STATUS_DRAFT);
        if (StringUtils.isEmpty(saleOrder.getOutboundStatus()))
        {
            saleOrder.setOutboundStatus(OUTBOUND_PENDING);
        }
        fillHeaderDefaults(saleOrder);
        rebuildOrderAmount(saleOrder);
    }

    private void prepareExistingSaleOrder(PetSaleOrder saleOrder, PetSaleOrder current)
    {
        saleOrder.setOrderNo(current.getOrderNo());
        saleOrder.setStatus(current.getStatus());
        saleOrder.setApprovalStatus(current.getApprovalStatus());
        saleOrder.setOutboundStatus(current.getOutboundStatus());
        saleOrder.setPaidAmount(current.getPaidAmount());
        saleOrder.setReviewById(current.getReviewById());
        saleOrder.setReviewByName(current.getReviewByName());
        saleOrder.setReviewTime(current.getReviewTime());
        if (saleOrder.getOrderDate() == null)
        {
            saleOrder.setOrderDate(current.getOrderDate());
        }
        fillHeaderDefaults(saleOrder);
        rebuildOrderAmount(saleOrder);
    }

    private void fillHeaderDefaults(PetSaleOrder saleOrder)
    {
        if (saleOrder.getOrderDate() == null)
        {
            saleOrder.setOrderDate(DateUtils.getNowDate());
        }
        if (saleOrder.getDiscountAmount() == null)
        {
            saleOrder.setDiscountAmount(BigDecimal.ZERO);
        }
        if (saleOrder.getPaidAmount() == null)
        {
            saleOrder.setPaidAmount(BigDecimal.ZERO);
        }
        fillCustomerInfo(saleOrder);
        fillWarehouseInfo(saleOrder);
        fillSalespersonInfo(saleOrder);
    }

    private void fillCustomerInfo(PetSaleOrder saleOrder)
    {
        PetCustomer customer = customerMapper.selectPetCustomerById(saleOrder.getCustomerId());
        if (StringUtils.isNull(customer))
        {
            throw new ServiceException("客户不存在或已删除");
        }
        saleOrder.setCustomerName(customer.getCustomerName());
    }

    private void fillWarehouseInfo(PetSaleOrder saleOrder)
    {
        if (saleOrder.getWarehouseId() == null)
        {
            saleOrder.setWarehouseName(null);
            return;
        }
        PetWarehouse warehouse = warehouseMapper.selectPetWarehouseById(saleOrder.getWarehouseId());
        if (StringUtils.isNull(warehouse))
        {
            throw new ServiceException("仓库不存在或已删除");
        }
        saleOrder.setWarehouseName(warehouse.getWarehouseName());
    }

    private void fillSalespersonInfo(PetSaleOrder saleOrder)
    {
        if (saleOrder.getSalespersonId() == null)
        {
            saleOrder.setSalespersonId(SecurityUtils.getUserId());
        }
        if (StringUtils.isEmpty(saleOrder.getSalespersonName()))
        {
            saleOrder.setSalespersonName(getCurrentOperatorName());
        }
    }

    private void rebuildOrderAmount(PetSaleOrder saleOrder)
    {
        List<PetSaleOrderItem> itemList = saleOrder.getItemList();
        if (itemList == null || itemList.isEmpty())
        {
            throw new ServiceException("销售订单明细不能为空");
        }
        BigDecimal totalQty = BigDecimal.ZERO;
        BigDecimal totalAmount = BigDecimal.ZERO;
        int lineNo = 1;
        for (PetSaleOrderItem item : itemList)
        {
            fillItemInfo(item, lineNo++);
            totalQty = totalQty.add(item.getQty());
            totalAmount = totalAmount.add(item.getLineAmount());
        }
        BigDecimal orderDiscount = defaultAmount(saleOrder.getDiscountAmount()).setScale(2, RoundingMode.HALF_UP);
        BigDecimal receivableAmount = totalAmount.subtract(orderDiscount).setScale(2, RoundingMode.HALF_UP);
        if (receivableAmount.compareTo(BigDecimal.ZERO) < 0)
        {
            throw new ServiceException("整单优惠不能大于订单金额");
        }
        saleOrder.setTotalQty(totalQty.setScale(3, RoundingMode.HALF_UP));
        saleOrder.setTotalAmount(totalAmount.setScale(2, RoundingMode.HALF_UP));
        saleOrder.setDiscountAmount(orderDiscount);
        saleOrder.setReceivableAmount(receivableAmount);
        saleOrder.setPaidAmount(defaultAmount(saleOrder.getPaidAmount()).setScale(2, RoundingMode.HALF_UP));
    }

    private void fillItemInfo(PetSaleOrderItem item, int lineNo)
    {
        PetProduct product = productMapper.selectPetProductById(item.getProductId());
        if (StringUtils.isNull(product))
        {
            throw new ServiceException("订单明细中存在无效商品");
        }
        if (item.getQty() == null || item.getQty().compareTo(BigDecimal.ZERO) <= 0)
        {
            throw new ServiceException("订单明细销售数量必须大于0");
        }
        item.setLineNo(lineNo);
        item.setProductCode(product.getProductCode());
        item.setProductName(product.getProductName());
        item.setSpecModel(product.getSpecModel());
        item.setUnit(product.getUnit());
        item.setUnitPrice(defaultSalePrice(item.getUnitPrice(), product));
        item.setDiscountAmount(defaultAmount(item.getDiscountAmount()).setScale(2, RoundingMode.HALF_UP));
        item.setTaxRate(defaultAmount(item.getTaxRate()).setScale(2, RoundingMode.HALF_UP));
        item.setTaxAmount(defaultAmount(item.getTaxAmount()).setScale(2, RoundingMode.HALF_UP));
        item.setShippedQty(defaultAmount(item.getShippedQty()).setScale(3, RoundingMode.HALF_UP));
        item.setReturnedQty(defaultAmount(item.getReturnedQty()).setScale(3, RoundingMode.HALF_UP));
        item.setLineAmount(calculateLineAmount(item));
    }

    private BigDecimal defaultSalePrice(BigDecimal unitPrice, PetProduct product)
    {
        if (unitPrice != null)
        {
            return unitPrice.setScale(2, RoundingMode.HALF_UP);
        }
        if (product.getWholesalePrice() != null && product.getWholesalePrice().compareTo(BigDecimal.ZERO) > 0)
        {
            return product.getWholesalePrice().setScale(2, RoundingMode.HALF_UP);
        }
        if (product.getRetailPrice() != null)
        {
            return product.getRetailPrice().setScale(2, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal calculateLineAmount(PetSaleOrderItem item)
    {
        return item.getQty()
            .multiply(item.getUnitPrice())
            .subtract(item.getDiscountAmount())
            .add(item.getTaxAmount())
            .setScale(2, RoundingMode.HALF_UP);
    }

    private void insertSaleOrderItems(PetSaleOrder saleOrder)
    {
        for (PetSaleOrderItem item : saleOrder.getItemList())
        {
            item.setOrderId(saleOrder.getOrderId());
        }
        saleOrderMapper.batchPetSaleOrderItem(saleOrder.getItemList());
    }

    private PetSaleOrder getRequiredSaleOrder(Long orderId)
    {
        PetSaleOrder saleOrder = saleOrderMapper.selectPetSaleOrderById(orderId);
        if (StringUtils.isNull(saleOrder))
        {
            throw new ServiceException("销售订单不存在");
        }
        return saleOrder;
    }

    private void assertEditable(PetSaleOrder saleOrder)
    {
        if (!StringUtils.equalsAny(saleOrder.getApprovalStatus(), STATUS_DRAFT, STATUS_REJECTED))
        {
            throw new ServiceException("当前销售订单状态不允许修改或删除");
        }
    }

    private void assertPendingApproval(PetSaleOrder saleOrder)
    {
        if (!StringUtils.equals(APPROVAL_PENDING, saleOrder.getApprovalStatus()))
        {
            throw new ServiceException("当前销售订单不是待审批状态");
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
        return "SO" + DateUtils.dateTimeNow() + IdUtils.fastSimpleUUID().substring(0, 4).toUpperCase();
    }

    private void insertApprovalLog(PetSaleOrder saleOrder, String action, String fromStatus, String toStatus, String opinion, String updateBy)
    {
        PetApprovalLog approvalLog = new PetApprovalLog();
        approvalLog.setBizType(BIZ_TYPE_SALE_ORDER);
        approvalLog.setBizId(saleOrder.getOrderId());
        approvalLog.setBizNo(saleOrder.getOrderNo());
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
