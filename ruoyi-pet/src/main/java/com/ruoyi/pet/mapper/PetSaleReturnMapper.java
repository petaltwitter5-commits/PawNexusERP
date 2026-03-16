package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetSaleReturn;
import com.ruoyi.pet.domain.PetSaleReturnItem;

public interface PetSaleReturnMapper
{
    PetSaleReturn selectPetSaleReturnById(Long returnId);

    List<PetSaleReturn> selectPetSaleReturnList(PetSaleReturn saleReturn);

    PetSaleReturn checkReturnNoUnique(String returnNo);

    int insertPetSaleReturn(PetSaleReturn saleReturn);

    int updatePetSaleReturn(PetSaleReturn saleReturn);

    int updatePetSaleReturnStatus(PetSaleReturn saleReturn);

    int deletePetSaleReturnByIds(@Param("returnIds") Long[] returnIds, @Param("updateBy") String updateBy);

    List<PetSaleReturnItem> selectPetSaleReturnItemList(Long returnId);

    int deletePetSaleReturnItemByReturnId(Long returnId);

    int deletePetSaleReturnItemByReturnIds(Long[] returnIds);

    int batchPetSaleReturnItem(List<PetSaleReturnItem> itemList);
}
