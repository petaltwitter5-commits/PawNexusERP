package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetOtherIncome;

public interface IPetOtherIncomeService
{
    PetOtherIncome selectPetOtherIncomeById(Long incomeId);

    List<PetOtherIncome> selectPetOtherIncomeList(PetOtherIncome otherIncome);

    boolean checkIncomeNoUnique(PetOtherIncome otherIncome);

    int insertPetOtherIncome(PetOtherIncome otherIncome);

    int updatePetOtherIncome(PetOtherIncome otherIncome);

    int deletePetOtherIncomeByIds(Long[] incomeIds);
}
