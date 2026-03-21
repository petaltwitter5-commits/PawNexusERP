package com.ruoyi.pet.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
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
import com.ruoyi.pet.domain.PetStock;
import com.ruoyi.pet.domain.PetTransferItem;
import com.ruoyi.pet.domain.PetTransferOrder;
import com.ruoyi.pet.domain.PetWarehouse;
import com.ruoyi.pet.mapper.PetProductMapper;
import com.ruoyi.pet.mapper.PetStockMapper;
import com.ruoyi.pet.mapper.PetTransferOrderMapper;
import com.ruoyi.pet.mapper.PetWarehouseMapper;
import com.ruoyi.pet.service.IPetTransferOrderService;
import com.ruoyi.pet.service.impl.support.PetInventoryLedgerSupport;

@Service
public class PetTransferOrderServiceImpl implements IPetTransferOrderService
{
    private static final String STATUS_DRAFT = "draft";
    private static final String STATUS_APPROVED = "approved";
    private static final String STATUS_OUTBOUND = "outbound";
    private static final String STATUS_COMPLETED = "completed";
    private static final String APPROVAL_DRAFT = "draft";
    private static final String APPROVAL_APPROVED = "approved";
    private static final String BIZ_TYPE_TRANSFER_OUT = "TRANSFER_OUT";
    private static final String BIZ_TYPE_TRANSFER_IN = "TRANSFER_IN";

    @Autowired
    private PetTransferOrderMapper transferOrderMapper;

    @Autowired
    private PetWarehouseMapper warehouseMapper;

    @Autowired
    private PetProductMapper productMapper;

    @Autowired
    private PetStockMapper stockMapper;

    @Autowired
    private PetInventoryLedgerSupport inventoryLedgerSupport;

    @Override
    public PetTransferOrder selectPetTransferOrderById(Long transferId)
    {
        PetTransferOrder transferOrder = transferOrderMapper.selectPetTransferOrderById(transferId);
        if (StringUtils.isNotNull(transferOrder))
        {
            transferOrder.setItemList(transferOrderMapper.selectPetTransferItemList(transferId));
        }
        return transferOrder;
    }

    @Override
    public List<PetTransferOrder> selectPetTransferOrderList(PetTransferOrder transferOrder)
    {
        return transferOrderMapper.selectPetTransferOrderList(transferOrder);
    }

    @Override
    public boolean checkTransferNoUnique(PetTransferOrder transferOrder)
    {
        if (StringUtils.isEmpty(transferOrder.getTransferNo()))
        {
            return true;
        }
        Long transferId = StringUtils.isNull(transferOrder.getTransferId()) ? -1L : transferOrder.getTransferId();
        PetTransferOrder info = transferOrderMapper.checkTransferNoUnique(transferOrder.getTransferNo());
        return StringUtils.isNull(info) || info.getTransferId().longValue() == transferId.longValue();
    }

    @Transactional
    @Override
    public int insertPetTransferOrder(PetTransferOrder transferOrder)
    {
        prepareNewTransferOrder(transferOrder);
        transferOrderMapper.insertPetTransferOrder(transferOrder);
        insertTransferItems(transferOrder);
        return 1;
    }

    @Transactional
    @Override
    public int updatePetTransferOrder(PetTransferOrder transferOrder)
    {
        PetTransferOrder current = getRequiredTransferOrder(transferOrder.getTransferId());
        assertDraft(current);
        prepareExistingTransferOrder(transferOrder, current);
        transferOrderMapper.updatePetTransferOrder(transferOrder);
        transferOrderMapper.deletePetTransferItemByTransferId(transferOrder.getTransferId());
        insertTransferItems(transferOrder);
        return 1;
    }

    @Transactional
    @Override
    public int deletePetTransferOrderByIds(Long[] transferIds, String updateBy)
    {
        for (Long transferId : transferIds)
        {
            assertDraft(getRequiredTransferOrder(transferId));
        }
        transferOrderMapper.deletePetTransferItemByTransferIds(transferIds);
        return transferOrderMapper.deletePetTransferOrderByIds(transferIds, updateBy);
    }

    @Transactional
    @Override
    public int approvePetTransferOrder(Long transferId, String updateBy)
    {
        PetTransferOrder transferOrder = getRequiredTransferOrderWithItems(transferId);
        assertDraft(transferOrder);
        rebuildTransferAmount(transferOrder);
        transferOrder.setUpdateBy(updateBy);
        transferOrderMapper.updatePetTransferOrder(transferOrder);
        transferOrderMapper.deletePetTransferItemByTransferId(transferId);
        insertTransferItems(transferOrder);

        transferOrder.setStatus(STATUS_APPROVED);
        transferOrder.setApprovalStatus(APPROVAL_APPROVED);
        transferOrder.setReviewById(SecurityUtils.getUserId());
        transferOrder.setReviewByName(getCurrentOperatorName());
        transferOrder.setReviewTime(new Date());
        transferOrder.setUpdateBy(updateBy);
        transferOrderMapper.updatePetTransferOrderStatus(transferOrder);
        return 1;
    }

    @Transactional
    @Override
    public int outboundPetTransferOrder(Long transferId, String updateBy)
    {
        PetTransferOrder transferOrder = getRequiredTransferOrderWithItems(transferId);
        assertApproved(transferOrder);
        rebuildTransferAmount(transferOrder);
        transferOrder.setUpdateBy(updateBy);
        transferOrderMapper.updatePetTransferOrder(transferOrder);
        transferOrderMapper.deletePetTransferItemByTransferId(transferId);
        insertTransferItems(transferOrder);

        Date outboundTime = new Date();
        Long operatorId = SecurityUtils.getUserId();
        String operatorName = getCurrentOperatorName();
        for (PetTransferItem item : transferOrder.getItemList())
        {
            inventoryLedgerSupport.outbound(BIZ_TYPE_TRANSFER_OUT, transferOrder.getTransferId(),
                transferOrder.getTransferNo(), transferOrder.getOutWarehouseId(), item.getProductId(), item.getQty(),
                outboundTime, operatorId, operatorName,
                buildOutboundRemark(transferOrder.getInWarehouseName(), transferOrder.getRemark()), updateBy);
        }

        transferOrder.setStatus(STATUS_OUTBOUND);
        transferOrder.setOutboundTime(outboundTime);
        transferOrder.setUpdateBy(updateBy);
        transferOrderMapper.updatePetTransferOrderStatus(transferOrder);
        return 1;
    }

    @Transactional
    @Override
    public int inboundPetTransferOrder(Long transferId, String updateBy)
    {
        PetTransferOrder transferOrder = getRequiredTransferOrderWithItems(transferId);
        assertOutbound(transferOrder);

        Date inboundTime = new Date();
        Long operatorId = SecurityUtils.getUserId();
        String operatorName = getCurrentOperatorName();
        for (PetTransferItem item : transferOrder.getItemList())
        {
            inventoryLedgerSupport.inbound(BIZ_TYPE_TRANSFER_IN, transferOrder.getTransferId(),
                transferOrder.getTransferNo(), transferOrder.getInWarehouseId(), item.getProductId(), item.getQty(),
                item.getUnitPrice(), inboundTime, operatorId, operatorName,
                buildInboundRemark(transferOrder.getOutWarehouseName(), transferOrder.getRemark()), updateBy);
        }

        transferOrder.setStatus(STATUS_COMPLETED);
        transferOrder.setInboundTime(inboundTime);
        transferOrder.setUpdateBy(updateBy);
        transferOrderMapper.updatePetTransferOrderStatus(transferOrder);
        return 1;
    }

    private void prepareNewTransferOrder(PetTransferOrder transferOrder)
    {
        if (StringUtils.isEmpty(transferOrder.getTransferNo()))
        {
            transferOrder.setTransferNo(generateTransferNo());
        }
        if (!checkTransferNoUnique(transferOrder))
        {
            throw new ServiceException("调拨单号已存在");
        }
        transferOrder.setStatus(STATUS_DRAFT);
        transferOrder.setApprovalStatus(APPROVAL_DRAFT);
        transferOrder.setReviewById(null);
        transferOrder.setReviewByName(null);
        transferOrder.setReviewTime(null);
        transferOrder.setOutboundTime(null);
        transferOrder.setInboundTime(null);
        rebuildTransferAmount(transferOrder);
    }

    private void prepareExistingTransferOrder(PetTransferOrder transferOrder, PetTransferOrder current)
    {
        transferOrder.setTransferNo(current.getTransferNo());
        transferOrder.setStatus(current.getStatus());
        transferOrder.setApprovalStatus(current.getApprovalStatus());
        transferOrder.setReviewById(current.getReviewById());
        transferOrder.setReviewByName(current.getReviewByName());
        transferOrder.setReviewTime(current.getReviewTime());
        transferOrder.setOutboundTime(current.getOutboundTime());
        transferOrder.setInboundTime(current.getInboundTime());
        if (transferOrder.getTransferDate() == null)
        {
            transferOrder.setTransferDate(current.getTransferDate());
        }
        rebuildTransferAmount(transferOrder);
    }

    private void rebuildTransferAmount(PetTransferOrder transferOrder)
    {
        refreshTransferHeader(transferOrder);
        List<PetTransferItem> itemList = transferOrder.getItemList();
        if (itemList == null || itemList.isEmpty())
        {
            throw new ServiceException("调拨明细不能为空");
        }
        BigDecimal totalQty = BigDecimal.ZERO;
        BigDecimal totalAmount = BigDecimal.ZERO;
        int lineNo = 1;
        Set<Long> productIds = new HashSet<>();
        for (PetTransferItem item : itemList)
        {
            if (!productIds.add(item.getProductId()))
            {
                throw new ServiceException("调拨明细中存在重复商品");
            }
            PetProduct product = getRequiredActiveProduct(item.getProductId());
            PetStock outStock = stockMapper.selectPetStock(transferOrder.getOutWarehouseId(), item.getProductId());
            BigDecimal qty = normalizeQty(item.getQty());
            validateTransferStock(product, outStock, qty);
            BigDecimal unitPrice = resolveTransferUnitPrice(outStock, product);
            item.setLineNo(lineNo++);
            item.setProductCode(product.getProductCode());
            item.setProductName(product.getProductName());
            item.setSpecModel(product.getSpecModel());
            item.setUnit(product.getUnit());
            item.setQty(qty);
            item.setUnitPrice(unitPrice);
            item.setLineAmount(qty.multiply(unitPrice).setScale(2, RoundingMode.HALF_UP));
            totalQty = totalQty.add(qty);
            totalAmount = totalAmount.add(item.getLineAmount());
        }
        transferOrder.setTotalQty(totalQty.setScale(3, RoundingMode.HALF_UP));
        transferOrder.setTotalAmount(totalAmount.setScale(2, RoundingMode.HALF_UP));
    }

    private void validateTransferStock(PetProduct product, PetStock outStock, BigDecimal qty)
    {
        BigDecimal availableQty = outStock == null ? BigDecimal.ZERO.setScale(3, RoundingMode.HALF_UP)
            : normalizeQty(outStock.getAvailableQty());
        if (availableQty.compareTo(qty) < 0)
        {
            String productLabel = StringUtils.isNotEmpty(product.getProductName()) ? product.getProductName()
                : product.getProductCode();
            throw new ServiceException(String.format("商品[%s]可用库存不足，当前可用库存%s，不能调拨%s",
                productLabel, availableQty.toPlainString(), qty.toPlainString()));
        }
    }

    private void refreshTransferHeader(PetTransferOrder transferOrder)
    {
        if (transferOrder.getTransferDate() == null)
        {
            transferOrder.setTransferDate(DateUtils.getNowDate());
        }
        if (transferOrder.getOutWarehouseId().longValue() == transferOrder.getInWarehouseId().longValue())
        {
            throw new ServiceException("调出仓和调入仓不能相同");
        }
        PetWarehouse outWarehouse = getRequiredActiveWarehouse(transferOrder.getOutWarehouseId(), "调出仓");
        PetWarehouse inWarehouse = getRequiredActiveWarehouse(transferOrder.getInWarehouseId(), "调入仓");
        transferOrder.setOutWarehouseName(outWarehouse.getWarehouseName());
        transferOrder.setInWarehouseName(inWarehouse.getWarehouseName());
    }

    private void insertTransferItems(PetTransferOrder transferOrder)
    {
        for (PetTransferItem item : transferOrder.getItemList())
        {
            item.setTransferId(transferOrder.getTransferId());
        }
        transferOrderMapper.batchPetTransferItem(transferOrder.getItemList());
    }

    private PetTransferOrder getRequiredTransferOrder(Long transferId)
    {
        PetTransferOrder transferOrder = transferOrderMapper.selectPetTransferOrderById(transferId);
        if (StringUtils.isNull(transferOrder))
        {
            throw new ServiceException("调拨单不存在");
        }
        return transferOrder;
    }

    private PetTransferOrder getRequiredTransferOrderWithItems(Long transferId)
    {
        PetTransferOrder transferOrder = selectPetTransferOrderById(transferId);
        if (StringUtils.isNull(transferOrder))
        {
            throw new ServiceException("调拨单不存在");
        }
        return transferOrder;
    }

    private PetWarehouse getRequiredActiveWarehouse(Long warehouseId, String fieldName)
    {
        PetWarehouse warehouse = warehouseMapper.selectPetWarehouseById(warehouseId);
        if (StringUtils.isNull(warehouse))
        {
            throw new ServiceException(fieldName + "不存在");
        }
        if (!StringUtils.equals("0", warehouse.getStatus()))
        {
            throw new ServiceException(fieldName + "已停用");
        }
        return warehouse;
    }

    private PetProduct getRequiredActiveProduct(Long productId)
    {
        PetProduct product = productMapper.selectPetProductById(productId);
        if (StringUtils.isNull(product))
        {
            throw new ServiceException("调拨商品不存在");
        }
        if (!StringUtils.equals("0", product.getStatus()))
        {
            throw new ServiceException("调拨商品已停用");
        }
        return product;
    }

    private BigDecimal resolveTransferUnitPrice(PetStock outStock, PetProduct product)
    {
        if (StringUtils.isNotNull(outStock) && outStock.getAvgCost() != null)
        {
            return normalizeAmount(outStock.getAvgCost());
        }
        return normalizeAmount(product.getCostPrice());
    }

    private void assertDraft(PetTransferOrder transferOrder)
    {
        if (!StringUtils.equals(STATUS_DRAFT, transferOrder.getStatus()))
        {
            throw new ServiceException("当前调拨单状态不允许修改、删除或审核");
        }
    }

    private void assertApproved(PetTransferOrder transferOrder)
    {
        if (!StringUtils.equals(STATUS_APPROVED, transferOrder.getStatus())
            || !StringUtils.equals(APPROVAL_APPROVED, transferOrder.getApprovalStatus()))
        {
            throw new ServiceException("只有已审核调拨单才能执行调出");
        }
    }

    private void assertOutbound(PetTransferOrder transferOrder)
    {
        if (!StringUtils.equals(STATUS_OUTBOUND, transferOrder.getStatus())
            || !StringUtils.equals(APPROVAL_APPROVED, transferOrder.getApprovalStatus()))
        {
            throw new ServiceException("只有已调出调拨单才能执行调入");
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

    private String buildOutboundRemark(String inWarehouseName, String remark)
    {
        return StringUtils.isNotEmpty(remark) ? "调入仓:" + inWarehouseName + "，备注:" + remark : "调入仓:" + inWarehouseName;
    }

    private String buildInboundRemark(String outWarehouseName, String remark)
    {
        return StringUtils.isNotEmpty(remark) ? "调出仓:" + outWarehouseName + "，备注:" + remark : "调出仓:" + outWarehouseName;
    }

    private String generateTransferNo()
    {
        return "TO" + DateUtils.dateTimeNow("yyyyMMddHHmmss") + IdUtils.fastSimpleUUID().substring(0, 4).toUpperCase();
    }
}
