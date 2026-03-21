package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetApprovalLog;

public interface IPetApprovalLogService
{
    List<PetApprovalLog> selectPetApprovalLogList(String bizType, Long bizId);

    int insertPetApprovalLog(PetApprovalLog approvalLog);
}
