package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetApprovalLog;

public interface PetApprovalLogMapper
{
    List<PetApprovalLog> selectPetApprovalLogList(@Param("bizType") String bizType, @Param("bizId") Long bizId);

    Integer selectMaxStepNo(@Param("bizType") String bizType, @Param("bizId") Long bizId);

    int insertPetApprovalLog(PetApprovalLog approvalLog);
}
