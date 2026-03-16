package com.ruoyi.pet.domain;

import java.math.BigDecimal;
import java.util.Date;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 仓库实时库存对象 pet_stock
 */
public class PetStock extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long stockId;

    private Long warehouseId;

    @Excel(name = "仓库编码")
    private String warehouseCode;

    @Excel(name = "仓库名称")
    private String warehouseName;

    private Long productId;

    @Excel(name = "商品编码")
    private String productCode;

    @Excel(name = "商品名称")
    private String productName;

    @Excel(name = "商品分类")
    private String categoryName;

    @Excel(name = "品牌")
    private String brand;

    @Excel(name = "规格型号")
    private String specModel;

    @Excel(name = "单位")
    private String unit;

    @Excel(name = "当前库存")
    private BigDecimal currentQty;

    @Excel(name = "锁定库存")
    private BigDecimal lockedQty;

    @Excel(name = "可用库存")
    private BigDecimal availableQty;

    @Excel(name = "库存下限")
    private BigDecimal safeQtyMin;

    @Excel(name = "库存上限")
    private BigDecimal safeQtyMax;

    @Excel(name = "移动平均成本")
    private BigDecimal avgCost;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "最后异动时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date lastTxnTime;

    private String warningType;

    public Long getStockId()
    {
        return stockId;
    }

    public void setStockId(Long stockId)
    {
        this.stockId = stockId;
    }

    public Long getWarehouseId()
    {
        return warehouseId;
    }

    public void setWarehouseId(Long warehouseId)
    {
        this.warehouseId = warehouseId;
    }

    public String getWarehouseCode()
    {
        return warehouseCode;
    }

    public void setWarehouseCode(String warehouseCode)
    {
        this.warehouseCode = warehouseCode;
    }

    public String getWarehouseName()
    {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName)
    {
        this.warehouseName = warehouseName;
    }

    public Long getProductId()
    {
        return productId;
    }

    public void setProductId(Long productId)
    {
        this.productId = productId;
    }

    public String getProductCode()
    {
        return productCode;
    }

    public void setProductCode(String productCode)
    {
        this.productCode = productCode;
    }

    public String getProductName()
    {
        return productName;
    }

    public void setProductName(String productName)
    {
        this.productName = productName;
    }

    public String getCategoryName()
    {
        return categoryName;
    }

    public void setCategoryName(String categoryName)
    {
        this.categoryName = categoryName;
    }

    public String getBrand()
    {
        return brand;
    }

    public void setBrand(String brand)
    {
        this.brand = brand;
    }

    public String getSpecModel()
    {
        return specModel;
    }

    public void setSpecModel(String specModel)
    {
        this.specModel = specModel;
    }

    public String getUnit()
    {
        return unit;
    }

    public void setUnit(String unit)
    {
        this.unit = unit;
    }

    public BigDecimal getCurrentQty()
    {
        return currentQty;
    }

    public void setCurrentQty(BigDecimal currentQty)
    {
        this.currentQty = currentQty;
    }

    public BigDecimal getLockedQty()
    {
        return lockedQty;
    }

    public void setLockedQty(BigDecimal lockedQty)
    {
        this.lockedQty = lockedQty;
    }

    public BigDecimal getAvailableQty()
    {
        return availableQty;
    }

    public void setAvailableQty(BigDecimal availableQty)
    {
        this.availableQty = availableQty;
    }

    public BigDecimal getSafeQtyMin()
    {
        return safeQtyMin;
    }

    public void setSafeQtyMin(BigDecimal safeQtyMin)
    {
        this.safeQtyMin = safeQtyMin;
    }

    public BigDecimal getSafeQtyMax()
    {
        return safeQtyMax;
    }

    public void setSafeQtyMax(BigDecimal safeQtyMax)
    {
        this.safeQtyMax = safeQtyMax;
    }

    public BigDecimal getAvgCost()
    {
        return avgCost;
    }

    public void setAvgCost(BigDecimal avgCost)
    {
        this.avgCost = avgCost;
    }

    public Date getLastTxnTime()
    {
        return lastTxnTime;
    }

    public void setLastTxnTime(Date lastTxnTime)
    {
        this.lastTxnTime = lastTxnTime;
    }

    public String getWarningType()
    {
        return warningType;
    }

    public void setWarningType(String warningType)
    {
        this.warningType = warningType;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("stockId", getStockId())
            .append("warehouseId", getWarehouseId())
            .append("warehouseCode", getWarehouseCode())
            .append("warehouseName", getWarehouseName())
            .append("productId", getProductId())
            .append("productCode", getProductCode())
            .append("productName", getProductName())
            .append("categoryName", getCategoryName())
            .append("brand", getBrand())
            .append("specModel", getSpecModel())
            .append("unit", getUnit())
            .append("currentQty", getCurrentQty())
            .append("lockedQty", getLockedQty())
            .append("availableQty", getAvailableQty())
            .append("safeQtyMin", getSafeQtyMin())
            .append("safeQtyMax", getSafeQtyMax())
            .append("avgCost", getAvgCost())
            .append("lastTxnTime", getLastTxnTime())
            .append("warningType", getWarningType())
            .toString();
    }
}
