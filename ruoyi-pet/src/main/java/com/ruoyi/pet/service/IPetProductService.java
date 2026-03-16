package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetProduct;

public interface IPetProductService
{
    PetProduct selectPetProductById(Long productId);

    List<PetProduct> selectPetProductList(PetProduct product);

    boolean checkProductCodeUnique(PetProduct product);

    int insertPetProduct(PetProduct product);

    int updatePetProduct(PetProduct product);

    int deletePetProductByIds(Long[] productIds, String updateBy);
}
