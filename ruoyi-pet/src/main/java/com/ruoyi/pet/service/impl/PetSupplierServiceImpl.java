package com.ruoyi.pet.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pet.domain.PetSupplier;
import com.ruoyi.pet.mapper.PetSupplierMapper;
import com.ruoyi.pet.service.IPetSupplierService;

@Service
public class PetSupplierServiceImpl implements IPetSupplierService
{
    @Autowired
    private PetSupplierMapper supplierMapper;

    @Override
    public PetSupplier selectPetSupplierById(Long supplierId)
    {
        return supplierMapper.selectPetSupplierById(supplierId);
    }

    @Override
    public List<PetSupplier> selectPetSupplierList(PetSupplier supplier)
    {
        return supplierMapper.selectPetSupplierList(supplier);
    }

    @Override
    public boolean checkSupplierCodeUnique(PetSupplier supplier)
    {
        Long supplierId = StringUtils.isNull(supplier.getSupplierId()) ? -1L : supplier.getSupplierId();
        PetSupplier info = supplierMapper.checkSupplierCodeUnique(supplier.getSupplierCode());
        return StringUtils.isNull(info) || info.getSupplierId().longValue() == supplierId.longValue();
    }

    @Override
    public int insertPetSupplier(PetSupplier supplier)
    {
        validateNumericFields(supplier);
        fillDefaults(supplier);
        return supplierMapper.insertPetSupplier(supplier);
    }

    @Override
    public int updatePetSupplier(PetSupplier supplier)
    {
        validateNumericFields(supplier);
        fillDefaults(supplier);
        return supplierMapper.updatePetSupplier(supplier);
    }

    @Override
    public int deletePetSupplierByIds(Long[] supplierIds, String updateBy)
    {
        return supplierMapper.deletePetSupplierByIds(supplierIds, updateBy);
    }

    private void validateNumericFields(PetSupplier supplier)
    {
        if (StringUtils.isNotEmpty(supplier.getContactPhone()) && !StringUtils.isNumeric(supplier.getContactPhone()))
        {
            throw new ServiceException("\u8054\u7cfb\u7535\u8bdd\u53ea\u80fd\u4e3a\u6570\u5b57");
        }
    }

    private void fillDefaults(PetSupplier supplier)
    {
        if (StringUtils.isEmpty(supplier.getSupplierType()))
        {
            supplier.setSupplierType("NORMAL");
        }
        if (StringUtils.isEmpty(supplier.getStatus()))
        {
            supplier.setStatus("0");
        }
        if (supplier.getCreditLimit() == null)
        {
            supplier.setCreditLimit(BigDecimal.ZERO);
        }
    }
}
