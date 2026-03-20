package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetWarehouse;

public interface PetWarehouseMapper
{
    PetWarehouse selectPetWarehouseById(Long warehouseId);

    List<PetWarehouse> selectPetWarehouseList(PetWarehouse warehouse);

    PetWarehouse checkWarehouseCodeUnique(@Param("warehouseCode") String warehouseCode);

    int insertPetWarehouse(PetWarehouse warehouse);

    int updatePetWarehouse(PetWarehouse warehouse);

    int countNonZeroStockByWarehouseId(@Param("warehouseId") Long warehouseId);

    int countPendingPurchaseOrderByWarehouseId(@Param("warehouseId") Long warehouseId);

    int countPendingPurchaseReceiptByWarehouseId(@Param("warehouseId") Long warehouseId);

    int countPendingPurchaseReturnByWarehouseId(@Param("warehouseId") Long warehouseId);

    int countPendingSaleOrderByWarehouseId(@Param("warehouseId") Long warehouseId);

    int countPendingSaleOutboundByWarehouseId(@Param("warehouseId") Long warehouseId);

    int countPendingSaleReturnByWarehouseId(@Param("warehouseId") Long warehouseId);

    int countPendingTransferOrderByWarehouseId(@Param("warehouseId") Long warehouseId);

    int countDraftSaleExchangeByWarehouseId(@Param("warehouseId") Long warehouseId);

    int deletePetWarehouseByIds(@Param("warehouseIds") Long[] warehouseIds, @Param("updateBy") String updateBy);
}
