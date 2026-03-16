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
 * 采购入库单对象 pet_purchase_receipt
 */
public class PetPurchaseReceipt extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long receiptId;

    @Excel(name = "入库单号")
    private String receiptNo;

    private Long purchaseOrderId;

    @Excel(name = "采购单号")
    private String purchaseOrderNo;

    private Long supplierId;

    @Excel(name = "供应商名称")
    private String supplierName;

    private Long warehouseId;

    @Excel(name = "入库仓库")
    private String warehouseName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入库日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date receiptDate;

    @Excel(name = "单据状态")
    private String status;

    @Excel(name = "合计数量")
    private BigDecimal totalQty;

    @Excel(name = "入库金额")
    private BigDecimal totalAmount;

    @Excel(name = "应付金额")
    private BigDecimal apAmount;

    private Long operatorId;

    @Excel(name = "操作人")
    private String operatorName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "完成时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date finishTime;

    private String delFlag;

    private List<PetPurchaseReceiptItem> itemList;

    public Long getReceiptId()
    {
        return receiptId;
    }

    public void setReceiptId(Long receiptId)
    {
        this.receiptId = receiptId;
    }

    @Xss(message = "入库单号不能包含脚本字符")
    @Size(max = 32, message = "入库单号不能超过32个字符")
    public String getReceiptNo()
    {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo)
    {
        this.receiptNo = receiptNo;
    }

    @NotNull(message = "来源采购订单不能为空")
    public Long getPurchaseOrderId()
    {
        return purchaseOrderId;
    }

    public void setPurchaseOrderId(Long purchaseOrderId)
    {
        this.purchaseOrderId = purchaseOrderId;
    }

    public String getPurchaseOrderNo()
    {
        return purchaseOrderNo;
    }

    public void setPurchaseOrderNo(String purchaseOrderNo)
    {
        this.purchaseOrderNo = purchaseOrderNo;
    }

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

    @NotNull(message = "入库日期不能为空")
    public Date getReceiptDate()
    {
        return receiptDate;
    }

    public void setReceiptDate(Date receiptDate)
    {
        this.receiptDate = receiptDate;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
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

    public BigDecimal getApAmount()
    {
        return apAmount;
    }

    public void setApAmount(BigDecimal apAmount)
    {
        this.apAmount = apAmount;
    }

    public Long getOperatorId()
    {
        return operatorId;
    }

    public void setOperatorId(Long operatorId)
    {
        this.operatorId = operatorId;
    }

    public String getOperatorName()
    {
        return operatorName;
    }

    public void setOperatorName(String operatorName)
    {
        this.operatorName = operatorName;
    }

    public Date getFinishTime()
    {
        return finishTime;
    }

    public void setFinishTime(Date finishTime)
    {
        this.finishTime = finishTime;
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
    @NotEmpty(message = "采购入库明细不能为空")
    public List<PetPurchaseReceiptItem> getItemList()
    {
        return itemList;
    }

    public void setItemList(List<PetPurchaseReceiptItem> itemList)
    {
        this.itemList = itemList;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("receiptId", getReceiptId())
            .append("receiptNo", getReceiptNo())
            .append("purchaseOrderId", getPurchaseOrderId())
            .append("purchaseOrderNo", getPurchaseOrderNo())
            .append("supplierId", getSupplierId())
            .append("supplierName", getSupplierName())
            .append("warehouseId", getWarehouseId())
            .append("warehouseName", getWarehouseName())
            .append("receiptDate", getReceiptDate())
            .append("status", getStatus())
            .append("totalQty", getTotalQty())
            .append("totalAmount", getTotalAmount())
            .append("apAmount", getApAmount())
            .append("operatorId", getOperatorId())
            .append("operatorName", getOperatorName())
            .append("finishTime", getFinishTime())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("itemList", getItemList())
            .toString();
    }
}
