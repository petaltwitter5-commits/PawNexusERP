package com.ruoyi.pet.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pet.domain.PetProduct;
import com.ruoyi.pet.domain.PetProductCategory;
import com.ruoyi.pet.domain.PetStock;
import com.ruoyi.pet.domain.PetWarehouse;
import com.ruoyi.pet.mapper.PetProductCategoryMapper;
import com.ruoyi.pet.mapper.PetProductMapper;
import com.ruoyi.pet.mapper.PetStockMapper;
import com.ruoyi.pet.mapper.PetWarehouseMapper;
import com.ruoyi.pet.service.IPetProductService;

@Service
public class PetProductServiceImpl implements IPetProductService
{
    @Autowired
    private PetProductMapper productMapper;

    @Autowired
    private PetProductCategoryMapper productCategoryMapper;

    @Autowired
    private PetStockMapper stockMapper;

    @Autowired
    private PetWarehouseMapper warehouseMapper;

    @Override
    public PetProduct selectPetProductById(Long productId)
    {
        PetProduct product = productMapper.selectPetProductById(productId);
        if (StringUtils.isNull(product))
        {
            return null;
        }
        product.setStockConfigs(loadStockConfigs(productId));
        return product;
    }

    @Override
    public List<PetProduct> selectPetProductList(PetProduct product)
    {
        return productMapper.selectPetProductList(product);
    }

    @Override
    public boolean checkProductCodeUnique(PetProduct product)
    {
        Long productId = StringUtils.isNull(product.getProductId()) ? -1L : product.getProductId();
        PetProduct info = productMapper.checkProductCodeUnique(product.getProductCode());
        return StringUtils.isNull(info) || info.getProductId().longValue() == productId.longValue();
    }

    @Override
    @Transactional
    public int insertPetProduct(PetProduct product)
    {
        validateNumericFields(product);
        fillDefaults(product);
        fillCategory(product);
        int rows = productMapper.insertPetProduct(product);
        saveStockConfigs(product, product.getCreateBy());
        return rows;
    }

    @Override
    @Transactional
    public int updatePetProduct(PetProduct product)
    {
        validateNumericFields(product);
        fillDefaults(product);
        fillCategory(product);
        int rows = productMapper.updatePetProduct(product);
        saveStockConfigs(product, product.getUpdateBy());
        return rows;
    }

    @Override
    public int deletePetProductByIds(Long[] productIds, String updateBy)
    {
        return productMapper.deletePetProductByIds(productIds, updateBy);
    }

    private void validateNumericFields(PetProduct product)
    {
        if (StringUtils.isNotEmpty(product.getBarcode()) && !StringUtils.isNumeric(product.getBarcode()))
        {
            throw new ServiceException("条码只能为数字");
        }
    }

    private void fillDefaults(PetProduct product)
    {
        if (StringUtils.isEmpty(product.getStatus()))
        {
            product.setStatus("0");
        }
        if (product.getCostPrice() == null)
        {
            product.setCostPrice(BigDecimal.ZERO);
        }
        if (product.getWholesalePrice() == null)
        {
            product.setWholesalePrice(BigDecimal.ZERO);
        }
        if (product.getRetailPrice() == null)
        {
            product.setRetailPrice(BigDecimal.ZERO);
        }
    }

    private void fillCategory(PetProduct product)
    {
        if (product.getCategoryId() == null)
        {
            product.setCategoryName(null);
            return;
        }
        PetProductCategory category = productCategoryMapper.selectPetProductCategoryById(product.getCategoryId());
        if (StringUtils.isNull(category))
        {
            throw new ServiceException("商品分类不存在");
        }
        product.setCategoryName(category.getCategoryName());
    }

    private List<PetStock> loadStockConfigs(Long productId)
    {
        return stockMapper.selectActiveStockConfigsByProductId(productId);
    }

    private void saveStockConfigs(PetProduct product, String operator)
    {
        if (StringUtils.isNull(product.getProductId()))
        {
            return;
        }
        if (product.getStockConfigs() == null)
        {
            stockMapper.deleteInvalidStockConfigsByProductId(product.getProductId());
            return;
        }
        Set<Long> warehouseIds = new HashSet<>();
        for (PetStock stockConfig : product.getStockConfigs())
        {
            if (StringUtils.isNull(stockConfig) || stockConfig.getWarehouseId() == null)
            {
                continue;
            }
            Long warehouseId = stockConfig.getWarehouseId();
            if (!warehouseIds.add(warehouseId))
            {
                throw new ServiceException("安全库存配置中存在重复仓库，请检查后重试");
            }
            PetWarehouse warehouse = warehouseMapper.selectPetWarehouseById(warehouseId);
            if (StringUtils.isNull(warehouse))
            {
                throw new ServiceException("安全库存配置中的仓库不存在或已删除");
            }
            BigDecimal safeQtyMin = normalizeQty(stockConfig.getSafeQtyMin());
            BigDecimal safeQtyMax = normalizeQty(stockConfig.getSafeQtyMax());
            validateSafeQtyRange(warehouse.getWarehouseName(), safeQtyMin, safeQtyMax);

            PetStock stock = stockMapper.selectPetStock(warehouseId, product.getProductId());
            if (StringUtils.isNull(stock))
            {
                if (isZeroConfig(safeQtyMin, safeQtyMax))
                {
                    continue;
                }
                stock = new PetStock();
                stock.setWarehouseId(warehouseId);
                stock.setProductId(product.getProductId());
                stock.setCurrentQty(zeroQty());
                stock.setLockedQty(zeroQty());
                stock.setAvailableQty(zeroQty());
                stock.setSafeQtyMin(safeQtyMin);
                stock.setSafeQtyMax(safeQtyMax);
                stock.setAvgCost(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP));
                stock.setCreateBy(operator);
                stock.setUpdateBy(operator);
                stockMapper.insertPetStock(stock);
                continue;
            }
            stock.setSafeQtyMin(safeQtyMin);
            stock.setSafeQtyMax(safeQtyMax);
            stock.setUpdateBy(operator);
            stockMapper.updatePetStock(stock);
        }
        stockMapper.deleteInvalidStockConfigsByProductId(product.getProductId());
    }

    private void validateSafeQtyRange(String warehouseName, BigDecimal safeQtyMin, BigDecimal safeQtyMax)
    {
        if (safeQtyMin.compareTo(BigDecimal.ZERO) < 0)
        {
            throw new ServiceException(String.format("仓库[%s]的安全下限不能小于0", warehouseName));
        }
        if (safeQtyMax.compareTo(BigDecimal.ZERO) < 0)
        {
            throw new ServiceException(String.format("仓库[%s]的安全上限不能小于0", warehouseName));
        }
        if (safeQtyMax.compareTo(BigDecimal.ZERO) > 0 && safeQtyMax.compareTo(safeQtyMin) < 0)
        {
            throw new ServiceException(String.format("仓库[%s]的安全上限不能小于安全下限", warehouseName));
        }
    }

    private BigDecimal normalizeQty(BigDecimal value)
    {
        return value == null ? zeroQty() : value.setScale(3, RoundingMode.HALF_UP);
    }

    private BigDecimal zeroQty()
    {
        return BigDecimal.ZERO.setScale(3, RoundingMode.HALF_UP);
    }

    private boolean isZeroConfig(BigDecimal safeQtyMin, BigDecimal safeQtyMax)
    {
        return safeQtyMin.compareTo(BigDecimal.ZERO) == 0 && safeQtyMax.compareTo(BigDecimal.ZERO) == 0;
    }
}
