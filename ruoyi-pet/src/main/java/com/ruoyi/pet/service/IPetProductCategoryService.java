package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.pet.domain.PetProductCategory;

public interface IPetProductCategoryService
{
    PetProductCategory selectPetProductCategoryById(Long categoryId);

    List<PetProductCategory> selectPetProductCategoryList(PetProductCategory category);

    List<PetProductCategory> buildCategoryTree(List<PetProductCategory> categories);

    List<TreeSelect> buildCategoryTreeSelect(List<PetProductCategory> categories);

    boolean checkCategoryNameUnique(PetProductCategory category);

    boolean hasChildByCategoryId(Long categoryId);

    boolean checkCategoryExistProduct(Long categoryId);

    int insertPetProductCategory(PetProductCategory category);

    int updatePetProductCategory(PetProductCategory category);

    int deletePetProductCategoryById(Long categoryId);
}
