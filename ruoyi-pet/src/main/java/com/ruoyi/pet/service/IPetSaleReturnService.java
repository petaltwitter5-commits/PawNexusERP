package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetSaleReturn;

public interface IPetSaleReturnService
{
    PetSaleReturn selectPetSaleReturnById(Long returnId);

    List<PetSaleReturn> selectPetSaleReturnList(PetSaleReturn saleReturn);

    boolean checkReturnNoUnique(PetSaleReturn saleReturn);

    int insertPetSaleReturn(PetSaleReturn saleReturn);

    int updatePetSaleReturn(PetSaleReturn saleReturn);

    int deletePetSaleReturnByIds(Long[] returnIds, String updateBy);

    int approvePetSaleReturn(Long returnId, String updateBy);

    int inboundPetSaleReturn(Long returnId, String updateBy);
}
