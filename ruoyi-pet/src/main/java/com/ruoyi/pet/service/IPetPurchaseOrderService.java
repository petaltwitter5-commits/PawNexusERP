package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetPurchaseOrder;

public interface IPetPurchaseOrderService
{
    PetPurchaseOrder selectPetPurchaseOrderById(Long orderId);

    List<PetPurchaseOrder> selectPetPurchaseOrderList(PetPurchaseOrder purchaseOrder);

    boolean checkOrderNoUnique(PetPurchaseOrder purchaseOrder);

    int insertPetPurchaseOrder(PetPurchaseOrder purchaseOrder);

    int updatePetPurchaseOrder(PetPurchaseOrder purchaseOrder);

    int deletePetPurchaseOrderByIds(Long[] orderIds, String updateBy);

    int submitPetPurchaseOrder(Long orderId, String updateBy);

    int approvePetPurchaseOrder(Long orderId, String updateBy, String opinion);

    int rejectPetPurchaseOrder(Long orderId, String updateBy, String opinion);
}
