package com.ruoyi.pet.domain;

import java.math.BigDecimal;
import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.xss.Xss;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * 商品档案对象 pet_product
 */
public class PetProduct extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long productId;

    @Excel(name = "商品编码")
    private String productCode;

    @Excel(name = "商品名称")
    private String productName;

    private Long categoryId;

    @Excel(name = "商品分类")
    private String categoryName;

    @Excel(name = "规格型号")
    private String specModel;

    @Excel(name = "计量单位")
    private String unit;

    @Excel(name = "条码")
    private String barcode;

    @Excel(name = "品牌")
    private String brand;

    @Excel(name = "采购价")
    private BigDecimal costPrice;

    @Excel(name = "批发价")
    private BigDecimal wholesalePrice;

    @Excel(name = "零售价")
    private BigDecimal retailPrice;

    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    private List<PetStock> stockConfigs;

    private String delFlag;

    public Long getProductId()
    {
        return productId;
    }

    public void setProductId(Long productId)
    {
        this.productId = productId;
    }

    @Xss(message = "商品编码不能包含脚本字符")
    @NotBlank(message = "商品编码不能为空")
    @Size(max = 32, message = "商品编码不能超过32个字符")
    public String getProductCode()
    {
        return productCode;
    }

    public void setProductCode(String productCode)
    {
        this.productCode = productCode;
    }

    @Xss(message = "商品名称不能包含脚本字符")
    @NotBlank(message = "商品名称不能为空")
    @Size(max = 128, message = "商品名称不能超过128个字符")
    public String getProductName()
    {
        return productName;
    }

    public void setProductName(String productName)
    {
        this.productName = productName;
    }

    public Long getCategoryId()
    {
        return categoryId;
    }

    public void setCategoryId(Long categoryId)
    {
        this.categoryId = categoryId;
    }

    public String getCategoryName()
    {
        return categoryName;
    }

    public void setCategoryName(String categoryName)
    {
        this.categoryName = categoryName;
    }

    @Xss(message = "规格型号不能包含脚本字符")
    @Size(max = 128, message = "规格型号不能超过128个字符")
    public String getSpecModel()
    {
        return specModel;
    }

    public void setSpecModel(String specModel)
    {
        this.specModel = specModel;
    }

    @Xss(message = "计量单位不能包含脚本字符")
    @Size(max = 32, message = "计量单位不能超过32个字符")
    public String getUnit()
    {
        return unit;
    }

    public void setUnit(String unit)
    {
        this.unit = unit;
    }

    @Size(max = 64, message = "条码不能超过64个字符")
    @Pattern(regexp = "^\\d*$", message = "\u6761\u7801\u53ea\u80fd\u4e3a\u6570\u5b57")
    public String getBarcode()
    {
        return barcode;
    }

    public void setBarcode(String barcode)
    {
        this.barcode = barcode;
    }

    @Xss(message = "品牌不能包含脚本字符")
    @Size(max = 64, message = "品牌不能超过64个字符")
    public String getBrand()
    {
        return brand;
    }

    public void setBrand(String brand)
    {
        this.brand = brand;
    }

    @NotNull(message = "采购价不能为空")
    @DecimalMin(value = "0.00", message = "采购价不能小于0")
    public BigDecimal getCostPrice()
    {
        return costPrice;
    }

    public void setCostPrice(BigDecimal costPrice)
    {
        this.costPrice = costPrice;
    }

    @NotNull(message = "批发价不能为空")
    @DecimalMin(value = "0.00", message = "批发价不能小于0")
    public BigDecimal getWholesalePrice()
    {
        return wholesalePrice;
    }

    public void setWholesalePrice(BigDecimal wholesalePrice)
    {
        this.wholesalePrice = wholesalePrice;
    }

    @NotNull(message = "零售价不能为空")
    @DecimalMin(value = "0.00", message = "零售价不能小于0")
    public BigDecimal getRetailPrice()
    {
        return retailPrice;
    }

    public void setRetailPrice(BigDecimal retailPrice)
    {
        this.retailPrice = retailPrice;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public List<PetStock> getStockConfigs()
    {
        return stockConfigs;
    }

    public void setStockConfigs(List<PetStock> stockConfigs)
    {
        this.stockConfigs = stockConfigs;
    }

    public String getDelFlag()
    {
        return delFlag;
    }

    public void setDelFlag(String delFlag)
    {
        this.delFlag = delFlag;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("productId", getProductId())
            .append("productCode", getProductCode())
            .append("productName", getProductName())
            .append("categoryId", getCategoryId())
            .append("categoryName", getCategoryName())
            .append("specModel", getSpecModel())
            .append("unit", getUnit())
            .append("barcode", getBarcode())
            .append("brand", getBrand())
            .append("costPrice", getCostPrice())
            .append("wholesalePrice", getWholesalePrice())
            .append("retailPrice", getRetailPrice())
            .append("status", getStatus())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
