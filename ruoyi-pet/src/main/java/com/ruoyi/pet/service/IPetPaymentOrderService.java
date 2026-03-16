package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetPaymentOrder;

public interface IPetPaymentOrderService
{
    PetPaymentOrder selectPetPaymentOrderById(Long paymentId);

    List<PetPaymentOrder> selectPetPaymentOrderList(PetPaymentOrder paymentOrder);

    boolean checkPaymentNoUnique(PetPaymentOrder paymentOrder);

    int insertPetPaymentOrder(PetPaymentOrder paymentOrder);

    int updatePetPaymentOrder(PetPaymentOrder paymentOrder);

    int deletePetPaymentOrderByIds(Long[] paymentIds);

    int settlePetPaymentOrder(Long paymentId, String updateBy);
}
