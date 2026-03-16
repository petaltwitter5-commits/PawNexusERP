package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetTransferOrder;

public interface IPetTransferOrderService
{
    PetTransferOrder selectPetTransferOrderById(Long transferId);

    List<PetTransferOrder> selectPetTransferOrderList(PetTransferOrder transferOrder);

    boolean checkTransferNoUnique(PetTransferOrder transferOrder);

    int insertPetTransferOrder(PetTransferOrder transferOrder);

    int updatePetTransferOrder(PetTransferOrder transferOrder);

    int deletePetTransferOrderByIds(Long[] transferIds, String updateBy);

    int approvePetTransferOrder(Long transferId, String updateBy);

    int outboundPetTransferOrder(Long transferId, String updateBy);

    int inboundPetTransferOrder(Long transferId, String updateBy);
}
