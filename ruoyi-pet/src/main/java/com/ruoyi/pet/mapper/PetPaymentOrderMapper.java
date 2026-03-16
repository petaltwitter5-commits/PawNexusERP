package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetPaymentOrder;

public interface PetPaymentOrderMapper
{
    PetPaymentOrder selectPetPaymentOrderById(Long paymentId);

    List<PetPaymentOrder> selectPetPaymentOrderList(PetPaymentOrder paymentOrder);

    PetPaymentOrder checkPaymentNoUnique(String paymentNo);

    int insertPetPaymentOrder(PetPaymentOrder paymentOrder);

    int updatePetPaymentOrder(PetPaymentOrder paymentOrder);

    int updatePetPaymentOrderStatus(PetPaymentOrder paymentOrder);

    int deletePetPaymentOrderByIds(@Param("paymentIds") Long[] paymentIds);
}
