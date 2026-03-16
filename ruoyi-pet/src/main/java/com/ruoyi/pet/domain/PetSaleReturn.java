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
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 销售退货单对象 pet_sale_return
 */
public class PetSaleReturn extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long returnId;

    @Excel(name = "退货单号")
    private String returnNo;

    private Long saleOrderId;

    @Excel(name = "原销售单号")
    private String saleOrderNo;

    private Long customerId;

    @Excel(name = "客户名称")
    private String customerName;

    private Long warehouseId;

    @Excel(name = "退回仓库")
    private String warehouseName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "退货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date returnDate;

    @Excel(name = "单据状态")
    private String status;

    @Excel(name = "审批状态")
    private String approvalStatus;

    @Excel(name = "合计数量")
    private BigDecimal totalQty;

    @Excel(name = "合计金额")
    private BigDecimal totalAmount;

    @Excel(name = "冲减应收")
    private BigDecimal offsetReceivableAmount;

    private Long reviewById;

    @Excel(name = "审核人")
    private String reviewByName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    private String delFlag;

    private List<PetSaleReturnItem> itemList;

    public Long getReturnId()
    {
        return returnId;
    }

    public void setReturnId(Long returnId)
    {
        this.returnId = returnId;
    }

    @Xss(message = "退货单号不能包含脚本字符")
    @Size(max = 32, message = "退货单号不能超过32个字符")
    public String getReturnNo()
    {
        return returnNo;
    }

    public void setReturnNo(String returnNo)
    {
        this.returnNo = returnNo;
    }

    @NotNull(message = "来源销售订单不能为空")
    public Long getSaleOrderId()
    {
        return saleOrderId;
    }

    public void setSaleOrderId(Long saleOrderId)
    {
        this.saleOrderId = saleOrderId;
    }

    public String getSaleOrderNo()
    {
        return saleOrderNo;
    }

    public void setSaleOrderNo(String saleOrderNo)
    {
        this.saleOrderNo = saleOrderNo;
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

    @NotNull(message = "退货日期不能为空")
    public Date getReturnDate()
    {
        return returnDate;
    }

    public void setReturnDate(Date returnDate)
    {
        this.returnDate = returnDate;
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

    public BigDecimal getOffsetReceivableAmount()
    {
        return offsetReceivableAmount;
    }

    public void setOffsetReceivableAmount(BigDecimal offsetReceivableAmount)
    {
        this.offsetReceivableAmount = offsetReceivableAmount;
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
    @NotEmpty(message = "销售退货明细不能为空")
    public List<PetSaleReturnItem> getItemList()
    {
        return itemList;
    }

    public void setItemList(List<PetSaleReturnItem> itemList)
    {
        this.itemList = itemList;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("returnId", getReturnId())
            .append("returnNo", getReturnNo())
            .append("saleOrderId", getSaleOrderId())
            .append("saleOrderNo", getSaleOrderNo())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("warehouseId", getWarehouseId())
            .append("warehouseName", getWarehouseName())
            .append("returnDate", getReturnDate())
            .append("status", getStatus())
            .append("approvalStatus", getApprovalStatus())
            .append("totalQty", getTotalQty())
            .append("totalAmount", getTotalAmount())
            .append("offsetReceivableAmount", getOffsetReceivableAmount())
            .append("reviewById", getReviewById())
            .append("reviewByName", getReviewByName())
            .append("reviewTime", getReviewTime())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("itemList", getItemList())
            .toString();
    }
}
