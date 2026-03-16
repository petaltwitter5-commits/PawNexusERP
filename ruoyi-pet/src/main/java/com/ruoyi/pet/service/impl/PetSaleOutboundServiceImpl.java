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
import com.ruoyi.pet.domain.PetSaleOrder;
import com.ruoyi.pet.domain.PetSaleOrderItem;
import com.ruoyi.pet.domain.PetSaleOutbound;
import com.ruoyi.pet.domain.PetSaleOutboundItem;
import com.ruoyi.pet.mapper.PetSaleOrderMapper;
import com.ruoyi.pet.mapper.PetSaleOutboundMapper;
import com.ruoyi.pet.service.IPetSaleOutboundService;
import com.ruoyi.pet.service.impl.support.PetInventoryLedgerSupport;

@Service
public class PetSaleOutboundServiceImpl implements IPetSaleOutboundService
{
    private static final String STATUS_DRAFT = "draft";
    private static final String STATUS_COMPLETED = "completed";
    private static final String APPROVAL_APPROVED = "approved";
    private static final String OUTBOUND_PENDING = "pending";
    private static final String OUTBOUND_PARTIAL = "partial";
    private static final String OUTBOUND_COMPLETED = "completed";
    private static final String BIZ_TYPE_SALE_OUTBOUND = "SALE_OUTBOUND";

    @Autowired
    private PetSaleOutboundMapper saleOutboundMapper;

    @Autowired
    private PetSaleOrderMapper saleOrderMapper;

    @Autowired
    private PetInventoryLedgerSupport inventoryLedgerSupport;

    @Override
    public PetSaleOutbound selectPetSaleOutboundById(Long outboundId)
    {
        PetSaleOutbound saleOutbound = saleOutboundMapper.selectPetSaleOutboundById(outboundId);
        if (StringUtils.isNotNull(saleOutbound))
        {
            saleOutbound.setItemList(saleOutboundMapper.selectPetSaleOutboundItemList(outboundId));
        }
        return saleOutbound;
    }

    @Override
    public List<PetSaleOutbound> selectPetSaleOutboundList(PetSaleOutbound saleOutbound)
    {
        return saleOutboundMapper.selectPetSaleOutboundList(saleOutbound);
    }

    @Override
    public boolean checkOutboundNoUnique(PetSaleOutbound saleOutbound)
    {
        if (StringUtils.isEmpty(saleOutbound.getOutboundNo()))
        {
            return true;
        }
        Long outboundId = StringUtils.isNull(saleOutbound.getOutboundId()) ? -1L : saleOutbound.getOutboundId();
        PetSaleOutbound info = saleOutboundMapper.checkOutboundNoUnique(saleOutbound.getOutboundNo());
        return StringUtils.isNull(info) || info.getOutboundId().longValue() == outboundId.longValue();
    }

    @Transactional
    @Override
    public int insertPetSaleOutbound(PetSaleOutbound saleOutbound)
    {
        prepareNewSaleOutbound(saleOutbound);
        saleOutboundMapper.insertPetSaleOutbound(saleOutbound);
        insertSaleOutboundItems(saleOutbound);
        return 1;
    }

    @Transactional
    @Override
    public int updatePetSaleOutbound(PetSaleOutbound saleOutbound)
    {
        PetSaleOutbound current = getRequiredSaleOutbound(saleOutbound.getOutboundId());
        assertDraft(current);
        prepareExistingSaleOutbound(saleOutbound, current);
        saleOutboundMapper.updatePetSaleOutbound(saleOutbound);
        saleOutboundMapper.deletePetSaleOutboundItemByOutboundId(saleOutbound.getOutboundId());
        insertSaleOutboundItems(saleOutbound);
        return 1;
    }

    @Transactional
    @Override
    public int deletePetSaleOutboundByIds(Long[] outboundIds, String updateBy)
    {
        for (Long outboundId : outboundIds)
        {
            assertDraft(getRequiredSaleOutbound(outboundId));
        }
        saleOutboundMapper.deletePetSaleOutboundItemByOutboundIds(outboundIds);
        return saleOutboundMapper.deletePetSaleOutboundByIds(outboundIds, updateBy);
    }

    @Transactional
    @Override
    public int outboundPetSaleOutbound(Long outboundId, String updateBy)
    {
        PetSaleOutbound saleOutbound = getRequiredSaleOutboundWithItems(outboundId);
        assertDraft(saleOutbound);
        PetSaleOrder saleOrder = getRequiredApprovedSaleOrder(saleOutbound.getSaleOrderId());
        Map<Long, PetSaleOrderItem> sourceItemMap = getSourceItemMap(saleOrder.getOrderId());
        fillHeaderDefaults(saleOutbound, saleOrder);
        rebuildOutboundAmount(saleOutbound, sourceItemMap);
        saleOutbound.setUpdateBy(updateBy);
        saleOutboundMapper.updatePetSaleOutbound(saleOutbound);
        saleOutboundMapper.deletePetSaleOutboundItemByOutboundId(outboundId);
        insertSaleOutboundItems(saleOutbound);

        Date finishTime = new Date();
        Long operatorId = SecurityUtils.getUserId();
        String operatorName = getCurrentOperatorName();
        for (PetSaleOutboundItem item : saleOutbound.getItemList())
        {
            PetSaleOrderItem sourceItem = sourceItemMap.get(item.getSaleOrderItemId());
            inventoryLedgerSupport.outbound(BIZ_TYPE_SALE_OUTBOUND, saleOutbound.getOutboundId(),
                saleOutbound.getOutboundNo(), saleOutbound.getWarehouseId(), item.getProductId(), item.getQty(),
                finishTime, operatorId, operatorName, buildTxnRemark(saleOrder.getOrderNo(), saleOutbound.getRemark()),
                updateBy);
            BigDecimal shippedQty = normalizeQty(sourceItem.getShippedQty()).add(normalizeQty(item.getQty()));
            saleOrderMapper.updatePetSaleOrderItemShippedQty(sourceItem.getItemId(), shippedQty);
            sourceItem.setShippedQty(shippedQty);
        }

        saleOutbound.setStatus(STATUS_COMPLETED);
        saleOutbound.setOperatorId(operatorId);
        saleOutbound.setOperatorName(operatorName);
        saleOutbound.setFinishTime(finishTime);
        saleOutbound.setUpdateBy(updateBy);
        saleOutboundMapper.updatePetSaleOutboundStatus(saleOutbound);
        saleOrderMapper.updatePetSaleOrderOutboundStatus(saleOrder.getOrderId(), calculateOutboundStatus(sourceItemMap),
            updateBy);
        return 1;
    }

    private void prepareNewSaleOutbound(PetSaleOutbound saleOutbound)
    {
        if (StringUtils.isEmpty(saleOutbound.getOutboundNo()))
        {
            saleOutbound.setOutboundNo(generateOutboundNo());
        }
        if (!checkOutboundNoUnique(saleOutbound))
        {
            throw new ServiceException("出库单号已存在");
        }
        saleOutbound.setStatus(STATUS_DRAFT);
        PetSaleOrder saleOrder = getRequiredApprovedSaleOrder(saleOutbound.getSaleOrderId());
        fillHeaderDefaults(saleOutbound, saleOrder);
        rebuildOutboundAmount(saleOutbound, getSourceItemMap(saleOrder.getOrderId()));
    }

    private void prepareExistingSaleOutbound(PetSaleOutbound saleOutbound, PetSaleOutbound current)
    {
        saleOutbound.setOutboundNo(current.getOutboundNo());
        saleOutbound.setStatus(current.getStatus());
        saleOutbound.setOperatorId(current.getOperatorId());
        saleOutbound.setOperatorName(current.getOperatorName());
        saleOutbound.setFinishTime(current.getFinishTime());
        if (saleOutbound.getOutboundDate() == null)
        {
            saleOutbound.setOutboundDate(current.getOutboundDate());
        }
        PetSaleOrder saleOrder = getRequiredApprovedSaleOrder(saleOutbound.getSaleOrderId());
        fillHeaderDefaults(saleOutbound, saleOrder);
        rebuildOutboundAmount(saleOutbound, getSourceItemMap(saleOrder.getOrderId()));
    }

    private void fillHeaderDefaults(PetSaleOutbound saleOutbound, PetSaleOrder saleOrder)
    {
        if (saleOutbound.getOutboundDate() == null)
        {
            saleOutbound.setOutboundDate(DateUtils.getNowDate());
        }
        if (saleOrder.getWarehouseId() == null)
        {
            throw new ServiceException("来源销售订单未设置发货仓库");
        }
        saleOutbound.setSaleOrderNo(saleOrder.getOrderNo());
        saleOutbound.setCustomerId(saleOrder.getCustomerId());
        saleOutbound.setCustomerName(saleOrder.getCustomerName());
        saleOutbound.setWarehouseId(saleOrder.getWarehouseId());
        saleOutbound.setWarehouseName(saleOrder.getWarehouseName());
        if (saleOutbound.getOperatorId() == null)
        {
            saleOutbound.setOperatorId(SecurityUtils.getUserId());
        }
        if (StringUtils.isEmpty(saleOutbound.getOperatorName()))
        {
            saleOutbound.setOperatorName(getCurrentOperatorName());
        }
    }

    private void rebuildOutboundAmount(PetSaleOutbound saleOutbound, Map<Long, PetSaleOrderItem> sourceItemMap)
    {
        List<PetSaleOutboundItem> itemList = saleOutbound.getItemList();
        if (itemList == null || itemList.isEmpty())
        {
            throw new ServiceException("销售出库明细不能为空");
        }
        BigDecimal totalQty = BigDecimal.ZERO;
        BigDecimal totalAmount = BigDecimal.ZERO;
        int lineNo = 1;
        Set<Long> sourceItemIds = new HashSet<>();
        for (PetSaleOutboundItem item : itemList)
        {
            PetSaleOrderItem sourceItem = sourceItemMap.get(item.getSaleOrderItemId());
            if (StringUtils.isNull(sourceItem))
            {
                throw new ServiceException("销售出库明细存在无效的来源销售行");
            }
            if (!sourceItemIds.add(item.getSaleOrderItemId()))
            {
                throw new ServiceException("销售出库明细中存在重复的来源销售行");
            }
            BigDecimal remainingQty = normalizeQty(sourceItem.getQty()).subtract(normalizeQty(sourceItem.getShippedQty()));
            if (remainingQty.compareTo(BigDecimal.ZERO) <= 0)
            {
                throw new ServiceException("来源销售订单已无可出库数量");
            }
            BigDecimal outboundQty = normalizeQty(item.getQty());
            if (outboundQty.compareTo(remainingQty) > 0)
            {
                throw new ServiceException("出库数量不能大于来源销售订单剩余可出库数量");
            }
            item.setLineNo(lineNo++);
            item.setProductId(sourceItem.getProductId());
            item.setProductCode(sourceItem.getProductCode());
            item.setProductName(sourceItem.getProductName());
            item.setSpecModel(sourceItem.getSpecModel());
            item.setUnit(sourceItem.getUnit());
            item.setUnitPrice(normalizeAmount(sourceItem.getUnitPrice()));
            item.setQty(outboundQty);
            item.setLineAmount(outboundQty.multiply(item.getUnitPrice()).setScale(2, RoundingMode.HALF_UP));
            totalQty = totalQty.add(outboundQty);
            totalAmount = totalAmount.add(item.getLineAmount());
        }
        saleOutbound.setTotalQty(totalQty.setScale(3, RoundingMode.HALF_UP));
        saleOutbound.setTotalAmount(totalAmount.setScale(2, RoundingMode.HALF_UP));
    }

    private void insertSaleOutboundItems(PetSaleOutbound saleOutbound)
    {
        for (PetSaleOutboundItem item : saleOutbound.getItemList())
        {
            item.setOutboundId(saleOutbound.getOutboundId());
        }
        saleOutboundMapper.batchPetSaleOutboundItem(saleOutbound.getItemList());
    }

    private PetSaleOutbound getRequiredSaleOutbound(Long outboundId)
    {
        PetSaleOutbound saleOutbound = saleOutboundMapper.selectPetSaleOutboundById(outboundId);
        if (StringUtils.isNull(saleOutbound))
        {
            throw new ServiceException("销售出库单不存在");
        }
        return saleOutbound;
    }

    private PetSaleOutbound getRequiredSaleOutboundWithItems(Long outboundId)
    {
        PetSaleOutbound saleOutbound = selectPetSaleOutboundById(outboundId);
        if (StringUtils.isNull(saleOutbound))
        {
            throw new ServiceException("销售出库单不存在");
        }
        return saleOutbound;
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
            throw new ServiceException("只有已审核销售订单才能生成出库单");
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

    private String calculateOutboundStatus(Map<Long, PetSaleOrderItem> sourceItemMap)
    {
        boolean anyShipped = false;
        boolean allShipped = true;
        for (PetSaleOrderItem item : sourceItemMap.values())
        {
            BigDecimal qty = normalizeQty(item.getQty());
            BigDecimal shippedQty = normalizeQty(item.getShippedQty());
            if (shippedQty.compareTo(BigDecimal.ZERO) > 0)
            {
                anyShipped = true;
            }
            if (shippedQty.compareTo(qty) < 0)
            {
                allShipped = false;
            }
        }
        if (allShipped)
        {
            return OUTBOUND_COMPLETED;
        }
        return anyShipped ? OUTBOUND_PARTIAL : OUTBOUND_PENDING;
    }

    private void assertDraft(PetSaleOutbound saleOutbound)
    {
        if (!StringUtils.equals(STATUS_DRAFT, saleOutbound.getStatus()))
        {
            throw new ServiceException("当前销售出库单状态不允许修改、删除或执行出库");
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

    private String buildTxnRemark(String sourceNo, String remark)
    {
        return StringUtils.isNotEmpty(remark) ? "来源销售单:" + sourceNo + "，" + remark : "来源销售单:" + sourceNo;
    }

    private String generateOutboundNo()
    {
        return "SOB" + DateUtils.dateTimeNow() + IdUtils.fastSimpleUUID().substring(0, 4).toUpperCase();
    }
}
