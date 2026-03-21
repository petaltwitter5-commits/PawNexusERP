package com.ruoyi.pet.service.impl.support;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pet.domain.PetStock;
import com.ruoyi.pet.domain.PetStockTxn;
import com.ruoyi.pet.domain.PetWarehouse;
import com.ruoyi.pet.mapper.PetStockMapper;
import com.ruoyi.pet.mapper.PetWarehouseMapper;

@Component
public class PetInventoryLedgerSupport
{
    private static final String DIRECTION_IN = "IN";
    private static final String DIRECTION_OUT = "OUT";

    @Autowired
    private PetStockMapper stockMapper;

    @Autowired
    private PetWarehouseMapper warehouseMapper;

    public void inbound(String bizType, Long bizId, String bizNo, Long warehouseId, Long productId, BigDecimal qty,
        BigDecimal unitCost, Date businessTime, Long operatorId, String operatorName, String remark, String createBy)
    {
        requireWarehouseExists(warehouseId);
        BigDecimal normalizedQty = normalizeQty(qty);
        BigDecimal normalizedCost = normalizeAmount(unitCost);
        Date txnTime = businessTime == null ? new Date() : businessTime;
        PetStock stock = stockMapper.selectPetStock(warehouseId, productId);
        if (StringUtils.isNull(stock))
        {
            stock = new PetStock();
            stock.setWarehouseId(warehouseId);
            stock.setProductId(productId);
            stock.setCurrentQty(BigDecimal.ZERO.setScale(3, RoundingMode.HALF_UP));
            stock.setLockedQty(BigDecimal.ZERO.setScale(3, RoundingMode.HALF_UP));
            stock.setAvailableQty(BigDecimal.ZERO.setScale(3, RoundingMode.HALF_UP));
            stock.setSafeQtyMin(BigDecimal.ZERO.setScale(3, RoundingMode.HALF_UP));
            stock.setSafeQtyMax(BigDecimal.ZERO.setScale(3, RoundingMode.HALF_UP));
            stock.setAvgCost(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP));
            stock.setCreateBy(createBy);
        }
        BigDecimal qtyBefore = normalizeQty(stock.getCurrentQty());
        BigDecimal lockedQty = normalizeQty(stock.getLockedQty());
        BigDecimal avgCostBefore = normalizeAmount(stock.getAvgCost());
        BigDecimal qtyAfter = qtyBefore.add(normalizedQty).setScale(3, RoundingMode.HALF_UP);
        BigDecimal amountBefore = qtyBefore.multiply(avgCostBefore);
        BigDecimal amountChange = normalizedQty.multiply(normalizedCost);
        BigDecimal avgCostAfter = qtyAfter.compareTo(BigDecimal.ZERO) > 0
            ? amountBefore.add(amountChange).divide(qtyAfter, 2, RoundingMode.HALF_UP)
            : normalizedCost;
        stock.setCurrentQty(qtyAfter);
        stock.setAvailableQty(qtyAfter.subtract(lockedQty).setScale(3, RoundingMode.HALF_UP));
        stock.setAvgCost(avgCostAfter);
        stock.setLastTxnTime(txnTime);
        stock.setUpdateBy(createBy);
        persistStock(stock);

        PetStockTxn stockTxn = buildTxn(bizType, bizId, bizNo, warehouseId, productId, DIRECTION_IN, normalizedQty,
            qtyBefore, qtyAfter, normalizedCost, normalizedQty.multiply(normalizedCost), txnTime, operatorId,
            operatorName, remark, createBy);
        stockMapper.insertPetStockTxn(stockTxn);
    }

    public void outbound(String bizType, Long bizId, String bizNo, Long warehouseId, Long productId, BigDecimal qty,
        Date businessTime, Long operatorId, String operatorName, String remark, String createBy)
    {
        requireWarehouseExists(warehouseId);
        PetStock stock = stockMapper.selectPetStock(warehouseId, productId);
        if (StringUtils.isNull(stock))
        {
            throw new ServiceException("\u5546\u54c1\u5e93\u5b58\u4e0d\u5b58\u5728\uff0c\u65e0\u6cd5\u6267\u884c\u51fa\u5e93");
        }
        BigDecimal normalizedQty = normalizeQty(qty);
        BigDecimal qtyBefore = normalizeQty(stock.getCurrentQty());
        BigDecimal lockedQty = normalizeQty(stock.getLockedQty());
        BigDecimal availableQty = normalizeQty(stock.getAvailableQty());
        if (availableQty.compareTo(normalizedQty) < 0)
        {
            throw new ServiceException("\u5546\u54c1\u5e93\u5b58\u4e0d\u8db3\uff0c\u65e0\u6cd5\u6267\u884c\u51fa\u5e93");
        }
        Date txnTime = businessTime == null ? new Date() : businessTime;
        BigDecimal unitCost = normalizeAmount(stock.getAvgCost());
        BigDecimal qtyAfter = qtyBefore.subtract(normalizedQty).setScale(3, RoundingMode.HALF_UP);
        stock.setCurrentQty(qtyAfter);
        stock.setAvailableQty(qtyAfter.subtract(lockedQty).setScale(3, RoundingMode.HALF_UP));
        stock.setLastTxnTime(txnTime);
        stock.setUpdateBy(createBy);
        stockMapper.updatePetStock(stock);

        PetStockTxn stockTxn = buildTxn(bizType, bizId, bizNo, warehouseId, productId, DIRECTION_OUT, normalizedQty,
            qtyBefore, qtyAfter, unitCost, normalizedQty.multiply(unitCost), txnTime, operatorId, operatorName,
            remark, createBy);
        stockMapper.insertPetStockTxn(stockTxn);
    }

    private void persistStock(PetStock stock)
    {
        if (stock.getStockId() == null)
        {
            stockMapper.insertPetStock(stock);
        }
        else
        {
            stockMapper.updatePetStock(stock);
        }
    }

    private PetStockTxn buildTxn(String bizType, Long bizId, String bizNo, Long warehouseId, Long productId,
        String direction, BigDecimal changeQty, BigDecimal qtyBefore, BigDecimal qtyAfter, BigDecimal unitCost,
        BigDecimal amount, Date businessTime, Long operatorId, String operatorName, String remark, String createBy)
    {
        PetStockTxn stockTxn = new PetStockTxn();
        stockTxn.setBizType(bizType);
        stockTxn.setBizId(bizId);
        stockTxn.setBizNo(bizNo);
        stockTxn.setWarehouseId(warehouseId);
        stockTxn.setProductId(productId);
        stockTxn.setDirection(direction);
        stockTxn.setChangeQty(changeQty);
        stockTxn.setQtyBefore(qtyBefore);
        stockTxn.setQtyAfter(qtyAfter);
        stockTxn.setUnitCost(normalizeAmount(unitCost));
        stockTxn.setAmount(normalizeAmount(amount));
        stockTxn.setBusinessTime(businessTime);
        stockTxn.setOperatorId(operatorId);
        stockTxn.setOperatorName(operatorName);
        stockTxn.setRemark(remark);
        stockTxn.setCreateBy(createBy);
        return stockTxn;
    }

    private void requireWarehouseExists(Long warehouseId)
    {
        PetWarehouse warehouse = warehouseMapper.selectPetWarehouseById(warehouseId);
        if (StringUtils.isNull(warehouse))
        {
            throw new ServiceException(
                "\u4ed3\u5e93\u4e0d\u5b58\u5728\u6216\u5df2\u5220\u9664\uff0c\u65e0\u6cd5\u6267\u884c\u5e93\u5b58\u53d8\u52a8");
        }
    }

    private BigDecimal normalizeQty(BigDecimal value)
    {
        return value == null ? BigDecimal.ZERO.setScale(3, RoundingMode.HALF_UP)
            : value.setScale(3, RoundingMode.HALF_UP);
    }

    private BigDecimal normalizeAmount(BigDecimal value)
    {
        return value == null ? BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP)
            : value.setScale(2, RoundingMode.HALF_UP);
    }
}
