package com.ruoyi.pet.domain;

import java.util.Date;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.xss.Xss;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class PetCustomerFollow extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long followId;

    @NotNull(message = "客户ID不能为空")
    @Positive(message = "客户ID必须为正整数")
    private Long customerId;

    @Excel(name = "客户名称")
    private String customerName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    @Excel(name = "跟进时间", width = 20, dateFormat = "yyyy-MM-dd HH:mm")
    @NotNull(message = "跟进时间不能为空")
    private Date followDate;

    @Excel(name = "跟进方式")
    private String followType;

    @Excel(name = "跟进内容")
    private String content;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    @Excel(name = "下次跟进时间", width = 20, dateFormat = "yyyy-MM-dd HH:mm")
    private Date nextFollowTime;

    private Long ownerId;

    @Excel(name = "跟进人")
    private String ownerName;

    public Long getFollowId()
    {
        return followId;
    }

    public void setFollowId(Long followId)
    {
        this.followId = followId;
    }

    public Long getCustomerId()
    {
        return customerId;
    }

    public void setCustomerId(Long customerId)
    {
        this.customerId = customerId;
    }

    @Xss(message = "客户名称不能包含脚本字符")
    @Size(max = 128, message = "客户名称不能超过128个字符")
    public String getCustomerName()
    {
        return customerName;
    }

    public void setCustomerName(String customerName)
    {
        this.customerName = customerName;
    }

    public Date getFollowDate()
    {
        return followDate;
    }

    public void setFollowDate(Date followDate)
    {
        this.followDate = followDate;
    }

    @Size(max = 30, message = "跟进方式不能超过30个字符")
    public String getFollowType()
    {
        return followType;
    }

    public void setFollowType(String followType)
    {
        this.followType = followType;
    }

    @Xss(message = "跟进内容不能包含脚本字符")
    @NotBlank(message = "跟进内容不能为空")
    @Size(max = 1000, message = "跟进内容不能超过1000个字符")
    public String getContent()
    {
        return content;
    }

    public void setContent(String content)
    {
        this.content = content;
    }

    public Date getNextFollowTime()
    {
        return nextFollowTime;
    }

    public void setNextFollowTime(Date nextFollowTime)
    {
        this.nextFollowTime = nextFollowTime;
    }

    public Long getOwnerId()
    {
        return ownerId;
    }

    public void setOwnerId(Long ownerId)
    {
        this.ownerId = ownerId;
    }

    @Xss(message = "跟进人不能包含脚本字符")
    @Size(max = 64, message = "跟进人不能超过64个字符")
    public String getOwnerName()
    {
        return ownerName;
    }

    public void setOwnerName(String ownerName)
    {
        this.ownerName = ownerName;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("followId", getFollowId())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("followDate", getFollowDate())
            .append("followType", getFollowType())
            .append("content", getContent())
            .append("nextFollowTime", getNextFollowTime())
            .append("ownerId", getOwnerId())
            .append("ownerName", getOwnerName())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
