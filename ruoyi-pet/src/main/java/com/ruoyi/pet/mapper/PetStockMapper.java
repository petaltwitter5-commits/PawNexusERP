package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetStock;
import com.ruoyi.pet.domain.PetStockSummary;
import com.ruoyi.pet.domain.PetStockTxn;

public interface PetStockMapper
{
    PetStock selectPetStock(@Param("warehouseId") Long warehouseId, @Param("productId") Long productId);

    List<PetStock> selectActiveStockConfigsByProductId(@Param("productId") Long productId);

    List<PetStock> selectPetStockList(PetStock stock);

    PetStockSummary selectPetStockSummary(PetStock stock);

    List<PetStockTxn> selectPetStockTxnList(PetStockTxn stockTxn);

    int insertPetStock(PetStock stock);

    int updatePetStock(PetStock stock);

    int deletePetStockByWarehouseIds(@Param("warehouseIds") Long[] warehouseIds);

    int deleteInvalidStockConfigsByProductId(@Param("productId") Long productId);

    int insertPetStockTxn(PetStockTxn stockTxn);
}
