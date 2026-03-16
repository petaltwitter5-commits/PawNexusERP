package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetPurchaseReceipt;

public interface IPetPurchaseReceiptService
{
    PetPurchaseReceipt selectPetPurchaseReceiptById(Long receiptId);

    List<PetPurchaseReceipt> selectPetPurchaseReceiptList(PetPurchaseReceipt purchaseReceipt);

    boolean checkReceiptNoUnique(PetPurchaseReceipt purchaseReceipt);

    int insertPetPurchaseReceipt(PetPurchaseReceipt purchaseReceipt);

    int updatePetPurchaseReceipt(PetPurchaseReceipt purchaseReceipt);

    int deletePetPurchaseReceiptByIds(Long[] receiptIds, String updateBy);

    int inboundPetPurchaseReceipt(Long receiptId, String updateBy);
}
