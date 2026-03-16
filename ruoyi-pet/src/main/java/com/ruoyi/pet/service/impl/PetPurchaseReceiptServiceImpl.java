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
import com.ruoyi.pet.domain.PetPurchaseReceipt;
import com.ruoyi.pet.domain.PetPurchaseReceiptItem;
import com.ruoyi.pet.mapper.PetPurchaseOrderMapper;
import com.ruoyi.pet.mapper.PetPurchaseReceiptMapper;
import com.ruoyi.pet.service.IPetPurchaseReceiptService;
import com.ruoyi.pet.service.impl.support.PetInventoryLedgerSupport;

@Service
public class PetPurchaseReceiptServiceImpl implements IPetPurchaseReceiptService
{
    private static final String STATUS_DRAFT = "draft";
    private static final String STATUS_COMPLETED = "completed";
    private static final String APPROVAL_APPROVED = "approved";
    private static final String RECEIPT_PENDING = "pending";
    private static final String RECEIPT_PARTIAL = "partial";
    private static final String RECEIPT_COMPLETED = "completed";
    private static final String BIZ_TYPE_PURCHASE_RECEIPT = "PURCHASE_RECEIPT";

    @Autowired
    private PetPurchaseReceiptMapper purchaseReceiptMapper;

    @Autowired
    private PetPurchaseOrderMapper purchaseOrderMapper;

    @Autowired
    private PetInventoryLedgerSupport inventoryLedgerSupport;

    @Override
    public PetPurchaseReceipt selectPetPurchaseReceiptById(Long receiptId)
    {
        PetPurchaseReceipt purchaseReceipt = purchaseReceiptMapper.selectPetPurchaseReceiptById(receiptId);
        if (StringUtils.isNotNull(purchaseReceipt))
        {
            purchaseReceipt.setItemList(purchaseReceiptMapper.selectPetPurchaseReceiptItemList(receiptId));
        }
        return purchaseReceipt;
    }

    @Override
    public List<PetPurchaseReceipt> selectPetPurchaseReceiptList(PetPurchaseReceipt purchaseReceipt)
    {
        return purchaseReceiptMapper.selectPetPurchaseReceiptList(purchaseReceipt);
    }

    @Override
    public boolean checkReceiptNoUnique(PetPurchaseReceipt purchaseReceipt)
    {
        if (StringUtils.isEmpty(purchaseReceipt.getReceiptNo()))
        {
            return true;
        }
        Long receiptId = StringUtils.isNull(purchaseReceipt.getReceiptId()) ? -1L : purchaseReceipt.getReceiptId();
        PetPurchaseReceipt info = purchaseReceiptMapper.checkReceiptNoUnique(purchaseReceipt.getReceiptNo());
        return StringUtils.isNull(info) || info.getReceiptId().longValue() == receiptId.longValue();
    }

    @Transactional
    @Override
    public int insertPetPurchaseReceipt(PetPurchaseReceipt purchaseReceipt)
    {
        prepareNewPurchaseReceipt(purchaseReceipt);
        purchaseReceiptMapper.insertPetPurchaseReceipt(purchaseReceipt);
        insertPurchaseReceiptItems(purchaseReceipt);
        return 1;
    }

    @Transactional
    @Override
    public int updatePetPurchaseReceipt(PetPurchaseReceipt purchaseReceipt)
    {
        PetPurchaseReceipt current = getRequiredPurchaseReceipt(purchaseReceipt.getReceiptId());
        assertDraft(current);
        prepareExistingPurchaseReceipt(purchaseReceipt, current);
        purchaseReceiptMapper.updatePetPurchaseReceipt(purchaseReceipt);
        purchaseReceiptMapper.deletePetPurchaseReceiptItemByReceiptId(purchaseReceipt.getReceiptId());
        insertPurchaseReceiptItems(purchaseReceipt);
        return 1;
    }

    @Transactional
    @Override
    public int deletePetPurchaseReceiptByIds(Long[] receiptIds, String updateBy)
    {
        for (Long receiptId : receiptIds)
        {
            assertDraft(getRequiredPurchaseReceipt(receiptId));
        }
        purchaseReceiptMapper.deletePetPurchaseReceiptItemByReceiptIds(receiptIds);
        return purchaseReceiptMapper.deletePetPurchaseReceiptByIds(receiptIds, updateBy);
    }

    @Transactional
    @Override
    public int inboundPetPurchaseReceipt(Long receiptId, String updateBy)
    {
        PetPurchaseReceipt purchaseReceipt = getRequiredPurchaseReceiptWithItems(receiptId);
        assertDraft(purchaseReceipt);
        PetPurchaseOrder purchaseOrder = getRequiredApprovedPurchaseOrder(purchaseReceipt.getPurchaseOrderId());
        Map<Long, PetPurchaseOrderItem> sourceItemMap = getSourceItemMap(purchaseOrder.getOrderId());
        fillHeaderDefaults(purchaseReceipt, purchaseOrder);
        rebuildReceiptAmount(purchaseReceipt, sourceItemMap);
        purchaseReceipt.setUpdateBy(updateBy);
        purchaseReceiptMapper.updatePetPurchaseReceipt(purchaseReceipt);
        purchaseReceiptMapper.deletePetPurchaseReceiptItemByReceiptId(receiptId);
        insertPurchaseReceiptItems(purchaseReceipt);

        Date finishTime = new Date();
        Long operatorId = SecurityUtils.getUserId();
        String operatorName = getCurrentOperatorName();
        for (PetPurchaseReceiptItem item : purchaseReceipt.getItemList())
        {
            PetPurchaseOrderItem sourceItem = sourceItemMap.get(item.getPurchaseOrderItemId());
            inventoryLedgerSupport.inbound(BIZ_TYPE_PURCHASE_RECEIPT, purchaseReceipt.getReceiptId(),
                purchaseReceipt.getReceiptNo(), purchaseReceipt.getWarehouseId(), item.getProductId(), item.getQty(),
                item.getUnitPrice(), finishTime, operatorId, operatorName,
                buildTxnRemark(purchaseOrder.getOrderNo(), purchaseReceipt.getRemark()), updateBy);
            BigDecimal receivedQty = normalizeQty(sourceItem.getReceivedQty()).add(normalizeQty(item.getQty()));
            purchaseOrderMapper.updatePetPurchaseOrderItemReceivedQty(sourceItem.getItemId(), receivedQty);
            sourceItem.setReceivedQty(receivedQty);
        }

        purchaseReceipt.setStatus(STATUS_COMPLETED);
        purchaseReceipt.setOperatorId(operatorId);
        purchaseReceipt.setOperatorName(operatorName);
        purchaseReceipt.setFinishTime(finishTime);
        purchaseReceipt.setUpdateBy(updateBy);
        purchaseReceiptMapper.updatePetPurchaseReceiptStatus(purchaseReceipt);
        purchaseOrderMapper.updatePetPurchaseOrderReceiptStatus(purchaseOrder.getOrderId(),
            calculateReceiptStatus(sourceItemMap), updateBy);
        return 1;
    }

    private void prepareNewPurchaseReceipt(PetPurchaseReceipt purchaseReceipt)
    {
        if (StringUtils.isEmpty(purchaseReceipt.getReceiptNo()))
        {
            purchaseReceipt.setReceiptNo(generateReceiptNo());
        }
        if (!checkReceiptNoUnique(purchaseReceipt))
        {
            throw new ServiceException("入库单号已存在");
        }
        purchaseReceipt.setStatus(STATUS_DRAFT);
        PetPurchaseOrder purchaseOrder = getRequiredApprovedPurchaseOrder(purchaseReceipt.getPurchaseOrderId());
        fillHeaderDefaults(purchaseReceipt, purchaseOrder);
        rebuildReceiptAmount(purchaseReceipt, getSourceItemMap(purchaseOrder.getOrderId()));
    }

    private void prepareExistingPurchaseReceipt(PetPurchaseReceipt purchaseReceipt, PetPurchaseReceipt current)
    {
        purchaseReceipt.setReceiptNo(current.getReceiptNo());
        purchaseReceipt.setStatus(current.getStatus());
        purchaseReceipt.setOperatorId(current.getOperatorId());
        purchaseReceipt.setOperatorName(current.getOperatorName());
        purchaseReceipt.setFinishTime(current.getFinishTime());
        if (purchaseReceipt.getReceiptDate() == null)
        {
            purchaseReceipt.setReceiptDate(current.getReceiptDate());
        }
        PetPurchaseOrder purchaseOrder = getRequiredApprovedPurchaseOrder(purchaseReceipt.getPurchaseOrderId());
        fillHeaderDefaults(purchaseReceipt, purchaseOrder);
        rebuildReceiptAmount(purchaseReceipt, getSourceItemMap(purchaseOrder.getOrderId()));
    }

    private void fillHeaderDefaults(PetPurchaseReceipt purchaseReceipt, PetPurchaseOrder purchaseOrder)
    {
        if (purchaseReceipt.getReceiptDate() == null)
        {
            purchaseReceipt.setReceiptDate(DateUtils.getNowDate());
        }
        if (purchaseOrder.getWarehouseId() == null)
        {
            throw new ServiceException("来源采购订单未设置收货仓库");
        }
        purchaseReceipt.setPurchaseOrderNo(purchaseOrder.getOrderNo());
        purchaseReceipt.setSupplierId(purchaseOrder.getSupplierId());
        purchaseReceipt.setSupplierName(purchaseOrder.getSupplierName());
        purchaseReceipt.setWarehouseId(purchaseOrder.getWarehouseId());
        purchaseReceipt.setWarehouseName(purchaseOrder.getWarehouseName());
        if (purchaseReceipt.getOperatorId() == null)
        {
            purchaseReceipt.setOperatorId(SecurityUtils.getUserId());
        }
        if (StringUtils.isEmpty(purchaseReceipt.getOperatorName()))
        {
            purchaseReceipt.setOperatorName(getCurrentOperatorName());
        }
    }

    private void rebuildReceiptAmount(PetPurchaseReceipt purchaseReceipt, Map<Long, PetPurchaseOrderItem> sourceItemMap)
    {
        List<PetPurchaseReceiptItem> itemList = purchaseReceipt.getItemList();
        if (itemList == null || itemList.isEmpty())
        {
            throw new ServiceException("采购入库明细不能为空");
        }
        BigDecimal totalQty = BigDecimal.ZERO;
        BigDecimal totalAmount = BigDecimal.ZERO;
        int lineNo = 1;
        Set<Long> sourceItemIds = new HashSet<>();
        for (PetPurchaseReceiptItem item : itemList)
        {
            PetPurchaseOrderItem sourceItem = sourceItemMap.get(item.getPurchaseOrderItemId());
            if (StringUtils.isNull(sourceItem))
            {
                throw new ServiceException("采购入库明细存在无效的来源采购行");
            }
            if (!sourceItemIds.add(item.getPurchaseOrderItemId()))
            {
                throw new ServiceException("采购入库明细中存在重复的来源采购行");
            }
            BigDecimal remainingQty = normalizeQty(sourceItem.getQty()).subtract(normalizeQty(sourceItem.getReceivedQty()));
            if (remainingQty.compareTo(BigDecimal.ZERO) <= 0)
            {
                throw new ServiceException("来源采购订单已无可入库数量");
            }
            BigDecimal receiptQty = normalizeQty(item.getQty());
            if (receiptQty.compareTo(remainingQty) > 0)
            {
                throw new ServiceException("入库数量不能大于来源采购订单剩余可入库数量");
            }
            item.setLineNo(lineNo++);
            item.setProductId(sourceItem.getProductId());
            item.setProductCode(sourceItem.getProductCode());
            item.setProductName(sourceItem.getProductName());
            item.setSpecModel(sourceItem.getSpecModel());
            item.setUnit(sourceItem.getUnit());
            item.setUnitPrice(normalizeAmount(sourceItem.getUnitPrice()));
            item.setQty(receiptQty);
            item.setLineAmount(receiptQty.multiply(item.getUnitPrice()).setScale(2, RoundingMode.HALF_UP));
            totalQty = totalQty.add(receiptQty);
            totalAmount = totalAmount.add(item.getLineAmount());
        }
        purchaseReceipt.setTotalQty(totalQty.setScale(3, RoundingMode.HALF_UP));
        purchaseReceipt.setTotalAmount(totalAmount.setScale(2, RoundingMode.HALF_UP));
        purchaseReceipt.setApAmount(totalAmount.setScale(2, RoundingMode.HALF_UP));
    }

    private void insertPurchaseReceiptItems(PetPurchaseReceipt purchaseReceipt)
    {
        for (PetPurchaseReceiptItem item : purchaseReceipt.getItemList())
        {
            item.setReceiptId(purchaseReceipt.getReceiptId());
        }
        purchaseReceiptMapper.batchPetPurchaseReceiptItem(purchaseReceipt.getItemList());
    }

    private PetPurchaseReceipt getRequiredPurchaseReceipt(Long receiptId)
    {
        PetPurchaseReceipt purchaseReceipt = purchaseReceiptMapper.selectPetPurchaseReceiptById(receiptId);
        if (StringUtils.isNull(purchaseReceipt))
        {
            throw new ServiceException("采购入库单不存在");
        }
        return purchaseReceipt;
    }

    private PetPurchaseReceipt getRequiredPurchaseReceiptWithItems(Long receiptId)
    {
        PetPurchaseReceipt purchaseReceipt = selectPetPurchaseReceiptById(receiptId);
        if (StringUtils.isNull(purchaseReceipt))
        {
            throw new ServiceException("采购入库单不存在");
        }
        return purchaseReceipt;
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
            throw new ServiceException("只有已审核采购订单才能生成入库单");
        }
        return purchaseOrder;
    }

    private Map<Long, PetPurchaseOrderItem> getSourceItemMap(Long orderId)
    {
        List<PetPurchaseOrderItem> sourceItems = purchaseOrderMapper.selectPetPurchaseOrderItemList(orderId);
        if (sourceItems == null || sourceItems.isEmpty())
        {
            throw new ServiceException("来源采购订单明细不能为空");
        }
        Map<Long, PetPurchaseOrderItem> sourceItemMap = new HashMap<>();
        for (PetPurchaseOrderItem sourceItem : sourceItems)
        {
            sourceItemMap.put(sourceItem.getItemId(), sourceItem);
        }
        return sourceItemMap;
    }

    private String calculateReceiptStatus(Map<Long, PetPurchaseOrderItem> sourceItemMap)
    {
        boolean anyReceived = false;
        boolean allReceived = true;
        for (PetPurchaseOrderItem item : sourceItemMap.values())
        {
            BigDecimal qty = normalizeQty(item.getQty());
            BigDecimal receivedQty = normalizeQty(item.getReceivedQty());
            if (receivedQty.compareTo(BigDecimal.ZERO) > 0)
            {
                anyReceived = true;
            }
            if (receivedQty.compareTo(qty) < 0)
            {
                allReceived = false;
            }
        }
        if (allReceived)
        {
            return RECEIPT_COMPLETED;
        }
        return anyReceived ? RECEIPT_PARTIAL : RECEIPT_PENDING;
    }

    private void assertDraft(PetPurchaseReceipt purchaseReceipt)
    {
        if (!StringUtils.equals(STATUS_DRAFT, purchaseReceipt.getStatus()))
        {
            throw new ServiceException("当前采购入库单状态不允许修改、删除或执行入库");
        }
    }

    private BigDecimal normalizeQty(BigDecimal value)
    {
        return value == null ? BigDecimal.ZERO.setScale(3, RoundingMode.HALF_UP) : value.setScale(3, RoundingMode.HALF_UP);
    }

    private String getCurrentOperatorName()
    {
        String nickName = SecurityUtils.getLoginUser().getUser().getNickName();
        return StringUtils.isNotEmpty(nickName) ? nickName : SecurityUtils.getUsername();
    }

    private String buildTxnRemark(String sourceNo, String remark)
    {
        return StringUtils.isNotEmpty(remark) ? "来源采购单:" + sourceNo + "，" + remark : "来源采购单:" + sourceNo;
    }

    private BigDecimal normalizeAmount(BigDecimal value)
    {
        return value == null ? BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP) : value.setScale(2, RoundingMode.HALF_UP);
    }

    private String generateReceiptNo()
    {
        return "PR" + DateUtils.dateTimeNow() + IdUtils.fastSimpleUUID().substring(0, 4).toUpperCase();
    }
}
