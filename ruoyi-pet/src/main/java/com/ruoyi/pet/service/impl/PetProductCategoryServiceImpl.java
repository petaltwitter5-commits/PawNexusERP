package com.ruoyi.pet.service.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pet.domain.PetProductCategory;
import com.ruoyi.pet.mapper.PetProductCategoryMapper;
import com.ruoyi.pet.service.IPetProductCategoryService;

@Service
public class PetProductCategoryServiceImpl implements IPetProductCategoryService
{
    private static final String STATUS_NORMAL = "0";

    @Autowired
    private PetProductCategoryMapper categoryMapper;

    @Override
    public PetProductCategory selectPetProductCategoryById(Long categoryId)
    {
        return categoryMapper.selectPetProductCategoryById(categoryId);
    }

    @Override
    public List<PetProductCategory> selectPetProductCategoryList(PetProductCategory category)
    {
        return categoryMapper.selectPetProductCategoryList(category);
    }

    @Override
    public List<PetProductCategory> buildCategoryTree(List<PetProductCategory> categories)
    {
        List<PetProductCategory> returnList = new ArrayList<>();
        List<Long> tempList = categories.stream().map(PetProductCategory::getCategoryId).collect(Collectors.toList());
        for (PetProductCategory category : categories)
        {
            if (!tempList.contains(category.getParentId()))
            {
                recursionFn(categories, category);
                returnList.add(category);
            }
        }
        if (returnList.isEmpty())
        {
            returnList = categories;
        }
        return returnList;
    }

    @Override
    public List<TreeSelect> buildCategoryTreeSelect(List<PetProductCategory> categories)
    {
        List<PetProductCategory> categoryTrees = buildCategoryTree(categories);
        return categoryTrees.stream().map(this::buildTreeSelect).collect(Collectors.toList());
    }

    @Override
    public boolean checkCategoryNameUnique(PetProductCategory category)
    {
        Long categoryId = StringUtils.isNull(category.getCategoryId()) ? -1L : category.getCategoryId();
        Long parentId = category.getParentId() == null ? 0L : category.getParentId();
        PetProductCategory info = categoryMapper.checkCategoryNameUnique(category.getCategoryName(), parentId);
        return StringUtils.isNull(info) || info.getCategoryId().longValue() == categoryId.longValue();
    }

    @Override
    public boolean hasChildByCategoryId(Long categoryId)
    {
        return categoryMapper.hasChildByCategoryId(categoryId) > 0;
    }

    @Override
    public boolean checkCategoryExistProduct(Long categoryId)
    {
        return categoryMapper.checkCategoryExistProduct(categoryId) > 0;
    }

    @Override
    public int insertPetProductCategory(PetProductCategory category)
    {
        fillDefaults(category);
        if (category.getParentId() == null || category.getParentId() == 0L)
        {
            category.setParentId(0L);
            category.setAncestors("0");
        }
        else
        {
            PetProductCategory parent = categoryMapper.selectPetProductCategoryById(category.getParentId());
            if (StringUtils.isNull(parent))
            {
                throw new ServiceException("上级分类不存在");
            }
            if (!STATUS_NORMAL.equals(parent.getStatus()))
            {
                throw new ServiceException("上级分类已停用，不允许新增子分类");
            }
            category.setAncestors(parent.getAncestors() + "," + parent.getCategoryId());
        }
        return categoryMapper.insertPetProductCategory(category);
    }

    @Override
    public int updatePetProductCategory(PetProductCategory category)
    {
        fillDefaults(category);
        if (category.getParentId() == null)
        {
            category.setParentId(0L);
        }
        if (category.getCategoryId().equals(category.getParentId()))
        {
            throw new ServiceException("上级分类不能是自己");
        }

        PetProductCategory oldCategory = categoryMapper.selectPetProductCategoryById(category.getCategoryId());
        if (StringUtils.isNull(oldCategory))
        {
            throw new ServiceException("商品分类不存在");
        }

        String newAncestors = "0";
        if (category.getParentId() != 0L)
        {
            PetProductCategory newParent = categoryMapper.selectPetProductCategoryById(category.getParentId());
            if (StringUtils.isNull(newParent))
            {
                throw new ServiceException("上级分类不存在");
            }
            newAncestors = newParent.getAncestors() + "," + newParent.getCategoryId();
        }
        category.setAncestors(newAncestors);
        updateCategoryChildren(category.getCategoryId(), newAncestors, oldCategory.getAncestors());
        int result = categoryMapper.updatePetProductCategory(category);
        if (STATUS_NORMAL.equals(category.getStatus()) && StringUtils.isNotEmpty(newAncestors) && !"0".equals(newAncestors))
        {
            categoryMapper.updateCategoryStatusNormal(Convert.toLongArray(newAncestors));
        }
        return result;
    }

    @Override
    public int deletePetProductCategoryById(Long categoryId)
    {
        return categoryMapper.deletePetProductCategoryById(categoryId);
    }

    private void fillDefaults(PetProductCategory category)
    {
        if (category.getOrderNum() == null)
        {
            category.setOrderNum(0);
        }
        if (StringUtils.isEmpty(category.getStatus()))
        {
            category.setStatus(STATUS_NORMAL);
        }
    }

    private void updateCategoryChildren(Long categoryId, String newAncestors, String oldAncestors)
    {
        List<PetProductCategory> children = categoryMapper.selectChildrenCategoryById(categoryId);
        for (PetProductCategory child : children)
        {
            child.setAncestors(child.getAncestors().replaceFirst(oldAncestors, newAncestors));
            categoryMapper.updateCategoryAncestors(child.getCategoryId(), child.getAncestors());
        }
    }

    private TreeSelect buildTreeSelect(PetProductCategory category)
    {
        TreeSelect treeSelect = new TreeSelect();
        treeSelect.setId(category.getCategoryId());
        treeSelect.setLabel(category.getCategoryName());
        treeSelect.setDisabled(!STATUS_NORMAL.equals(category.getStatus()));
        if (category.getChildren() != null && !category.getChildren().isEmpty())
        {
            @SuppressWarnings("unchecked")
            List<PetProductCategory> children = (List<PetProductCategory>) category.getChildren();
            treeSelect.setChildren(children.stream().map(this::buildTreeSelect).collect(Collectors.toList()));
        }
        return treeSelect;
    }

    private void recursionFn(List<PetProductCategory> list, PetProductCategory category)
    {
        List<PetProductCategory> childList = getChildList(list, category);
        category.setChildren(childList);
        for (PetProductCategory child : childList)
        {
            if (hasChild(list, child))
            {
                recursionFn(list, child);
            }
        }
    }

    private List<PetProductCategory> getChildList(List<PetProductCategory> list, PetProductCategory category)
    {
        List<PetProductCategory> childList = new ArrayList<>();
        Iterator<PetProductCategory> it = list.iterator();
        while (it.hasNext())
        {
            PetProductCategory item = it.next();
            if (StringUtils.isNotNull(item.getParentId()) && item.getParentId().longValue() == category.getCategoryId().longValue())
            {
                childList.add(item);
            }
        }
        return childList;
    }

    private boolean hasChild(List<PetProductCategory> list, PetProductCategory category)
    {
        return !getChildList(list, category).isEmpty();
    }
}
