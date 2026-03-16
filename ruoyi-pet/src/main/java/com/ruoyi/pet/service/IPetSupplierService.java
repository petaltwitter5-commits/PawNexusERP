package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetSupplier;

public interface IPetSupplierService
{
    PetSupplier selectPetSupplierById(Long supplierId);

    List<PetSupplier> selectPetSupplierList(PetSupplier supplier);

    boolean checkSupplierCodeUnique(PetSupplier supplier);

    int insertPetSupplier(PetSupplier supplier);

    int updatePetSupplier(PetSupplier supplier);

    int deletePetSupplierByIds(Long[] supplierIds, String updateBy);
}
