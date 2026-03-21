package com.ruoyi.pet.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.xss.Xss;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 销售订单对象 pet_sale_order
 */
public class PetSaleOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long orderId;

    @Excel(name = "销售单号")
    private String orderNo;

    private Long customerId;

    @Excel(name = "客户名称")
    private String customerName;

    private Long warehouseId;

    @Excel(name = "发货仓库")
    private String warehouseName;

    private Long salespersonId;

    @Excel(name = "业务员")
    private String salespersonName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "订单日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderDate;

    @Excel(name = "单据状态")
    private String status;

    @Excel(name = "审批状态")
    private String approvalStatus;

    @Excel(name = "出库状态")
    private String outboundStatus;

    @Excel(name = "合计数量")
    private BigDecimal totalQty;

    @Excel(name = "合计金额")
    private BigDecimal totalAmount;

    @Excel(name = "整单优惠")
    private BigDecimal discountAmount;

    @Excel(name = "应收金额")
    private BigDecimal receivableAmount;

    @Excel(name = "已收金额")
    private BigDecimal paidAmount;

    private Long reviewById;

    @Excel(name = "审核人")
    private String reviewByName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    private String delFlag;

    private List<PetSaleOrderItem> itemList;

    private List<PetApprovalLog> approvalLogList;

    public Long getOrderId()
    {
        return orderId;
    }

    public void setOrderId(Long orderId)
    {
        this.orderId = orderId;
    }

    @Xss(message = "销售单号不能包含脚本字符")
    @Size(max = 32, message = "销售单号不能超过32个字符")
    public String getOrderNo()
    {
        return orderNo;
    }

    public void setOrderNo(String orderNo)
    {
        this.orderNo = orderNo;
    }

    @NotNull(message = "客户不能为空")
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

    @NotNull(message = "订单日期不能为空")
    public Date getOrderDate()
    {
        return orderDate;
    }

    public void setOrderDate(Date orderDate)
    {
        this.orderDate = orderDate;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getApprovalStatus()
    {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus)
    {
        this.approvalStatus = approvalStatus;
    }

    public String getOutboundStatus()
    {
        return outboundStatus;
    }

    public void setOutboundStatus(String outboundStatus)
    {
        this.outboundStatus = outboundStatus;
    }

    public BigDecimal getTotalQty()
    {
        return totalQty;
    }

    public void setTotalQty(BigDecimal totalQty)
    {
        this.totalQty = totalQty;
    }

    public BigDecimal getTotalAmount()
    {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount)
    {
        this.totalAmount = totalAmount;
    }

    @NotNull(message = "整单优惠不能为空")
    @DecimalMin(value = "0.00", message = "整单优惠不能小于0")
    public BigDecimal getDiscountAmount()
    {
        return discountAmount;
    }

    public void setDiscountAmount(BigDecimal discountAmount)
    {
        this.discountAmount = discountAmount;
    }

    public BigDecimal getReceivableAmount()
    {
        return receivableAmount;
    }

    public void setReceivableAmount(BigDecimal receivableAmount)
    {
        this.receivableAmount = receivableAmount;
    }

    @NotNull(message = "已收金额不能为空")
    @DecimalMin(value = "0.00", message = "已收金额不能小于0")
    public BigDecimal getPaidAmount()
    {
        return paidAmount;
    }

    public void setPaidAmount(BigDecimal paidAmount)
    {
        this.paidAmount = paidAmount;
    }

    public Long getReviewById()
    {
        return reviewById;
    }

    public void setReviewById(Long reviewById)
    {
        this.reviewById = reviewById;
    }

    public String getReviewByName()
    {
        return reviewByName;
    }

    public void setReviewByName(String reviewByName)
    {
        this.reviewByName = reviewByName;
    }

    public Date getReviewTime()
    {
        return reviewTime;
    }

    public void setReviewTime(Date reviewTime)
    {
        this.reviewTime = reviewTime;
    }

    public String getDelFlag()
    {
        return delFlag;
    }

    public void setDelFlag(String delFlag)
    {
        this.delFlag = delFlag;
    }

    @Valid
    @NotEmpty(message = "销售订单明细不能为空")
    public List<PetSaleOrderItem> getItemList()
    {
        return itemList;
    }

    public void setItemList(List<PetSaleOrderItem> itemList)
    {
        this.itemList = itemList;
    }

    public List<PetApprovalLog> getApprovalLogList()
    {
        return approvalLogList;
    }

    public void setApprovalLogList(List<PetApprovalLog> approvalLogList)
    {
        this.approvalLogList = approvalLogList;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("orderId", getOrderId())
            .append("orderNo", getOrderNo())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("warehouseId", getWarehouseId())
            .append("warehouseName", getWarehouseName())
            .append("salespersonId", getSalespersonId())
            .append("salespersonName", getSalespersonName())
            .append("orderDate", getOrderDate())
            .append("status", getStatus())
            .append("approvalStatus", getApprovalStatus())
            .append("outboundStatus", getOutboundStatus())
            .append("totalQty", getTotalQty())
            .append("totalAmount", getTotalAmount())
            .append("discountAmount", getDiscountAmount())
            .append("receivableAmount", getReceivableAmount())
            .append("paidAmount", getPaidAmount())
            .append("reviewById", getReviewById())
            .append("reviewByName", getReviewByName())
            .append("reviewTime", getReviewTime())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("itemList", getItemList())
            .append("approvalLogList", getApprovalLogList())
            .toString();
    }
}
