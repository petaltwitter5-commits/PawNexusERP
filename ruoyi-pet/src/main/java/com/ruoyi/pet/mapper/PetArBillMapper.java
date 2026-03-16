package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetArBill;

public interface PetArBillMapper
{
    PetArBill selectPetArBillById(Long billId);

    List<PetArBill> selectPetArBillList(PetArBill arBill);

    PetArBill selectPetArBillBySource(@Param("sourceType") String sourceType, @Param("sourceId") Long sourceId);

    int insertPetArBill(PetArBill arBill);

    int updatePetArBill(PetArBill arBill);

    int deletePetArBillBySource(@Param("sourceType") String sourceType, @Param("sourceId") Long sourceId);
}
