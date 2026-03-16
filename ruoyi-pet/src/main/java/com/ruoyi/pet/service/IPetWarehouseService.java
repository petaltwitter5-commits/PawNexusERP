package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetWarehouse;

public interface IPetWarehouseService
{
    PetWarehouse selectPetWarehouseById(Long warehouseId);

    List<PetWarehouse> selectPetWarehouseList(PetWarehouse warehouse);

    boolean checkWarehouseCodeUnique(PetWarehouse warehouse);

    int insertPetWarehouse(PetWarehouse warehouse);

    int updatePetWarehouse(PetWarehouse warehouse);

    int deletePetWarehouseByIds(Long[] warehouseIds, String updateBy);
}
