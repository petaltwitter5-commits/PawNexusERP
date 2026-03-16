package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetReceiptOrder;

public interface IPetReceiptOrderService
{
    PetReceiptOrder selectPetReceiptOrderById(Long receiptId);

    List<PetReceiptOrder> selectPetReceiptOrderList(PetReceiptOrder receiptOrder);

    boolean checkReceiptNoUnique(PetReceiptOrder receiptOrder);

    int insertPetReceiptOrder(PetReceiptOrder receiptOrder);

    int updatePetReceiptOrder(PetReceiptOrder receiptOrder);

    int deletePetReceiptOrderByIds(Long[] receiptIds);

    int settlePetReceiptOrder(Long receiptId, String updateBy);
}
