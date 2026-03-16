package com.ruoyi.pet.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pet.domain.PetWarehouse;
import com.ruoyi.pet.mapper.PetWarehouseMapper;
import com.ruoyi.pet.service.IPetWarehouseService;

@Service
public class PetWarehouseServiceImpl implements IPetWarehouseService
{
    @Autowired
    private PetWarehouseMapper warehouseMapper;

    @Override
    public PetWarehouse selectPetWarehouseById(Long warehouseId)
    {
        return warehouseMapper.selectPetWarehouseById(warehouseId);
    }

    @Override
    public List<PetWarehouse> selectPetWarehouseList(PetWarehouse warehouse)
    {
        return warehouseMapper.selectPetWarehouseList(warehouse);
    }

    @Override
    public boolean checkWarehouseCodeUnique(PetWarehouse warehouse)
    {
        Long warehouseId = StringUtils.isNull(warehouse.getWarehouseId()) ? -1L : warehouse.getWarehouseId();
        PetWarehouse info = warehouseMapper.checkWarehouseCodeUnique(warehouse.getWarehouseCode());
        return StringUtils.isNull(info) || info.getWarehouseId().longValue() == warehouseId.longValue();
    }

    @Override
    public int insertPetWarehouse(PetWarehouse warehouse)
    {
        fillDefaults(warehouse);
        return warehouseMapper.insertPetWarehouse(warehouse);
    }

    @Override
    public int updatePetWarehouse(PetWarehouse warehouse)
    {
        fillDefaults(warehouse);
        return warehouseMapper.updatePetWarehouse(warehouse);
    }

    @Override
    public int deletePetWarehouseByIds(Long[] warehouseIds, String updateBy)
    {
        return warehouseMapper.deletePetWarehouseByIds(warehouseIds, updateBy);
    }

    private void fillDefaults(PetWarehouse warehouse)
    {
        if (StringUtils.isEmpty(warehouse.getWarehouseType()))
        {
            warehouse.setWarehouseType("NORMAL");
        }
        if (StringUtils.isEmpty(warehouse.getStatus()))
        {
            warehouse.setStatus("0");
        }
    }
}
