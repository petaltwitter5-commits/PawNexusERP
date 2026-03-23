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
 * 采购订单对象 pet_purchase_order
 */
public class PetPurchaseOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long orderId;

    @Excel(name = "采购单号")
    private String orderNo;

    private Long supplierId;

    @Excel(name = "供应商名称")
    private String supplierName;

    private Long warehouseId;

    @Excel(name = "收货仓库")
    private String warehouseName;

    private Long purchaserId;

    @Excel(name = "采购员")
    private String purchaserName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "订单日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderDate;

    @Excel(name = "单据状态")
    private String status;

    @Excel(name = "审批状态")
    private String approvalStatus;

    @Excel(name = "入库状态")
    private String receiptStatus;

    @Excel(name = "合计数量")
    private BigDecimal totalQty;

    @Excel(name = "采购金额")
    private BigDecimal totalAmount;

    @Excel(name = "已付金额")
    private BigDecimal paidAmount;

    private Long reviewById;

    @Excel(name = "审核人")
    private String reviewByName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    private String delFlag;

    private List<PetPurchaseOrderItem> itemList;

    private List<PetApprovalLog> approvalLogList;

    public Long getOrderId()
    {
        return orderId;
    }

    public void setOrderId(Long orderId)
    {
        this.orderId = orderId;
    }

    @Xss(message = "采购单号不能包含脚本字符")
    @Size(max = 32, message = "采购单号不能超过32个字符")
    public String getOrderNo()
    {
        return orderNo;
    }

    public void setOrderNo(String orderNo)
    {
        this.orderNo = orderNo;
    }

    @NotNull(message = "供应商不能为空")
    public Long getSupplierId()
    {
        return supplierId;
    }

    public void setSupplierId(Long supplierId)
    {
        this.supplierId = supplierId;
    }

    public String getSupplierName()
    {
        return supplierName;
    }

    public void setSupplierName(String supplierName)
    {
        this.supplierName = supplierName;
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

    public Long getPurchaserId()
    {
        return purchaserId;
    }

    public void setPurchaserId(Long purchaserId)
    {
        this.purchaserId = purchaserId;
    }

    public String getPurchaserName()
    {
        return purchaserName;
    }

    public void setPurchaserName(String purchaserName)
    {
        this.purchaserName = purchaserName;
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

    public String getReceiptStatus()
    {
        return receiptStatus;
    }

    public void setReceiptStatus(String receiptStatus)
    {
        this.receiptStatus = receiptStatus;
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

    @NotNull(message = "已付金额不能为空")
    @DecimalMin(value = "0.00", message = "已付金额不能小于0")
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
    @NotEmpty(message = "采购订单明细不能为空")
    public List<PetPurchaseOrderItem> getItemList()
    {
        return itemList;
    }

    public void setItemList(List<PetPurchaseOrderItem> itemList)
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
            .append("supplierId", getSupplierId())
            .append("supplierName", getSupplierName())
            .append("warehouseId", getWarehouseId())
            .append("warehouseName", getWarehouseName())
            .append("purchaserId", getPurchaserId())
            .append("purchaserName", getPurchaserName())
            .append("orderDate", getOrderDate())
            .append("status", getStatus())
            .append("approvalStatus", getApprovalStatus())
            .append("receiptStatus", getReceiptStatus())
            .append("totalQty", getTotalQty())
            .append("totalAmount", getTotalAmount())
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
