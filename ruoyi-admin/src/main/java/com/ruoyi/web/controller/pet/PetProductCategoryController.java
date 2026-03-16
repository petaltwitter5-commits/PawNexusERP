package com.ruoyi.web.controller.pet;

import java.util.List;
import org.apache.commons.lang3.ArrayUtils;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.pet.domain.PetProductCategory;
import com.ruoyi.pet.service.IPetProductCategoryService;

@RestController
@RequestMapping("/pet/category")
public class PetProductCategoryController extends BaseController
{
    @Autowired
    private IPetProductCategoryService productCategoryService;

    @PreAuthorize("@ss.hasPermi('pet:category:list')")
    @GetMapping("/list")
    public AjaxResult list(PetProductCategory category)
    {
        List<PetProductCategory> categories = productCategoryService.selectPetProductCategoryList(category);
        return success(productCategoryService.buildCategoryTree(categories));
    }

    @PreAuthorize("@ss.hasPermi('pet:category:list')")
    @GetMapping("/list/exclude/{categoryId}")
    public AjaxResult excludeChild(@PathVariable Long categoryId)
    {
        List<PetProductCategory> categories = productCategoryService.selectPetProductCategoryList(new PetProductCategory());
        categories.removeIf(c -> c.getCategoryId().intValue() == categoryId
            || ArrayUtils.contains(StringUtils.split(c.getAncestors(), ","), String.valueOf(categoryId)));
        return success(productCategoryService.buildCategoryTreeSelect(categories));
    }

    @PreAuthorize("@ss.hasPermi('pet:category:query')")
    @GetMapping("/{categoryId}")
    public AjaxResult getInfo(@PathVariable Long categoryId)
    {
        return success(productCategoryService.selectPetProductCategoryById(categoryId));
    }

    @PreAuthorize("@ss.hasPermi('pet:category:query')")
    @GetMapping("/treeselect")
    public AjaxResult treeselect(PetProductCategory category)
    {
        List<PetProductCategory> categories = productCategoryService.selectPetProductCategoryList(category);
        List<TreeSelect> treeSelects = productCategoryService.buildCategoryTreeSelect(categories);
        return success(treeSelects);
    }

    @PreAuthorize("@ss.hasPermi('pet:category:export')")
    @Log(title = "商品分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetProductCategory category)
    {
        List<PetProductCategory> list = productCategoryService.selectPetProductCategoryList(category);
        ExcelUtil<PetProductCategory> util = new ExcelUtil<>(PetProductCategory.class);
        util.exportExcel(response, list, "商品分类数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:category:add')")
    @Log(title = "商品分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetProductCategory category)
    {
        if (!productCategoryService.checkCategoryNameUnique(category))
        {
            return error("新增分类失败，同级分类名称已存在");
        }
        category.setCreateBy(getUsername());
        return toAjax(productCategoryService.insertPetProductCategory(category));
    }

    @PreAuthorize("@ss.hasPermi('pet:category:edit')")
    @Log(title = "商品分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetProductCategory category)
    {
        if (!productCategoryService.checkCategoryNameUnique(category))
        {
            return error("修改分类失败，同级分类名称已存在");
        }
        category.setUpdateBy(getUsername());
        return toAjax(productCategoryService.updatePetProductCategory(category));
    }

    @PreAuthorize("@ss.hasPermi('pet:category:remove')")
    @Log(title = "商品分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{categoryId}")
    public AjaxResult remove(@PathVariable Long categoryId)
    {
        if (productCategoryService.hasChildByCategoryId(categoryId))
        {
            return warn("存在下级分类，不允许删除");
        }
        if (productCategoryService.checkCategoryExistProduct(categoryId))
        {
            return warn("分类下存在商品，不允许删除");
        }
        return toAjax(productCategoryService.deletePetProductCategoryById(categoryId));
    }
}
