package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetProductCategory;

public interface PetProductCategoryMapper
{
    PetProductCategory selectPetProductCategoryById(Long categoryId);

    List<PetProductCategory> selectPetProductCategoryList(PetProductCategory category);

    PetProductCategory checkCategoryNameUnique(@Param("categoryName") String categoryName, @Param("parentId") Long parentId);

    int insertPetProductCategory(PetProductCategory category);

    int updatePetProductCategory(PetProductCategory category);

    int deletePetProductCategoryById(Long categoryId);

    int hasChildByCategoryId(Long categoryId);

    int checkCategoryExistProduct(Long categoryId);

    List<PetProductCategory> selectChildrenCategoryById(Long categoryId);

    int updateCategoryAncestors(@Param("categoryId") Long categoryId, @Param("ancestors") String ancestors);

    int updateCategoryStatusNormal(Long[] categoryIds);
}
