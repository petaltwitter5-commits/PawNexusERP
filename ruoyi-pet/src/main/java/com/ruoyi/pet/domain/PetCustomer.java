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
 * 客户档案对象 pet_customer
 */
public class PetCustomer extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private Long customerId;

    @Excel(name = "客户编码")
    private String customerCode;

    @Excel(name = "客户名称")
    private String customerName;

    @Excel(name = "客户类型", readConverterExp = "NORMAL=普通客户,DEALER=经销客户,VIP=VIP客户")
    private String customerType;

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

    @Excel(name = "信用额度")
    private BigDecimal creditLimit;

    private Long salespersonId;

    @Excel(name = "跟进业务员")
    private String salespersonName;

    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    private String delFlag;

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    @Xss(message = "客户编码不能包含脚本字符")
    @NotBlank(message = "客户编码不能为空")
    @Size(max = 32, message = "客户编码不能超过32个字符")
    public String getCustomerCode() {
        return customerCode;
    }

    public void setCustomerCode(String customerCode) {
        this.customerCode = customerCode;
    }

    @Xss(message = "客户名称不能包含脚本字符")
    @NotBlank(message = "客户名称不能为空")
    @Size(max = 128, message = "客户名称不能超过128个字符")
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    @Xss(message = "联系人不能包含脚本字符")
    @Size(max = 64, message = "联系人不能超过64个字符")
    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    @Size(max = 32, message = "联系电话不能超过32个字符")
    @Pattern(regexp = "^\\d*$", message = "联系电话只能为数字")
    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    @Size(max = 64, message = "省份不能超过64个字符")
    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    @Size(max = 64, message = "城市不能超过64个字符")
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Size(max = 64, message = "区县不能超过64个字符")
    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    @Xss(message = "地址不能包含脚本字符")
    @Size(max = 255, message = "地址不能超过255个字符")
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @NotNull(message = "信用额度不能为空")
    @DecimalMin(value = "0.00", message = "信用额度不能小于0")
    public BigDecimal getCreditLimit() {
        return creditLimit;
    }

    public void setCreditLimit(BigDecimal creditLimit) {
        this.creditLimit = creditLimit;
    }

    public Long getSalespersonId() {
        return salespersonId;
    }

    public void setSalespersonId(Long salespersonId) {
        this.salespersonId = salespersonId;
    }

    @Xss(message = "业务员不能包含脚本字符")
    @Size(max = 64, message = "业务员不能超过64个字符")
    public String getSalespersonName() {
        return salespersonName;
    }

    public void setSalespersonName(String salespersonName) {
        this.salespersonName = salespersonName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("customerId", getCustomerId())
                .append("customerCode", getCustomerCode())
                .append("customerName", getCustomerName())
                .append("customerType", getCustomerType())
                .append("contactName", getContactName())
                .append("contactPhone", getContactPhone())
                .append("province", getProvince())
                .append("city", getCity())
                .append("district", getDistrict())
                .append("address", getAddress())
                .append("creditLimit", getCreditLimit())
                .append("salespersonId", getSalespersonId())
                .append("salespersonName", getSalespersonName())
                .append("status", getStatus())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
