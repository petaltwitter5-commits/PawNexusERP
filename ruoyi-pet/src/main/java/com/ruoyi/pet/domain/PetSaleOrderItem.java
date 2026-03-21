package com.ruoyi.pet.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

/**
 * 销售订单明细对象 pet_sale_order_item
 */
public class PetSaleOrderItem extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long itemId;

    private Long orderId;

    private Integer lineNo;

    private Long productId;

    @Excel(name = "商品编码")
    private String productCode;

    @Excel(name = "商品名称")
    private String productName;

    @Excel(name = "规格型号")
    private String specModel;

    @Excel(name = "单位")
    private String unit;

    @Excel(name = "销售数量")
    private BigDecimal qty;

    @Excel(name = "销售单价")
    private BigDecimal unitPrice;

    @Excel(name = "优惠金额")
    private BigDecimal discountAmount;

    @Excel(name = "税率")
    private BigDecimal taxRate;

    @Excel(name = "税额")
    private BigDecimal taxAmount;

    @Excel(name = "行金额")
    private BigDecimal lineAmount;

    private BigDecimal shippedQty;

    private BigDecimal returnedQty;

    public Long getItemId()
    {
        return itemId;
    }

    public void setItemId(Long itemId)
    {
        this.itemId = itemId;
    }

    public Long getOrderId()
    {
        return orderId;
    }

    public void setOrderId(Long orderId)
    {
        this.orderId = orderId;
    }

    public Integer getLineNo()
    {
        return lineNo;
    }

    public void setLineNo(Integer lineNo)
    {
        this.lineNo = lineNo;
    }

    @NotNull(message = "商品不能为空")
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

    @NotNull(message = "销售数量不能为空")
    @DecimalMin(value = "0.001", message = "销售数量必须大于0，请输入普通数字，最多3位小数，不支持科学计数法")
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

    @NotNull(message = "优惠金额不能为空")
    @DecimalMin(value = "0.00", message = "优惠金额不能小于0")
    public BigDecimal getDiscountAmount()
    {
        return discountAmount;
    }

    public void setDiscountAmount(BigDecimal discountAmount)
    {
        this.discountAmount = discountAmount;
    }

    public BigDecimal getTaxRate()
    {
        return taxRate;
    }

    public void setTaxRate(BigDecimal taxRate)
    {
        this.taxRate = taxRate;
    }

    @NotNull(message = "税额不能为空")
    @DecimalMin(value = "0.00", message = "税额不能小于0")
    public BigDecimal getTaxAmount()
    {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount)
    {
        this.taxAmount = taxAmount;
    }

    public BigDecimal getLineAmount()
    {
        return lineAmount;
    }

    public void setLineAmount(BigDecimal lineAmount)
    {
        this.lineAmount = lineAmount;
    }

    public BigDecimal getShippedQty()
    {
        return shippedQty;
    }

    public void setShippedQty(BigDecimal shippedQty)
    {
        this.shippedQty = shippedQty;
    }

    public BigDecimal getReturnedQty()
    {
        return returnedQty;
    }

    public void setReturnedQty(BigDecimal returnedQty)
    {
        this.returnedQty = returnedQty;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("itemId", getItemId())
            .append("orderId", getOrderId())
            .append("lineNo", getLineNo())
            .append("productId", getProductId())
            .append("productCode", getProductCode())
            .append("productName", getProductName())
            .append("specModel", getSpecModel())
            .append("unit", getUnit())
            .append("qty", getQty())
            .append("unitPrice", getUnitPrice())
            .append("discountAmount", getDiscountAmount())
            .append("taxRate", getTaxRate())
            .append("taxAmount", getTaxAmount())
            .append("lineAmount", getLineAmount())
            .append("shippedQty", getShippedQty())
            .append("returnedQty", getReturnedQty())
            .append("remark", getRemark())
            .toString();
    }
}
