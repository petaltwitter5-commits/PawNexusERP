package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetSaleOrder;

public interface IPetSaleOrderService
{
    PetSaleOrder selectPetSaleOrderById(Long orderId);

    List<PetSaleOrder> selectPetSaleOrderList(PetSaleOrder saleOrder);

    boolean checkOrderNoUnique(PetSaleOrder saleOrder);

    int insertPetSaleOrder(PetSaleOrder saleOrder);

    int updatePetSaleOrder(PetSaleOrder saleOrder);

    int deletePetSaleOrderByIds(Long[] orderIds, String updateBy);

    int submitPetSaleOrder(Long orderId, String updateBy);

    int approvePetSaleOrder(Long orderId, String updateBy, String opinion);

    int rejectPetSaleOrder(Long orderId, String updateBy, String opinion);
}
