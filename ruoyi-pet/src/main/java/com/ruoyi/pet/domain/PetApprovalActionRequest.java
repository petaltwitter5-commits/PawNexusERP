package com.ruoyi.pet.domain;

import com.ruoyi.common.xss.Xss;
import jakarta.validation.constraints.Size;

public class PetApprovalActionRequest
{
    private String opinion;

    @Xss(message = "审批意见不能包含脚本字符")
    @Size(max = 500, message = "审批意见不能超过500个字符")
    public String getOpinion()
    {
        return opinion;
    }

    public void setOpinion(String opinion)
    {
        this.opinion = opinion;
    }
}
