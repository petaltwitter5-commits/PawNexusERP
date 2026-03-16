package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetReceiptOrder;

public interface PetReceiptOrderMapper
{
    PetReceiptOrder selectPetReceiptOrderById(Long receiptId);

    List<PetReceiptOrder> selectPetReceiptOrderList(PetReceiptOrder receiptOrder);

    PetReceiptOrder checkReceiptNoUnique(String receiptNo);

    int insertPetReceiptOrder(PetReceiptOrder receiptOrder);

    int updatePetReceiptOrder(PetReceiptOrder receiptOrder);

    int updatePetReceiptOrderStatus(PetReceiptOrder receiptOrder);

    int deletePetReceiptOrderByIds(@Param("receiptIds") Long[] receiptIds);
}
