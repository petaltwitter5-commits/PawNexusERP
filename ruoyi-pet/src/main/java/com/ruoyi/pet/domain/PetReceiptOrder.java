package com.ruoyi.pet.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PetReceiptOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long receiptId;

    @Excel(name = "收款单号")
    private String receiptNo;

    private String sourceType;

    @NotNull(message = "来源单据不能为空")
    @Positive(message = "来源单据ID必须为正整数")
    private Long sourceId;

    @Excel(name = "来源单号")
    private String sourceNo;

    private Long customerId;

    @Excel(name = "客户名称")
    private String customerName;

    private Long salespersonId;

    @Excel(name = "业务员")
    private String salespersonName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "收款日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date receiptDate;

    @Excel(name = "收款方式")
    private String payMethod;

    @Excel(name = "收款金额")
    @NotNull(message = "收款金额不能为空")
    @DecimalMin(value = "0.01", message = "收款金额必须大于0")
    private BigDecimal amount;

    @Excel(name = "已核销金额")
    private BigDecimal settledAmount;

    @Excel(name = "状态")
    private String status;

    public Long getReceiptId()
    {
        return receiptId;
    }

    public void setReceiptId(Long receiptId)
    {
        this.receiptId = receiptId;
    }

    public String getReceiptNo()
    {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo)
    {
        this.receiptNo = receiptNo;
    }

    public String getSourceType()
    {
        return sourceType;
    }

    public void setSourceType(String sourceType)
    {
        this.sourceType = sourceType;
    }

    public Long getSourceId()
    {
        return sourceId;
    }

    public void setSourceId(Long sourceId)
    {
        this.sourceId = sourceId;
    }

    public String getSourceNo()
    {
        return sourceNo;
    }

    public void setSourceNo(String sourceNo)
    {
        this.sourceNo = sourceNo;
    }

    public Long getCustomerId()
    {
        return customerId;
    }

    public void setCustomerId(Long customerId)
    {
        this.customerId = customerId;
    }

    public String getCustomerName()
    {
        return customerName;
    }

    public void setCustomerName(String customerName)
    {
        this.customerName = customerName;
    }

    public Long getSalespersonId()
    {
        return salespersonId;
    }

    public void setSalespersonId(Long salespersonId)
    {
        this.salespersonId = salespersonId;
    }

    public String getSalespersonName()
    {
        return salespersonName;
    }

    public void setSalespersonName(String salespersonName)
    {
        this.salespersonName = salespersonName;
    }

    public Date getReceiptDate()
    {
        return receiptDate;
    }

    public void setReceiptDate(Date receiptDate)
    {
        this.receiptDate = receiptDate;
    }

    public String getPayMethod()
    {
        return payMethod;
    }

    public void setPayMethod(String payMethod)
    {
        this.payMethod = payMethod;
    }

    public BigDecimal getAmount()
    {
        return amount;
    }

    public void setAmount(BigDecimal amount)
    {
        this.amount = amount;
    }

    public BigDecimal getSettledAmount()
    {
        return settledAmount;
    }

    public void setSettledAmount(BigDecimal settledAmount)
    {
        this.settledAmount = settledAmount;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }
}
