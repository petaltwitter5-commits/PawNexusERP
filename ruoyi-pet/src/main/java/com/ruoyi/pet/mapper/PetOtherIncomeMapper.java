package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetOtherIncome;

public interface PetOtherIncomeMapper
{
    PetOtherIncome selectPetOtherIncomeById(Long incomeId);

    List<PetOtherIncome> selectPetOtherIncomeList(PetOtherIncome otherIncome);

    PetOtherIncome checkIncomeNoUnique(String incomeNo);

    int insertPetOtherIncome(PetOtherIncome otherIncome);

    int updatePetOtherIncome(PetOtherIncome otherIncome);

    int deletePetOtherIncomeByIds(@Param("incomeIds") Long[] incomeIds);
}
