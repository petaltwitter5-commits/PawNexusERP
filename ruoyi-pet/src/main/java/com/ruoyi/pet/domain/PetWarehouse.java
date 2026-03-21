package com.ruoyi.pet.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.xss.Xss;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * 仓库档案对象 pet_warehouse
 */
public class PetWarehouse extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long warehouseId;

    @Excel(name = "仓库编码")
    private String warehouseCode;

    @Excel(name = "仓库名称")
    private String warehouseName;

    @Excel(name = "仓库类型")
    private String warehouseType;

    private Long managerId;

    @Excel(name = "负责人")
    private String managerName;

    @Excel(name = "联系电话")
    private String phone;

    @Excel(name = "仓库地址")
    private String address;

    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    private String delFlag;

    public Long getWarehouseId()
    {
        return warehouseId;
    }

    public void setWarehouseId(Long warehouseId)
    {
        this.warehouseId = warehouseId;
    }

    @Xss(message = "仓库编码不能包含脚本字符")
    @NotBlank(message = "仓库编码不能为空")
    @Size(max = 32, message = "仓库编码不能超过32个字符")
    public String getWarehouseCode()
    {
        return warehouseCode;
    }

    public void setWarehouseCode(String warehouseCode)
    {
        this.warehouseCode = warehouseCode;
    }

    @Xss(message = "仓库名称不能包含脚本字符")
    @NotBlank(message = "仓库名称不能为空")
    @Size(max = 128, message = "仓库名称不能超过128个字符")
    public String getWarehouseName()
    {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName)
    {
        this.warehouseName = warehouseName;
    }

    public String getWarehouseType()
    {
        return warehouseType;
    }

    public void setWarehouseType(String warehouseType)
    {
        this.warehouseType = warehouseType;
    }

    public Long getManagerId()
    {
        return managerId;
    }

    public void setManagerId(Long managerId)
    {
        this.managerId = managerId;
    }

    @Xss(message = "负责人不能包含脚本字符")
    @Size(max = 64, message = "负责人不能超过64个字符")
    public String getManagerName()
    {
        return managerName;
    }

    public void setManagerName(String managerName)
    {
        this.managerName = managerName;
    }

    @Size(max = 32, message = "联系电话不能超过32个字符")
    @Pattern(regexp = "^\\d*$", message = "\u8054\u7cfb\u7535\u8bdd\u53ea\u80fd\u4e3a\u6570\u5b57")
    public String getPhone()
    {
        return phone;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    @Xss(message = "仓库地址不能包含脚本字符")
    @Size(max = 255, message = "仓库地址不能超过255个字符")
    public String getAddress()
    {
        return address;
    }

    public void setAddress(String address)
    {
        this.address = address;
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
            .append("warehouseId", getWarehouseId())
            .append("warehouseCode", getWarehouseCode())
            .append("warehouseName", getWarehouseName())
            .append("warehouseType", getWarehouseType())
            .append("managerId", getManagerId())
            .append("managerName", getManagerName())
            .append("phone", getPhone())
            .append("address", getAddress())
            .append("status", getStatus())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
