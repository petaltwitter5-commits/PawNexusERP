package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetPurchaseReceipt;
import com.ruoyi.pet.domain.PetPurchaseReceiptItem;

public interface PetPurchaseReceiptMapper
{
    PetPurchaseReceipt selectPetPurchaseReceiptById(Long receiptId);

    List<PetPurchaseReceipt> selectPetPurchaseReceiptList(PetPurchaseReceipt purchaseReceipt);

    PetPurchaseReceipt checkReceiptNoUnique(String receiptNo);

    int insertPetPurchaseReceipt(PetPurchaseReceipt purchaseReceipt);

    int updatePetPurchaseReceipt(PetPurchaseReceipt purchaseReceipt);

    int updatePetPurchaseReceiptStatus(PetPurchaseReceipt purchaseReceipt);

    int deletePetPurchaseReceiptByIds(@Param("receiptIds") Long[] receiptIds, @Param("updateBy") String updateBy);

    List<PetPurchaseReceiptItem> selectPetPurchaseReceiptItemList(Long receiptId);

    int deletePetPurchaseReceiptItemByReceiptId(Long receiptId);

    int deletePetPurchaseReceiptItemByReceiptIds(Long[] receiptIds);

    int batchPetPurchaseReceiptItem(List<PetPurchaseReceiptItem> itemList);
}
