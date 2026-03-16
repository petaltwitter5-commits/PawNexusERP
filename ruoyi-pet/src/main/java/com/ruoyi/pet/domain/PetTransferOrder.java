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
 * 调拨单对象 pet_transfer_order
 */
public class PetTransferOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long transferId;

    @Excel(name = "调拨单号")
    private String transferNo;

    private Long outWarehouseId;

    @Excel(name = "调出仓")
    private String outWarehouseName;

    private Long inWarehouseId;

    @Excel(name = "调入仓")
    private String inWarehouseName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "调拨日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date transferDate;

    @Excel(name = "单据状态")
    private String status;

    @Excel(name = "审批状态")
    private String approvalStatus;

    @Excel(name = "合计数量")
    private BigDecimal totalQty;

    @Excel(name = "合计金额")
    private BigDecimal totalAmount;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "调出时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date outboundTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "调入时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date inboundTime;

    private Long reviewById;

    @Excel(name = "审核人")
    private String reviewByName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    private String delFlag;

    private List<PetTransferItem> itemList;

    public Long getTransferId()
    {
        return transferId;
    }

    public void setTransferId(Long transferId)
    {
        this.transferId = transferId;
    }

    @Xss(message = "调拨单号不能包含脚本字符")
    @Size(max = 32, message = "调拨单号不能超过32个字符")
    public String getTransferNo()
    {
        return transferNo;
    }

    public void setTransferNo(String transferNo)
    {
        this.transferNo = transferNo;
    }

    @NotNull(message = "调出仓不能为空")
    public Long getOutWarehouseId()
    {
        return outWarehouseId;
    }

    public void setOutWarehouseId(Long outWarehouseId)
    {
        this.outWarehouseId = outWarehouseId;
    }

    public String getOutWarehouseName()
    {
        return outWarehouseName;
    }

    public void setOutWarehouseName(String outWarehouseName)
    {
        this.outWarehouseName = outWarehouseName;
    }

    @NotNull(message = "调入仓不能为空")
    public Long getInWarehouseId()
    {
        return inWarehouseId;
    }

    public void setInWarehouseId(Long inWarehouseId)
    {
        this.inWarehouseId = inWarehouseId;
    }

    public String getInWarehouseName()
    {
        return inWarehouseName;
    }

    public void setInWarehouseName(String inWarehouseName)
    {
        this.inWarehouseName = inWarehouseName;
    }

    @NotNull(message = "调拨日期不能为空")
    public Date getTransferDate()
    {
        return transferDate;
    }

    public void setTransferDate(Date transferDate)
    {
        this.transferDate = transferDate;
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

    public Date getOutboundTime()
    {
        return outboundTime;
    }

    public void setOutboundTime(Date outboundTime)
    {
        this.outboundTime = outboundTime;
    }

    public Date getInboundTime()
    {
        return inboundTime;
    }

    public void setInboundTime(Date inboundTime)
    {
        this.inboundTime = inboundTime;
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
    @NotEmpty(message = "调拨明细不能为空")
    public List<PetTransferItem> getItemList()
    {
        return itemList;
    }

    public void setItemList(List<PetTransferItem> itemList)
    {
        this.itemList = itemList;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("transferId", getTransferId())
            .append("transferNo", getTransferNo())
            .append("outWarehouseId", getOutWarehouseId())
            .append("outWarehouseName", getOutWarehouseName())
            .append("inWarehouseId", getInWarehouseId())
            .append("inWarehouseName", getInWarehouseName())
            .append("transferDate", getTransferDate())
            .append("status", getStatus())
            .append("approvalStatus", getApprovalStatus())
            .append("totalQty", getTotalQty())
            .append("totalAmount", getTotalAmount())
            .append("outboundTime", getOutboundTime())
            .append("inboundTime", getInboundTime())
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
