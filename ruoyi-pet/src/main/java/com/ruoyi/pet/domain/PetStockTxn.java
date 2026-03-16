package com.ruoyi.pet.domain;

import java.math.BigDecimal;
import java.util.Date;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 库存流水对象 pet_stock_txn
 */
public class PetStockTxn extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long txnId;

    @Excel(name = "业务类型")
    private String bizType;

    private Long bizId;

    @Excel(name = "业务单号")
    private String bizNo;

    private Long warehouseId;

    @Excel(name = "仓库名称")
    private String warehouseName;

    private Long productId;

    @Excel(name = "商品编码")
    private String productCode;

    @Excel(name = "商品名称")
    private String productName;

    @Excel(name = "品牌")
    private String brand;

    @Excel(name = "规格型号")
    private String specModel;

    @Excel(name = "单位")
    private String unit;

    @Excel(name = "方向")
    private String direction;

    @Excel(name = "变动数量")
    private BigDecimal changeQty;

    @Excel(name = "变动前数量")
    private BigDecimal qtyBefore;

    @Excel(name = "变动后数量")
    private BigDecimal qtyAfter;

    @Excel(name = "单位成本")
    private BigDecimal unitCost;

    @Excel(name = "金额")
    private BigDecimal amount;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "业务时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date businessTime;

    private Long operatorId;

    @Excel(name = "操作人")
    private String operatorName;

    public Long getTxnId()
    {
        return txnId;
    }

    public void setTxnId(Long txnId)
    {
        this.txnId = txnId;
    }

    public String getBizType()
    {
        return bizType;
    }

    public void setBizType(String bizType)
    {
        this.bizType = bizType;
    }

    public Long getBizId()
    {
        return bizId;
    }

    public void setBizId(Long bizId)
    {
        this.bizId = bizId;
    }

    public String getBizNo()
    {
        return bizNo;
    }

    public void setBizNo(String bizNo)
    {
        this.bizNo = bizNo;
    }

    public Long getWarehouseId()
    {
        return warehouseId;
    }

    public void setWarehouseId(Long warehouseId)
    {
        this.warehouseId = warehouseId;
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

    public String getDirection()
    {
        return direction;
    }

    public void setDirection(String direction)
    {
        this.direction = direction;
    }

    public BigDecimal getChangeQty()
    {
        return changeQty;
    }

    public void setChangeQty(BigDecimal changeQty)
    {
        this.changeQty = changeQty;
    }

    public BigDecimal getQtyBefore()
    {
        return qtyBefore;
    }

    public void setQtyBefore(BigDecimal qtyBefore)
    {
        this.qtyBefore = qtyBefore;
    }

    public BigDecimal getQtyAfter()
    {
        return qtyAfter;
    }

    public void setQtyAfter(BigDecimal qtyAfter)
    {
        this.qtyAfter = qtyAfter;
    }

    public BigDecimal getUnitCost()
    {
        return unitCost;
    }

    public void setUnitCost(BigDecimal unitCost)
    {
        this.unitCost = unitCost;
    }

    public BigDecimal getAmount()
    {
        return amount;
    }

    public void setAmount(BigDecimal amount)
    {
        this.amount = amount;
    }

    public Date getBusinessTime()
    {
        return businessTime;
    }

    public void setBusinessTime(Date businessTime)
    {
        this.businessTime = businessTime;
    }

    public Long getOperatorId()
    {
        return operatorId;
    }

    public void setOperatorId(Long operatorId)
    {
        this.operatorId = operatorId;
    }

    public String getOperatorName()
    {
        return operatorName;
    }

    public void setOperatorName(String operatorName)
    {
        this.operatorName = operatorName;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("txnId", getTxnId())
            .append("bizType", getBizType())
            .append("bizId", getBizId())
            .append("bizNo", getBizNo())
            .append("warehouseId", getWarehouseId())
            .append("warehouseName", getWarehouseName())
            .append("productId", getProductId())
            .append("productCode", getProductCode())
            .append("productName", getProductName())
            .append("brand", getBrand())
            .append("specModel", getSpecModel())
            .append("unit", getUnit())
            .append("direction", getDirection())
            .append("changeQty", getChangeQty())
            .append("qtyBefore", getQtyBefore())
            .append("qtyAfter", getQtyAfter())
            .append("unitCost", getUnitCost())
            .append("amount", getAmount())
            .append("businessTime", getBusinessTime())
            .append("operatorId", getOperatorId())
            .append("operatorName", getOperatorName())
            .append("remark", getRemark())
            .toString();
    }
}
