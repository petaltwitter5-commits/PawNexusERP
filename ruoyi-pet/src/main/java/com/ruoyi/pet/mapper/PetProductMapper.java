package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetProduct;

public interface PetProductMapper
{
    PetProduct selectPetProductById(Long productId);

    List<PetProduct> selectPetProductList(PetProduct product);

    PetProduct checkProductCodeUnique(@Param("productCode") String productCode);

    int insertPetProduct(PetProduct product);

    int updatePetProduct(PetProduct product);

    int deletePetProductByIds(@Param("productIds") Long[] productIds, @Param("updateBy") String updateBy);
}
