package com.ruoyi.pet.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pet.domain.PetProduct;
import com.ruoyi.pet.domain.PetProductCategory;
import com.ruoyi.pet.mapper.PetProductCategoryMapper;
import com.ruoyi.pet.mapper.PetProductMapper;
import com.ruoyi.pet.service.IPetProductService;

@Service
public class PetProductServiceImpl implements IPetProductService
{
    @Autowired
    private PetProductMapper productMapper;

    @Autowired
    private PetProductCategoryMapper productCategoryMapper;

    @Override
    public PetProduct selectPetProductById(Long productId)
    {
        return productMapper.selectPetProductById(productId);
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
    public int insertPetProduct(PetProduct product)
    {
        validateNumericFields(product);
        fillDefaults(product);
        fillCategory(product);
        return productMapper.insertPetProduct(product);
    }

    @Override
    public int updatePetProduct(PetProduct product)
    {
        validateNumericFields(product);
        fillDefaults(product);
        fillCategory(product);
        return productMapper.updatePetProduct(product);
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
            throw new ServiceException("\u6761\u7801\u53ea\u80fd\u4e3a\u6570\u5b57");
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
}
