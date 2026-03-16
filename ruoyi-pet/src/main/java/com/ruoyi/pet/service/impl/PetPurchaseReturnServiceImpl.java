package com.ruoyi.pet.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.pet.domain.PetPurchaseOrder;
import com.ruoyi.pet.domain.PetPurchaseOrderItem;
import com.ruoyi.pet.domain.PetPurchaseReturn;
import com.ruoyi.pet.domain.PetPurchaseReturnItem;
import com.ruoyi.pet.mapper.PetPurchaseOrderMapper;
import com.ruoyi.pet.mapper.PetPurchaseReturnMapper;
import com.ruoyi.pet.service.IPetPurchaseReturnService;
import com.ruoyi.pet.service.impl.support.PetInventoryLedgerSupport;

@Service
public class PetPurchaseReturnServiceImpl implements IPetPurchaseReturnService
{
    private static final String STATUS_DRAFT = "draft";
    private static final String STATUS_APPROVED = "approved";
    private static final String STATUS_COMPLETED = "completed";
    private static final String APPROVAL_DRAFT = "draft";
    private static final String APPROVAL_APPROVED = "approved";
    private static final String BIZ_TYPE_PURCHASE_RETURN = "PURCHASE_RETURN";

    @Autowired
    private PetPurchaseReturnMapper purchaseReturnMapper;

    @Autowired
    private PetPurchaseOrderMapper purchaseOrderMapper;

    @Autowired
    private PetInventoryLedgerSupport inventoryLedgerSupport;

    @Override
    public PetPurchaseReturn selectPetPurchaseReturnById(Long returnId)
    {
        PetPurchaseReturn purchaseReturn = purchaseReturnMapper.selectPetPurchaseReturnById(returnId);
        if (StringUtils.isNotNull(purchaseReturn))
        {
            purchaseReturn.setItemList(purchaseReturnMapper.selectPetPurchaseReturnItemList(returnId));
        }
        return purchaseReturn;
    }

    @Override
    public List<PetPurchaseReturn> selectPetPurchaseReturnList(PetPurchaseReturn purchaseReturn)
    {
        return purchaseReturnMapper.selectPetPurchaseReturnList(purchaseReturn);
    }

    @Override
    public boolean checkReturnNoUnique(PetPurchaseReturn purchaseReturn)
    {
        if (StringUtils.isEmpty(purchaseReturn.getReturnNo()))
        {
            return true;
        }
        Long returnId = StringUtils.isNull(purchaseReturn.getReturnId()) ? -1L : purchaseReturn.getReturnId();
        PetPurchaseReturn info = purchaseReturnMapper.checkReturnNoUnique(purchaseReturn.getReturnNo());
        return StringUtils.isNull(info) || info.getReturnId().longValue() == returnId.longValue();
    }

    @Transactional
    @Override
    public int insertPetPurchaseReturn(PetPurchaseReturn purchaseReturn)
    {
        prepareNewPurchaseReturn(purchaseReturn);
        purchaseReturnMapper.insertPetPurchaseReturn(purchaseReturn);
        insertPurchaseReturnItems(purchaseReturn);
        return 1;
    }

    @Transactional
    @Override
    public int updatePetPurchaseReturn(PetPurchaseReturn purchaseReturn)
    {
        PetPurchaseReturn current = getRequiredPurchaseReturn(purchaseReturn.getReturnId());
        assertDraft(current);
        prepareExistingPurchaseReturn(purchaseReturn, current);
        purchaseReturnMapper.updatePetPurchaseReturn(purchaseReturn);
        purchaseReturnMapper.deletePetPurchaseReturnItemByReturnId(purchaseReturn.getReturnId());
        insertPurchaseReturnItems(purchaseReturn);
        return 1;
    }

    @Transactional
    @Override
    public int deletePetPurchaseReturnByIds(Long[] returnIds, String updateBy)
    {
        for (Long returnId : returnIds)
        {
            assertDraft(getRequiredPurchaseReturn(returnId));
        }
        purchaseReturnMapper.deletePetPurchaseReturnItemByReturnIds(returnIds);
        return purchaseReturnMapper.deletePetPurchaseReturnByIds(returnIds, updateBy);
    }

    @Transactional
    @Override
    public int approvePetPurchaseReturn(Long returnId, String updateBy)
    {
        PetPurchaseReturn purchaseReturn = getRequiredPurchaseReturnWithItems(returnId);
        assertDraft(purchaseReturn);
        Map<Long, PetPurchaseOrderItem> sourceItemMap = getSourceItemMapByProduct(purchaseReturn.getPurchaseOrderId());
        fillHeaderDefaults(purchaseReturn, getRequiredApprovedPurchaseOrder(purchaseReturn.getPurchaseOrderId()));
        rebuildReturnAmount(purchaseReturn, sourceItemMap);
        purchaseReturn.setUpdateBy(updateBy);
        purchaseReturnMapper.updatePetPurchaseReturn(purchaseReturn);
        purchaseReturnMapper.deletePetPurchaseReturnItemByReturnId(returnId);
        insertPurchaseReturnItems(purchaseReturn);

        purchaseReturn.setStatus(STATUS_APPROVED);
        purchaseReturn.setApprovalStatus(APPROVAL_APPROVED);
        purchaseReturn.setReviewById(SecurityUtils.getUserId());
        purchaseReturn.setReviewByName(getCurrentOperatorName());
        purchaseReturn.setReviewTime(new Date());
        purchaseReturn.setUpdateBy(updateBy);
        purchaseReturnMapper.updatePetPurchaseReturnStatus(purchaseReturn);
        return 1;
    }

    @Transactional
    @Override
    public int outboundPetPurchaseReturn(Long returnId, String updateBy)
    {
        PetPurchaseReturn purchaseReturn = getRequiredPurchaseReturnWithItems(returnId);
        assertApproved(purchaseReturn);
        Map<Long, PetPurchaseOrderItem> sourceItemMap = getSourceItemMapByProduct(purchaseReturn.getPurchaseOrderId());
        Date finishTime = new Date();
        Long operatorId = SecurityUtils.getUserId();
        String operatorName = getCurrentOperatorName();
        for (PetPurchaseReturnItem item : purchaseReturn.getItemList())
        {
            PetPurchaseOrderItem sourceItem = sourceItemMap.get(item.getProductId());
            inventoryLedgerSupport.outbound(BIZ_TYPE_PURCHASE_RETURN, purchaseReturn.getReturnId(),
                purchaseReturn.getReturnNo(), purchaseReturn.getWarehouseId(), item.getProductId(), item.getQty(),
                finishTime, operatorId, operatorName, buildTxnRemark(purchaseReturn.getPurchaseOrderNo(),
                    item.getReason(), purchaseReturn.getRemark()), updateBy);
            BigDecimal returnedQty = normalizeQty(sourceItem.getReturnedQty()).add(normalizeQty(item.getQty()));
            purchaseOrderMapper.updatePetPurchaseOrderItemReturnedQty(sourceItem.getItemId(), returnedQty);
            sourceItem.setReturnedQty(returnedQty);
        }

        purchaseReturn.setStatus(STATUS_COMPLETED);
        purchaseReturn.setUpdateBy(updateBy);
        purchaseReturnMapper.updatePetPurchaseReturnStatus(purchaseReturn);
        return 1;
    }

    private void prepareNewPurchaseReturn(PetPurchaseReturn purchaseReturn)
    {
        if (StringUtils.isEmpty(purchaseReturn.getReturnNo()))
        {
            purchaseReturn.setReturnNo(generateReturnNo());
        }
        if (!checkReturnNoUnique(purchaseReturn))
        {
            throw new ServiceException("退货单号已存在");
        }
        purchaseReturn.setStatus(STATUS_DRAFT);
        purchaseReturn.setApprovalStatus(APPROVAL_DRAFT);
        purchaseReturn.setReviewById(null);
        purchaseReturn.setReviewByName(null);
        purchaseReturn.setReviewTime(null);
        PetPurchaseOrder purchaseOrder = getRequiredApprovedPurchaseOrder(purchaseReturn.getPurchaseOrderId());
        fillHeaderDefaults(purchaseReturn, purchaseOrder);
        rebuildReturnAmount(purchaseReturn, getSourceItemMapByProduct(purchaseOrder.getOrderId()));
    }

    private void prepareExistingPurchaseReturn(PetPurchaseReturn purchaseReturn, PetPurchaseReturn current)
    {
        purchaseReturn.setReturnNo(current.getReturnNo());
        purchaseReturn.setStatus(current.getStatus());
        purchaseReturn.setApprovalStatus(current.getApprovalStatus());
        purchaseReturn.setReviewById(current.getReviewById());
        purchaseReturn.setReviewByName(current.getReviewByName());
        purchaseReturn.setReviewTime(current.getReviewTime());
        if (purchaseReturn.getReturnDate() == null)
        {
            purchaseReturn.setReturnDate(current.getReturnDate());
        }
        PetPurchaseOrder purchaseOrder = getRequiredApprovedPurchaseOrder(purchaseReturn.getPurchaseOrderId());
        fillHeaderDefaults(purchaseReturn, purchaseOrder);
        rebuildReturnAmount(purchaseReturn, getSourceItemMapByProduct(purchaseOrder.getOrderId()));
    }

    private void fillHeaderDefaults(PetPurchaseReturn purchaseReturn, PetPurchaseOrder purchaseOrder)
    {
        if (purchaseReturn.getReturnDate() == null)
        {
            purchaseReturn.setReturnDate(DateUtils.getNowDate());
        }
        if (purchaseOrder.getWarehouseId() == null)
        {
            throw new ServiceException("来源采购订单未设置收货仓库");
        }
        purchaseReturn.setPurchaseOrderNo(purchaseOrder.getOrderNo());
        purchaseReturn.setSupplierId(purchaseOrder.getSupplierId());
        purchaseReturn.setSupplierName(purchaseOrder.getSupplierName());
        purchaseReturn.setWarehouseId(purchaseOrder.getWarehouseId());
        purchaseReturn.setWarehouseName(purchaseOrder.getWarehouseName());
    }

    private void rebuildReturnAmount(PetPurchaseReturn purchaseReturn, Map<Long, PetPurchaseOrderItem> sourceItemMap)
    {
        List<PetPurchaseReturnItem> itemList = purchaseReturn.getItemList();
        if (itemList == null || itemList.isEmpty())
        {
            throw new ServiceException("采购退货明细不能为空");
        }
        BigDecimal totalQty = BigDecimal.ZERO;
        BigDecimal totalAmount = BigDecimal.ZERO;
        int lineNo = 1;
        Set<Long> productIds = new HashSet<>();
        for (PetPurchaseReturnItem item : itemList)
        {
            PetPurchaseOrderItem sourceItem = sourceItemMap.get(item.getProductId());
            if (StringUtils.isNull(sourceItem))
            {
                throw new ServiceException("采购退货明细存在无效的来源采购商品");
            }
            if (!productIds.add(item.getProductId()))
            {
                throw new ServiceException("采购退货明细中存在重复商品");
            }
            BigDecimal returnableQty = normalizeQty(sourceItem.getReceivedQty()).subtract(normalizeQty(sourceItem.getReturnedQty()));
            if (returnableQty.compareTo(BigDecimal.ZERO) <= 0)
            {
                throw new ServiceException("来源采购订单已无可退货数量");
            }
            BigDecimal returnQty = normalizeQty(item.getQty());
            if (returnQty.compareTo(returnableQty) > 0)
            {
                throw new ServiceException("退货数量不能大于来源采购订单剩余可退货数量");
            }
            item.setLineNo(lineNo++);
            item.setProductId(sourceItem.getProductId());
            item.setProductCode(sourceItem.getProductCode());
            item.setProductName(sourceItem.getProductName());
            item.setSpecModel(sourceItem.getSpecModel());
            item.setUnit(sourceItem.getUnit());
            item.setUnitPrice(normalizeAmount(sourceItem.getUnitPrice()));
            item.setQty(returnQty);
            item.setLineAmount(returnQty.multiply(item.getUnitPrice()).setScale(2, RoundingMode.HALF_UP));
            totalQty = totalQty.add(returnQty);
            totalAmount = totalAmount.add(item.getLineAmount());
        }
        purchaseReturn.setTotalQty(totalQty.setScale(3, RoundingMode.HALF_UP));
        purchaseReturn.setTotalAmount(totalAmount.setScale(2, RoundingMode.HALF_UP));
        purchaseReturn.setOffsetApAmount(totalAmount.setScale(2, RoundingMode.HALF_UP));
    }

    private void insertPurchaseReturnItems(PetPurchaseReturn purchaseReturn)
    {
        for (PetPurchaseReturnItem item : purchaseReturn.getItemList())
        {
            item.setReturnId(purchaseReturn.getReturnId());
        }
        purchaseReturnMapper.batchPetPurchaseReturnItem(purchaseReturn.getItemList());
    }

    private PetPurchaseReturn getRequiredPurchaseReturn(Long returnId)
    {
        PetPurchaseReturn purchaseReturn = purchaseReturnMapper.selectPetPurchaseReturnById(returnId);
        if (StringUtils.isNull(purchaseReturn))
        {
            throw new ServiceException("采购退货单不存在");
        }
        return purchaseReturn;
    }

    private PetPurchaseReturn getRequiredPurchaseReturnWithItems(Long returnId)
    {
        PetPurchaseReturn purchaseReturn = selectPetPurchaseReturnById(returnId);
        if (StringUtils.isNull(purchaseReturn))
        {
            throw new ServiceException("采购退货单不存在");
        }
        return purchaseReturn;
    }

    private PetPurchaseOrder getRequiredApprovedPurchaseOrder(Long orderId)
    {
        PetPurchaseOrder purchaseOrder = purchaseOrderMapper.selectPetPurchaseOrderById(orderId);
        if (StringUtils.isNull(purchaseOrder))
        {
            throw new ServiceException("来源采购订单不存在");
        }
        if (!StringUtils.equals(APPROVAL_APPROVED, purchaseOrder.getApprovalStatus()))
        {
            throw new ServiceException("只有已审核采购订单才能生成退货单");
        }
        return purchaseOrder;
    }

    private Map<Long, PetPurchaseOrderItem> getSourceItemMapByProduct(Long orderId)
    {
        List<PetPurchaseOrderItem> sourceItems = purchaseOrderMapper.selectPetPurchaseOrderItemList(orderId);
        if (sourceItems == null || sourceItems.isEmpty())
        {
            throw new ServiceException("来源采购订单明细不能为空");
        }
        Map<Long, PetPurchaseOrderItem> sourceItemMap = new HashMap<>();
        for (PetPurchaseOrderItem sourceItem : sourceItems)
        {
            if (sourceItemMap.containsKey(sourceItem.getProductId()))
            {
                throw new ServiceException("来源采购订单存在重复商品行，暂不支持直接生成采购退货单");
            }
            sourceItemMap.put(sourceItem.getProductId(), sourceItem);
        }
        return sourceItemMap;
    }

    private void assertDraft(PetPurchaseReturn purchaseReturn)
    {
        if (!StringUtils.equals(STATUS_DRAFT, purchaseReturn.getStatus()))
        {
            throw new ServiceException("当前采购退货单状态不允许修改、删除或审核");
        }
    }

    private void assertApproved(PetPurchaseReturn purchaseReturn)
    {
        if (!StringUtils.equals(STATUS_APPROVED, purchaseReturn.getStatus())
            || !StringUtils.equals(APPROVAL_APPROVED, purchaseReturn.getApprovalStatus()))
        {
            throw new ServiceException("只有已审核采购退货单才能执行退货出库");
        }
    }

    private BigDecimal normalizeQty(BigDecimal value)
    {
        return value == null ? BigDecimal.ZERO.setScale(3, RoundingMode.HALF_UP) : value.setScale(3, RoundingMode.HALF_UP);
    }

    private BigDecimal normalizeAmount(BigDecimal value)
    {
        return value == null ? BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP) : value.setScale(2, RoundingMode.HALF_UP);
    }

    private String getCurrentOperatorName()
    {
        String nickName = SecurityUtils.getLoginUser().getUser().getNickName();
        return StringUtils.isNotEmpty(nickName) ? nickName : SecurityUtils.getUsername();
    }

    private String buildTxnRemark(String sourceNo, String reason, String remark)
    {
        StringBuilder builder = new StringBuilder("来源采购单:").append(sourceNo);
        if (StringUtils.isNotEmpty(reason))
        {
            builder.append("，原因:").append(reason);
        }
        if (StringUtils.isNotEmpty(remark))
        {
            builder.append("，备注:").append(remark);
        }
        return builder.toString();
    }

    private String generateReturnNo()
    {
        return "PRT" + DateUtils.dateTimeNow("yyyyMMddHHmmss") + IdUtils.fastSimpleUUID().substring(0, 4).toUpperCase();
    }
}
