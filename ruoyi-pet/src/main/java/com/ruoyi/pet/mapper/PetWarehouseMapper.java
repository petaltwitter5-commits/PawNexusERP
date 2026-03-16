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

    int deletePetWarehouseByIds(@Param("warehouseIds") Long[] warehouseIds, @Param("updateBy") String updateBy);
}
