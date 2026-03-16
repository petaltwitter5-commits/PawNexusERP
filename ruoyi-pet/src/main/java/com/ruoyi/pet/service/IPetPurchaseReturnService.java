package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetPurchaseReturn;

public interface IPetPurchaseReturnService
{
    PetPurchaseReturn selectPetPurchaseReturnById(Long returnId);

    List<PetPurchaseReturn> selectPetPurchaseReturnList(PetPurchaseReturn purchaseReturn);

    boolean checkReturnNoUnique(PetPurchaseReturn purchaseReturn);

    int insertPetPurchaseReturn(PetPurchaseReturn purchaseReturn);

    int updatePetPurchaseReturn(PetPurchaseReturn purchaseReturn);

    int deletePetPurchaseReturnByIds(Long[] returnIds, String updateBy);

    int approvePetPurchaseReturn(Long returnId, String updateBy);

    int outboundPetPurchaseReturn(Long returnId, String updateBy);
}
