package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetPurchaseReturn;
import com.ruoyi.pet.domain.PetPurchaseReturnItem;

public interface PetPurchaseReturnMapper
{
    PetPurchaseReturn selectPetPurchaseReturnById(Long returnId);

    List<PetPurchaseReturn> selectPetPurchaseReturnList(PetPurchaseReturn purchaseReturn);

    PetPurchaseReturn checkReturnNoUnique(String returnNo);

    int insertPetPurchaseReturn(PetPurchaseReturn purchaseReturn);

    int updatePetPurchaseReturn(PetPurchaseReturn purchaseReturn);

    int updatePetPurchaseReturnStatus(PetPurchaseReturn purchaseReturn);

    int deletePetPurchaseReturnByIds(@Param("returnIds") Long[] returnIds, @Param("updateBy") String updateBy);

    List<PetPurchaseReturnItem> selectPetPurchaseReturnItemList(Long returnId);

    int deletePetPurchaseReturnItemByReturnId(Long returnId);

    int deletePetPurchaseReturnItemByReturnIds(Long[] returnIds);

    int batchPetPurchaseReturnItem(List<PetPurchaseReturnItem> itemList);
}
