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
import com.ruoyi.pet.domain.PetProduct;
import com.ruoyi.pet.domain.PetSaleOrder;
import com.ruoyi.pet.domain.PetSaleOrderItem;
import com.ruoyi.pet.domain.PetSaleReturn;
import com.ruoyi.pet.domain.PetSaleReturnItem;
import com.ruoyi.pet.domain.PetStock;
import com.ruoyi.pet.mapper.PetProductMapper;
import com.ruoyi.pet.mapper.PetSaleOrderMapper;
import com.ruoyi.pet.mapper.PetSaleReturnMapper;
import com.ruoyi.pet.mapper.PetStockMapper;
import com.ruoyi.pet.service.IPetSaleReturnService;
import com.ruoyi.pet.service.impl.support.PetInventoryLedgerSupport;

@Service
public class PetSaleReturnServiceImpl implements IPetSaleReturnService
{
    private static final String STATUS_DRAFT = "draft";
    private static final String STATUS_APPROVED = "approved";
    private static final String STATUS_COMPLETED = "completed";
    private static final String APPROVAL_DRAFT = "draft";
    private static final String APPROVAL_APPROVED = "approved";
    private static final String BIZ_TYPE_SALE_RETURN = "SALE_RETURN";

    @Autowired
    private PetSaleReturnMapper saleReturnMapper;

    @Autowired
    private PetSaleOrderMapper saleOrderMapper;

    @Autowired
    private PetStockMapper stockMapper;

    @Autowired
    private PetProductMapper productMapper;

    @Autowired
    private PetInventoryLedgerSupport inventoryLedgerSupport;

    @Override
    public PetSaleReturn selectPetSaleReturnById(Long returnId)
    {
        PetSaleReturn saleReturn = saleReturnMapper.selectPetSaleReturnById(returnId);
        if (StringUtils.isNotNull(saleReturn))
        {
            saleReturn.setItemList(saleReturnMapper.selectPetSaleReturnItemList(returnId));
        }
        return saleReturn;
    }

    @Override
    public List<PetSaleReturn> selectPetSaleReturnList(PetSaleReturn saleReturn)
    {
        return saleReturnMapper.selectPetSaleReturnList(saleReturn);
    }

    @Override
    public boolean checkReturnNoUnique(PetSaleReturn saleReturn)
    {
        if (StringUtils.isEmpty(saleReturn.getReturnNo()))
        {
            return true;
        }
        Long returnId = StringUtils.isNull(saleReturn.getReturnId()) ? -1L : saleReturn.getReturnId();
        PetSaleReturn info = saleReturnMapper.checkReturnNoUnique(saleReturn.getReturnNo());
        return StringUtils.isNull(info) || info.getReturnId().longValue() == returnId.longValue();
    }

    @Transactional
    @Override
    public int insertPetSaleReturn(PetSaleReturn saleReturn)
    {
        prepareNewSaleReturn(saleReturn);
        saleReturnMapper.insertPetSaleReturn(saleReturn);
        insertSaleReturnItems(saleReturn);
        return 1;
    }

    @Transactional
    @Override
    public int updatePetSaleReturn(PetSaleReturn saleReturn)
    {
        PetSaleReturn current = getRequiredSaleReturn(saleReturn.getReturnId());
        assertDraft(current);
        prepareExistingSaleReturn(saleReturn, current);
        saleReturnMapper.updatePetSaleReturn(saleReturn);
        saleReturnMapper.deletePetSaleReturnItemByReturnId(saleReturn.getReturnId());
        insertSaleReturnItems(saleReturn);
        return 1;
    }

    @Transactional
    @Override
    public int deletePetSaleReturnByIds(Long[] returnIds, String updateBy)
    {
        for (Long returnId : returnIds)
        {
            assertDraft(getRequiredSaleReturn(returnId));
        }
        saleReturnMapper.deletePetSaleReturnItemByReturnIds(returnIds);
        return saleReturnMapper.deletePetSaleReturnByIds(returnIds, updateBy);
    }

    @Transactional
    @Override
    public int approvePetSaleReturn(Long returnId, String updateBy)
    {
        PetSaleReturn saleReturn = getRequiredSaleReturnWithItems(returnId);
        assertDraft(saleReturn);
        Map<Long, PetSaleOrderItem> sourceItemMap = getSourceItemMap(saleReturn.getSaleOrderId());
        fillHeaderDefaults(saleReturn, getRequiredApprovedSaleOrder(saleReturn.getSaleOrderId()));
        rebuildReturnAmount(saleReturn, sourceItemMap);
        saleReturn.setUpdateBy(updateBy);
        saleReturnMapper.updatePetSaleReturn(saleReturn);
        saleReturnMapper.deletePetSaleReturnItemByReturnId(returnId);
        insertSaleReturnItems(saleReturn);

        saleReturn.setStatus(STATUS_APPROVED);
        saleReturn.setApprovalStatus(APPROVAL_APPROVED);
        saleReturn.setReviewById(SecurityUtils.getUserId());
        saleReturn.setReviewByName(getCurrentOperatorName());
        saleReturn.setReviewTime(new Date());
        saleReturn.setUpdateBy(updateBy);
        saleReturnMapper.updatePetSaleReturnStatus(saleReturn);
        return 1;
    }

    @Transactional
    @Override
    public int inboundPetSaleReturn(Long returnId, String updateBy)
    {
        PetSaleReturn saleReturn = getRequiredSaleReturnWithItems(returnId);
        assertApproved(saleReturn);
        Map<Long, PetSaleOrderItem> sourceItemMap = getSourceItemMap(saleReturn.getSaleOrderId());
        Date finishTime = new Date();
        Long operatorId = SecurityUtils.getUserId();
        String operatorName = getCurrentOperatorName();
        for (PetSaleReturnItem item : saleReturn.getItemList())
        {
            PetSaleOrderItem sourceItem = sourceItemMap.get(item.getSaleOrderItemId());
            BigDecimal unitCost = resolveInboundUnitCost(saleReturn.getWarehouseId(), item.getProductId());
            inventoryLedgerSupport.inbound(BIZ_TYPE_SALE_RETURN, saleReturn.getReturnId(), saleReturn.getReturnNo(),
                saleReturn.getWarehouseId(), item.getProductId(), item.getQty(), unitCost, finishTime, operatorId,
                operatorName, buildTxnRemark(saleReturn.getSaleOrderNo(), item.getReason(), saleReturn.getRemark()),
                updateBy);
            BigDecimal returnedQty = normalizeQty(sourceItem.getReturnedQty()).add(normalizeQty(item.getQty()));
            saleOrderMapper.updatePetSaleOrderItemReturnedQty(sourceItem.getItemId(), returnedQty);
            sourceItem.setReturnedQty(returnedQty);
        }

        saleReturn.setStatus(STATUS_COMPLETED);
        saleReturn.setUpdateBy(updateBy);
        saleReturnMapper.updatePetSaleReturnStatus(saleReturn);
        return 1;
    }

    private void prepareNewSaleReturn(PetSaleReturn saleReturn)
    {
        if (StringUtils.isEmpty(saleReturn.getReturnNo()))
        {
            saleReturn.setReturnNo(generateReturnNo());
        }
        if (!checkReturnNoUnique(saleReturn))
        {
            throw new ServiceException("退货单号已存在");
        }
        saleReturn.setStatus(STATUS_DRAFT);
        saleReturn.setApprovalStatus(APPROVAL_DRAFT);
        saleReturn.setReviewById(null);
        saleReturn.setReviewByName(null);
        saleReturn.setReviewTime(null);
        PetSaleOrder saleOrder = getRequiredApprovedSaleOrder(saleReturn.getSaleOrderId());
        fillHeaderDefaults(saleReturn, saleOrder);
        rebuildReturnAmount(saleReturn, getSourceItemMap(saleOrder.getOrderId()));
    }

    private void prepareExistingSaleReturn(PetSaleReturn saleReturn, PetSaleReturn current)
    {
        saleReturn.setReturnNo(current.getReturnNo());
        saleReturn.setStatus(current.getStatus());
        saleReturn.setApprovalStatus(current.getApprovalStatus());
        saleReturn.setReviewById(current.getReviewById());
        saleReturn.setReviewByName(current.getReviewByName());
        saleReturn.setReviewTime(current.getReviewTime());
        if (saleReturn.getReturnDate() == null)
        {
            saleReturn.setReturnDate(current.getReturnDate());
        }
        PetSaleOrder saleOrder = getRequiredApprovedSaleOrder(saleReturn.getSaleOrderId());
        fillHeaderDefaults(saleReturn, saleOrder);
        rebuildReturnAmount(saleReturn, getSourceItemMap(saleOrder.getOrderId()));
    }

    private void fillHeaderDefaults(PetSaleReturn saleReturn, PetSaleOrder saleOrder)
    {
        if (saleReturn.getReturnDate() == null)
        {
            saleReturn.setReturnDate(DateUtils.getNowDate());
        }
        if (saleOrder.getWarehouseId() == null)
        {
            throw new ServiceException("来源销售订单未设置发货仓库");
        }
        saleReturn.setSaleOrderNo(saleOrder.getOrderNo());
        saleReturn.setCustomerId(saleOrder.getCustomerId());
        saleReturn.setCustomerName(saleOrder.getCustomerName());
        saleReturn.setWarehouseId(saleOrder.getWarehouseId());
        saleReturn.setWarehouseName(saleOrder.getWarehouseName());
    }

    private void rebuildReturnAmount(PetSaleReturn saleReturn, Map<Long, PetSaleOrderItem> sourceItemMap)
    {
        List<PetSaleReturnItem> itemList = saleReturn.getItemList();
        if (itemList == null || itemList.isEmpty())
        {
            throw new ServiceException("销售退货明细不能为空");
        }
        BigDecimal totalQty = BigDecimal.ZERO;
        BigDecimal totalAmount = BigDecimal.ZERO;
        int lineNo = 1;
        Set<Long> sourceItemIds = new HashSet<>();
        for (PetSaleReturnItem item : itemList)
        {
            PetSaleOrderItem sourceItem = sourceItemMap.get(item.getSaleOrderItemId());
            if (StringUtils.isNull(sourceItem))
            {
                throw new ServiceException("销售退货明细存在无效的来源销售行");
            }
            if (!sourceItemIds.add(item.getSaleOrderItemId()))
            {
                throw new ServiceException("销售退货明细中存在重复的来源销售行");
            }
            BigDecimal returnableQty = normalizeQty(sourceItem.getShippedQty())
                .subtract(normalizeQty(sourceItem.getReturnedQty()));
            if (returnableQty.compareTo(BigDecimal.ZERO) <= 0)
            {
                throw new ServiceException("来源销售订单已无可退货数量");
            }
            BigDecimal returnQty = normalizeQty(item.getQty());
            if (returnQty.compareTo(returnableQty) > 0)
            {
                throw new ServiceException("退货数量不能大于来源销售订单剩余可退货数量");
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
        saleReturn.setTotalQty(totalQty.setScale(3, RoundingMode.HALF_UP));
        saleReturn.setTotalAmount(totalAmount.setScale(2, RoundingMode.HALF_UP));
        saleReturn.setOffsetReceivableAmount(totalAmount.setScale(2, RoundingMode.HALF_UP));
    }

    private void insertSaleReturnItems(PetSaleReturn saleReturn)
    {
        for (PetSaleReturnItem item : saleReturn.getItemList())
        {
            item.setReturnId(saleReturn.getReturnId());
        }
        saleReturnMapper.batchPetSaleReturnItem(saleReturn.getItemList());
    }

    private PetSaleReturn getRequiredSaleReturn(Long returnId)
    {
        PetSaleReturn saleReturn = saleReturnMapper.selectPetSaleReturnById(returnId);
        if (StringUtils.isNull(saleReturn))
        {
            throw new ServiceException("销售退货单不存在");
        }
        return saleReturn;
    }

    private PetSaleReturn getRequiredSaleReturnWithItems(Long returnId)
    {
        PetSaleReturn saleReturn = selectPetSaleReturnById(returnId);
        if (StringUtils.isNull(saleReturn))
        {
            throw new ServiceException("销售退货单不存在");
        }
        return saleReturn;
    }

    private PetSaleOrder getRequiredApprovedSaleOrder(Long orderId)
    {
        PetSaleOrder saleOrder = saleOrderMapper.selectPetSaleOrderById(orderId);
        if (StringUtils.isNull(saleOrder))
        {
            throw new ServiceException("来源销售订单不存在");
        }
        if (!StringUtils.equals(APPROVAL_APPROVED, saleOrder.getApprovalStatus()))
        {
            throw new ServiceException("只有已审核销售订单才能生成退货单");
        }
        return saleOrder;
    }

    private Map<Long, PetSaleOrderItem> getSourceItemMap(Long orderId)
    {
        List<PetSaleOrderItem> sourceItems = saleOrderMapper.selectPetSaleOrderItemList(orderId);
        if (sourceItems == null || sourceItems.isEmpty())
        {
            throw new ServiceException("来源销售订单明细不能为空");
        }
        Map<Long, PetSaleOrderItem> sourceItemMap = new HashMap<>();
        for (PetSaleOrderItem sourceItem : sourceItems)
        {
            sourceItemMap.put(sourceItem.getItemId(), sourceItem);
        }
        return sourceItemMap;
    }

    private BigDecimal resolveInboundUnitCost(Long warehouseId, Long productId)
    {
        PetStock stock = stockMapper.selectPetStock(warehouseId, productId);
        if (StringUtils.isNotNull(stock) && stock.getAvgCost() != null && stock.getAvgCost().compareTo(BigDecimal.ZERO) > 0)
        {
            return normalizeAmount(stock.getAvgCost());
        }
        PetProduct product = productMapper.selectPetProductById(productId);
        if (StringUtils.isNotNull(product) && product.getCostPrice() != null)
        {
            return normalizeAmount(product.getCostPrice());
        }
        return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    private void assertDraft(PetSaleReturn saleReturn)
    {
        if (!StringUtils.equals(STATUS_DRAFT, saleReturn.getStatus()))
        {
            throw new ServiceException("当前销售退货单状态不允许修改、删除或审核");
        }
    }

    private void assertApproved(PetSaleReturn saleReturn)
    {
        if (!StringUtils.equals(STATUS_APPROVED, saleReturn.getStatus())
            || !StringUtils.equals(APPROVAL_APPROVED, saleReturn.getApprovalStatus()))
        {
            throw new ServiceException("只有已审核销售退货单才能执行退货入库");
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
        StringBuilder builder = new StringBuilder("来源销售单:").append(sourceNo);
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
        return "SRT" + DateUtils.dateTimeNow("yyyyMMddHHmmss") + IdUtils.fastSimpleUUID().substring(0, 4).toUpperCase();
    }
}
