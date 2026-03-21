package com.ruoyi.pet.domain;

import java.math.BigDecimal;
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
 * 供应商档案对象 pet_supplier
 */
public class PetSupplier extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long supplierId;

    @Excel(name = "供应商编码")
    private String supplierCode;

    @Excel(name = "供应商名称")
    private String supplierName;

    @Excel(name = "供应商类型")
    private String supplierType;

    @Excel(name = "联系人")
    private String contactName;

    @Excel(name = "联系电话")
    private String contactPhone;

    @Excel(name = "省")
    private String province;

    @Excel(name = "市")
    private String city;

    @Excel(name = "区")
    private String district;

    @Excel(name = "详细地址")
    private String address;

    @Excel(name = "授信额度")
    private BigDecimal creditLimit;

    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    private String delFlag;

    public Long getSupplierId()
    {
        return supplierId;
    }

    public void setSupplierId(Long supplierId)
    {
        this.supplierId = supplierId;
    }

    @Xss(message = "供应商编码不能包含脚本字符")
    @NotBlank(message = "供应商编码不能为空")
    @Size(max = 32, message = "供应商编码不能超过32个字符")
    public String getSupplierCode()
    {
        return supplierCode;
    }

    public void setSupplierCode(String supplierCode)
    {
        this.supplierCode = supplierCode;
    }

    @Xss(message = "供应商名称不能包含脚本字符")
    @NotBlank(message = "供应商名称不能为空")
    @Size(max = 128, message = "供应商名称不能超过128个字符")
    public String getSupplierName()
    {
        return supplierName;
    }

    public void setSupplierName(String supplierName)
    {
        this.supplierName = supplierName;
    }

    public String getSupplierType()
    {
        return supplierType;
    }

    public void setSupplierType(String supplierType)
    {
        this.supplierType = supplierType;
    }

    @Xss(message = "联系人不能包含脚本字符")
    @Size(max = 64, message = "联系人不能超过64个字符")
    public String getContactName()
    {
        return contactName;
    }

    public void setContactName(String contactName)
    {
        this.contactName = contactName;
    }

    @Size(max = 32, message = "联系电话不能超过32个字符")
    @Pattern(regexp = "^\\d*$", message = "\u8054\u7cfb\u7535\u8bdd\u53ea\u80fd\u4e3a\u6570\u5b57")
    public String getContactPhone()
    {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone)
    {
        this.contactPhone = contactPhone;
    }

    @Size(max = 64, message = "省份不能超过64个字符")
    public String getProvince()
    {
        return province;
    }

    public void setProvince(String province)
    {
        this.province = province;
    }

    @Size(max = 64, message = "城市不能超过64个字符")
    public String getCity()
    {
        return city;
    }

    public void setCity(String city)
    {
        this.city = city;
    }

    @Size(max = 64, message = "区县不能超过64个字符")
    public String getDistrict()
    {
        return district;
    }

    public void setDistrict(String district)
    {
        this.district = district;
    }

    @Xss(message = "地址不能包含脚本字符")
    @Size(max = 255, message = "地址不能超过255个字符")
    public String getAddress()
    {
        return address;
    }

    public void setAddress(String address)
    {
        this.address = address;
    }

    @NotNull(message = "信用额度不能为空")
    @DecimalMin(value = "0.00", message = "信用额度不能小于0")
    public BigDecimal getCreditLimit()
    {
        return creditLimit;
    }

    public void setCreditLimit(BigDecimal creditLimit)
    {
        this.creditLimit = creditLimit;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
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
            .append("supplierId", getSupplierId())
            .append("supplierCode", getSupplierCode())
            .append("supplierName", getSupplierName())
            .append("supplierType", getSupplierType())
            .append("contactName", getContactName())
            .append("contactPhone", getContactPhone())
            .append("province", getProvince())
            .append("city", getCity())
            .append("district", getDistrict())
            .append("address", getAddress())
            .append("creditLimit", getCreditLimit())
            .append("status", getStatus())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
