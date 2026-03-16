package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetTransferItem;
import com.ruoyi.pet.domain.PetTransferOrder;

public interface PetTransferOrderMapper
{
    PetTransferOrder selectPetTransferOrderById(Long transferId);

    List<PetTransferOrder> selectPetTransferOrderList(PetTransferOrder transferOrder);

    PetTransferOrder checkTransferNoUnique(String transferNo);

    int insertPetTransferOrder(PetTransferOrder transferOrder);

    int updatePetTransferOrder(PetTransferOrder transferOrder);

    int updatePetTransferOrderStatus(PetTransferOrder transferOrder);

    int deletePetTransferOrderByIds(@Param("transferIds") Long[] transferIds, @Param("updateBy") String updateBy);

    List<PetTransferItem> selectPetTransferItemList(Long transferId);

    int deletePetTransferItemByTransferId(Long transferId);

    int deletePetTransferItemByTransferIds(Long[] transferIds);

    int batchPetTransferItem(List<PetTransferItem> itemList);
}
