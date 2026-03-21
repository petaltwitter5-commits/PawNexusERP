package com.ruoyi.pet.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

/**
 * 销售出库明细对象 pet_sale_outbound_item
 */
public class PetSaleOutboundItem extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long itemId;

    private Long outboundId;

    private Integer lineNo;

    private Long saleOrderItemId;

    private Long productId;

    @Excel(name = "商品编码")
    private String productCode;

    @Excel(name = "商品名称")
    private String productName;

    @Excel(name = "规格型号")
    private String specModel;

    @Excel(name = "单位")
    private String unit;

    @Excel(name = "出库数量")
    private BigDecimal qty;

    @Excel(name = "销售单价")
    private BigDecimal unitPrice;

    @Excel(name = "行金额")
    private BigDecimal lineAmount;

    public Long getItemId()
    {
        return itemId;
    }

    public void setItemId(Long itemId)
    {
        this.itemId = itemId;
    }

    public Long getOutboundId()
    {
        return outboundId;
    }

    public void setOutboundId(Long outboundId)
    {
        this.outboundId = outboundId;
    }

    public Integer getLineNo()
    {
        return lineNo;
    }

    public void setLineNo(Integer lineNo)
    {
        this.lineNo = lineNo;
    }

    @NotNull(message = "来源销售订单行不能为空")
    public Long getSaleOrderItemId()
    {
        return saleOrderItemId;
    }

    public void setSaleOrderItemId(Long saleOrderItemId)
    {
        this.saleOrderItemId = saleOrderItemId;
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

    @NotNull(message = "出库数量不能为空")
    @DecimalMin(value = "0.001", message = "出库数量必须大于0，请输入普通数字，最多3位小数，不支持科学计数法")
    public BigDecimal getQty()
    {
        return qty;
    }

    public void setQty(BigDecimal qty)
    {
        this.qty = qty;
    }

    @NotNull(message = "销售单价不能为空")
    @DecimalMin(value = "0.00", message = "销售单价不能小于0")
    public BigDecimal getUnitPrice()
    {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice)
    {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getLineAmount()
    {
        return lineAmount;
    }

    public void setLineAmount(BigDecimal lineAmount)
    {
        this.lineAmount = lineAmount;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("itemId", getItemId())
            .append("outboundId", getOutboundId())
            .append("lineNo", getLineNo())
            .append("saleOrderItemId", getSaleOrderItemId())
            .append("productId", getProductId())
            .append("productCode", getProductCode())
            .append("productName", getProductName())
            .append("specModel", getSpecModel())
            .append("unit", getUnit())
            .append("qty", getQty())
            .append("unitPrice", getUnitPrice())
            .append("lineAmount", getLineAmount())
            .append("remark", getRemark())
            .toString();
    }
}
