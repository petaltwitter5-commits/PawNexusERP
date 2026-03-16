package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetSaleOrder;
import com.ruoyi.pet.domain.PetSaleOrderItem;

public interface PetSaleOrderMapper
{
    PetSaleOrder selectPetSaleOrderById(Long orderId);

    List<PetSaleOrder> selectPetSaleOrderList(PetSaleOrder saleOrder);

    PetSaleOrder checkOrderNoUnique(String orderNo);

    int insertPetSaleOrder(PetSaleOrder saleOrder);

    int updatePetSaleOrder(PetSaleOrder saleOrder);

    int updatePetSaleOrderStatus(PetSaleOrder saleOrder);

    int deletePetSaleOrderByIds(@Param("orderIds") Long[] orderIds, @Param("updateBy") String updateBy);

    List<PetSaleOrderItem> selectPetSaleOrderItemList(Long orderId);

    int deletePetSaleOrderItemByOrderId(Long orderId);

    int deletePetSaleOrderItemByOrderIds(Long[] orderIds);

    int batchPetSaleOrderItem(List<PetSaleOrderItem> itemList);

    int updatePetSaleOrderOutboundStatus(@Param("orderId") Long orderId, @Param("outboundStatus") String outboundStatus, @Param("updateBy") String updateBy);

    int updatePetSaleOrderItemShippedQty(@Param("itemId") Long itemId, @Param("shippedQty") java.math.BigDecimal shippedQty);

    int updatePetSaleOrderItemReturnedQty(@Param("itemId") Long itemId, @Param("returnedQty") java.math.BigDecimal returnedQty);
}
