package com.ruoyi.pet.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pet.domain.PetWarehouse;
import com.ruoyi.pet.mapper.PetStockMapper;
import com.ruoyi.pet.mapper.PetWarehouseMapper;
import com.ruoyi.pet.service.IPetWarehouseService;

@Service
public class PetWarehouseServiceImpl implements IPetWarehouseService
{
    @Autowired
    private PetWarehouseMapper warehouseMapper;

    @Autowired
    private PetStockMapper stockMapper;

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
        validateNumericFields(warehouse);
        fillDefaults(warehouse);
        return warehouseMapper.insertPetWarehouse(warehouse);
    }

    @Override
    public int updatePetWarehouse(PetWarehouse warehouse)
    {
        validateNumericFields(warehouse);
        fillDefaults(warehouse);
        return warehouseMapper.updatePetWarehouse(warehouse);
    }

    @Override
    @Transactional
    public int deletePetWarehouseByIds(Long[] warehouseIds, String updateBy)
    {
        for (Long warehouseId : warehouseIds)
        {
            validateWarehouseBeforeDelete(warehouseId);
        }
        int rows = warehouseMapper.deletePetWarehouseByIds(warehouseIds, updateBy);
        stockMapper.deletePetStockByWarehouseIds(warehouseIds);
        return rows;
    }

    private void validateWarehouseBeforeDelete(Long warehouseId)
    {
        PetWarehouse warehouse = warehouseMapper.selectPetWarehouseById(warehouseId);
        if (StringUtils.isNull(warehouse))
        {
            throw new ServiceException("\u4ed3\u5e93\u4e0d\u5b58\u5728\u6216\u5df2\u5220\u9664");
        }

        String warehouseLabel = buildWarehouseLabel(warehouse);
        if (warehouseMapper.countNonZeroStockByWarehouseId(warehouseId) > 0)
        {
            throw new ServiceException("\u4ed3\u5e93" + warehouseLabel
                + "\u4ecd\u6709\u5e93\u5b58\uff0c\u4e0d\u5141\u8bb8\u5220\u9664");
        }
        if (warehouseMapper.countPendingTransferOrderByWarehouseId(warehouseId) > 0)
        {
            throw new ServiceException("\u4ed3\u5e93" + warehouseLabel
                + "\u5df2\u88ab\u672a\u5b8c\u6210\u7684\u8c03\u62e8\u5355\u4f7f\u7528\uff0c\u4e0d\u5141\u8bb8\u5220\u9664");
        }
        if (warehouseMapper.countPendingPurchaseOrderByWarehouseId(warehouseId) > 0)
        {
            throw new ServiceException("\u4ed3\u5e93" + warehouseLabel
                + "\u5df2\u88ab\u672a\u5b8c\u6210\u7684\u91c7\u8d2d\u5355\u4f7f\u7528\uff0c\u4e0d\u5141\u8bb8\u5220\u9664");
        }
        if (warehouseMapper.countPendingPurchaseReceiptByWarehouseId(warehouseId) > 0)
        {
            throw new ServiceException("\u4ed3\u5e93" + warehouseLabel
                + "\u5df2\u88ab\u672a\u5b8c\u6210\u7684\u91c7\u8d2d\u5165\u5e93\u5355\u4f7f\u7528\uff0c\u4e0d\u5141\u8bb8\u5220\u9664");
        }
        if (warehouseMapper.countPendingPurchaseReturnByWarehouseId(warehouseId) > 0)
        {
            throw new ServiceException("\u4ed3\u5e93" + warehouseLabel
                + "\u5df2\u88ab\u672a\u5b8c\u6210\u7684\u91c7\u8d2d\u9000\u8d27\u5355\u4f7f\u7528\uff0c\u4e0d\u5141\u8bb8\u5220\u9664");
        }
        if (warehouseMapper.countPendingSaleOrderByWarehouseId(warehouseId) > 0)
        {
            throw new ServiceException("\u4ed3\u5e93" + warehouseLabel
                + "\u5df2\u88ab\u672a\u5b8c\u6210\u7684\u9500\u552e\u5355\u4f7f\u7528\uff0c\u4e0d\u5141\u8bb8\u5220\u9664");
        }
        if (warehouseMapper.countPendingSaleOutboundByWarehouseId(warehouseId) > 0)
        {
            throw new ServiceException("\u4ed3\u5e93" + warehouseLabel
                + "\u5df2\u88ab\u672a\u5b8c\u6210\u7684\u9500\u552e\u51fa\u5e93\u5355\u4f7f\u7528\uff0c\u4e0d\u5141\u8bb8\u5220\u9664");
        }
        if (warehouseMapper.countPendingSaleReturnByWarehouseId(warehouseId) > 0)
        {
            throw new ServiceException("\u4ed3\u5e93" + warehouseLabel
                + "\u5df2\u88ab\u672a\u5b8c\u6210\u7684\u9500\u552e\u9000\u8d27\u5355\u4f7f\u7528\uff0c\u4e0d\u5141\u8bb8\u5220\u9664");
        }
        if (warehouseMapper.countDraftSaleExchangeByWarehouseId(warehouseId) > 0)
        {
            throw new ServiceException("\u4ed3\u5e93" + warehouseLabel
                + "\u5df2\u88ab\u8349\u7a3f\u6362\u8d27\u5355\u4f7f\u7528\uff0c\u4e0d\u5141\u8bb8\u5220\u9664");
        }
    }

    private void validateNumericFields(PetWarehouse warehouse)
    {
        if (StringUtils.isNotEmpty(warehouse.getPhone()) && !StringUtils.isNumeric(warehouse.getPhone()))
        {
            throw new ServiceException("联系电话只能为数字");
        }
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

    private String buildWarehouseLabel(PetWarehouse warehouse)
    {
        String warehouseName = warehouse.getWarehouseName();
        String warehouseCode = warehouse.getWarehouseCode();
        if (StringUtils.isNotEmpty(warehouseName) && StringUtils.isNotEmpty(warehouseCode))
        {
            return "[" + warehouseName + " / " + warehouseCode + "]";
        }
        if (StringUtils.isNotEmpty(warehouseName))
        {
            return "[" + warehouseName + "]";
        }
        if (StringUtils.isNotEmpty(warehouseCode))
        {
            return "[" + warehouseCode + "]";
        }
        return "[ID=" + warehouse.getWarehouseId() + "]";
    }
}
