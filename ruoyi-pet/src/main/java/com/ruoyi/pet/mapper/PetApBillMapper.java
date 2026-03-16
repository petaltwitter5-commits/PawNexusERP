package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetApBill;

public interface PetApBillMapper
{
    PetApBill selectPetApBillById(Long billId);

    List<PetApBill> selectPetApBillList(PetApBill apBill);

    PetApBill selectPetApBillBySource(@Param("sourceType") String sourceType, @Param("sourceId") Long sourceId);

    int insertPetApBill(PetApBill apBill);

    int updatePetApBill(PetApBill apBill);

    int deletePetApBillBySource(@Param("sourceType") String sourceType, @Param("sourceId") Long sourceId);
}
