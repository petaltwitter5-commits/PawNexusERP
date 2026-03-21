package com.ruoyi.pet.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pet.domain.PetApprovalLog;
import com.ruoyi.pet.mapper.PetApprovalLogMapper;
import com.ruoyi.pet.service.IPetApprovalLogService;

@Service
public class PetApprovalLogServiceImpl implements IPetApprovalLogService
{
    @Autowired
    private PetApprovalLogMapper approvalLogMapper;

    @Override
    public List<PetApprovalLog> selectPetApprovalLogList(String bizType, Long bizId)
    {
        return approvalLogMapper.selectPetApprovalLogList(bizType, bizId);
    }

    @Override
    public int insertPetApprovalLog(PetApprovalLog approvalLog)
    {
        Integer maxStepNo = approvalLogMapper.selectMaxStepNo(approvalLog.getBizType(), approvalLog.getBizId());
        approvalLog.setStepNo((maxStepNo == null ? 0 : maxStepNo) + 1);
        if (approvalLog.getApproverId() == null)
        {
            approvalLog.setApproverId(SecurityUtils.getUserId());
        }
        if (StringUtils.isEmpty(approvalLog.getApproverName()))
        {
            String nickName = SecurityUtils.getLoginUser().getUser().getNickName();
            approvalLog.setApproverName(StringUtils.isNotEmpty(nickName) ? nickName : SecurityUtils.getUsername());
        }
        if (approvalLog.getActionTime() == null)
        {
            approvalLog.setActionTime(new Date());
        }
        if (StringUtils.isEmpty(approvalLog.getCreateBy()))
        {
            approvalLog.setCreateBy(SecurityUtils.getUsername());
        }
        return approvalLogMapper.insertPetApprovalLog(approvalLog);
    }
}
