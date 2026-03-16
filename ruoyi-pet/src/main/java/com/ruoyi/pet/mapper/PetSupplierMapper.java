package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetSupplier;

public interface PetSupplierMapper
{
    PetSupplier selectPetSupplierById(Long supplierId);

    List<PetSupplier> selectPetSupplierList(PetSupplier supplier);

    PetSupplier checkSupplierCodeUnique(@Param("supplierCode") String supplierCode);

    int insertPetSupplier(PetSupplier supplier);

    int updatePetSupplier(PetSupplier supplier);

    int deletePetSupplierByIds(@Param("supplierIds") Long[] supplierIds, @Param("updateBy") String updateBy);
}
