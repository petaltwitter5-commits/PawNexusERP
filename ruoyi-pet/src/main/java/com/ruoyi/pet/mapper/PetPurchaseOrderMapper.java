package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetPurchaseOrder;
import com.ruoyi.pet.domain.PetPurchaseOrderItem;

public interface PetPurchaseOrderMapper
{
    PetPurchaseOrder selectPetPurchaseOrderById(Long orderId);

    List<PetPurchaseOrder> selectPetPurchaseOrderList(PetPurchaseOrder purchaseOrder);

    PetPurchaseOrder checkOrderNoUnique(String orderNo);

    int insertPetPurchaseOrder(PetPurchaseOrder purchaseOrder);

    int updatePetPurchaseOrder(PetPurchaseOrder purchaseOrder);

    int updatePetPurchaseOrderStatus(PetPurchaseOrder purchaseOrder);

    int deletePetPurchaseOrderByIds(@Param("orderIds") Long[] orderIds, @Param("updateBy") String updateBy);

    List<PetPurchaseOrderItem> selectPetPurchaseOrderItemList(Long orderId);

    int deletePetPurchaseOrderItemByOrderId(Long orderId);

    int deletePetPurchaseOrderItemByOrderIds(Long[] orderIds);

    int batchPetPurchaseOrderItem(List<PetPurchaseOrderItem> itemList);

    int updatePetPurchaseOrderReceiptStatus(@Param("orderId") Long orderId, @Param("receiptStatus") String receiptStatus, @Param("updateBy") String updateBy);

    int updatePetPurchaseOrderItemReceivedQty(@Param("itemId") Long itemId, @Param("receivedQty") java.math.BigDecimal receivedQty);

    int updatePetPurchaseOrderItemReturnedQty(@Param("itemId") Long itemId, @Param("returnedQty") java.math.BigDecimal returnedQty);
}
