package com.ruoyi.pet.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PetSaleExchange extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long exchangeId;

    @Excel(name = "换货单号")
    private String exchangeNo;

    private Long saleOrderId;

    @Excel(name = "原销售单号")
    private String saleOrderNo;

    @NotNull(message = "客户ID不能为空")
    @Positive(message = "客户ID必须为正整数")
    private Long customerId;

    @Excel(name = "客户名称")
    private String customerName;

    private Long warehouseId;

    @Excel(name = "处理仓库")
    private String warehouseName;

    @Excel(name = "换货模式")
    private String exchangeMode;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "换货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date exchangeDate;

    @Excel(name = "单据状态")
    private String status;

    @Excel(name = "审批状态")
    private String approvalStatus;

    @Excel(name = "退回金额")
    private BigDecimal returnAmount;

    @Excel(name = "换出金额")
    private BigDecimal exchangeAmount;

    @Excel(name = "差价金额")
    private BigDecimal differenceAmount;

    private Long reviewById;

    @Excel(name = "审核人")
    private String reviewByName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    private String delFlag;

    public Long getExchangeId() { return exchangeId; }
    public void setExchangeId(Long exchangeId) { this.exchangeId = exchangeId; }
    public String getExchangeNo() { return exchangeNo; }
    public void setExchangeNo(String exchangeNo) { this.exchangeNo = exchangeNo; }
    public Long getSaleOrderId() { return saleOrderId; }
    public void setSaleOrderId(Long saleOrderId) { this.saleOrderId = saleOrderId; }
    public String getSaleOrderNo() { return saleOrderNo; }
    public void setSaleOrderNo(String saleOrderNo) { this.saleOrderNo = saleOrderNo; }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public Long getWarehouseId() { return warehouseId; }
    public void setWarehouseId(Long warehouseId) { this.warehouseId = warehouseId; }
    public String getWarehouseName() { return warehouseName; }
    public void setWarehouseName(String warehouseName) { this.warehouseName = warehouseName; }
    public String getExchangeMode() { return exchangeMode; }
    public void setExchangeMode(String exchangeMode) { this.exchangeMode = exchangeMode; }
    public Date getExchangeDate() { return exchangeDate; }
    public void setExchangeDate(Date exchangeDate) { this.exchangeDate = exchangeDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getApprovalStatus() { return approvalStatus; }
    public void setApprovalStatus(String approvalStatus) { this.approvalStatus = approvalStatus; }
    @NotNull(message = "退回金额不能为空")
    @DecimalMin(value = "0.00", message = "退回金额不能小于0")
    public BigDecimal getReturnAmount() { return returnAmount; }
    public void setReturnAmount(BigDecimal returnAmount) { this.returnAmount = returnAmount; }
    @NotNull(message = "换出金额不能为空")
    @DecimalMin(value = "0.00", message = "换出金额不能小于0")
    public BigDecimal getExchangeAmount() { return exchangeAmount; }
    public void setExchangeAmount(BigDecimal exchangeAmount) { this.exchangeAmount = exchangeAmount; }
    public BigDecimal getDifferenceAmount() { return differenceAmount; }
    public void setDifferenceAmount(BigDecimal differenceAmount) { this.differenceAmount = differenceAmount; }
    public Long getReviewById() { return reviewById; }
    public void setReviewById(Long reviewById) { this.reviewById = reviewById; }
    public String getReviewByName() { return reviewByName; }
    public void setReviewByName(String reviewByName) { this.reviewByName = reviewByName; }
    public Date getReviewTime() { return reviewTime; }
    public void setReviewTime(Date reviewTime) { this.reviewTime = reviewTime; }
    public String getDelFlag() { return delFlag; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }
}
