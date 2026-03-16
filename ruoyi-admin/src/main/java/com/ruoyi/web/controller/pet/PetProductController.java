package com.ruoyi.web.controller.pet;

import java.util.List;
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
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.pet.domain.PetProduct;
import com.ruoyi.pet.service.IPetProductService;

@RestController
@RequestMapping("/pet/product")
public class PetProductController extends BaseController
{
    @Autowired
    private IPetProductService productService;

    @PreAuthorize("@ss.hasPermi('pet:product:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetProduct product)
    {
        startPage();
        List<PetProduct> list = productService.selectPetProductList(product);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:product:export')")
    @Log(title = "商品档案", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetProduct product)
    {
        List<PetProduct> list = productService.selectPetProductList(product);
        ExcelUtil<PetProduct> util = new ExcelUtil<>(PetProduct.class);
        util.exportExcel(response, list, "商品档案数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:product:query')")
    @GetMapping("/{productId}")
    public AjaxResult getInfo(@PathVariable Long productId)
    {
        return success(productService.selectPetProductById(productId));
    }

    @PreAuthorize("@ss.hasPermi('pet:product:add')")
    @Log(title = "商品档案", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetProduct product)
    {
        if (!productService.checkProductCodeUnique(product))
        {
            return error("新增商品失败，商品编码已存在");
        }
        product.setCreateBy(getUsername());
        return toAjax(productService.insertPetProduct(product));
    }

    @PreAuthorize("@ss.hasPermi('pet:product:edit')")
    @Log(title = "商品档案", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetProduct product)
    {
        if (!productService.checkProductCodeUnique(product))
        {
            return error("修改商品失败，商品编码已存在");
        }
        product.setUpdateBy(getUsername());
        return toAjax(productService.updatePetProduct(product));
    }

    @PreAuthorize("@ss.hasPermi('pet:product:remove')")
    @Log(title = "商品档案", businessType = BusinessType.DELETE)
    @DeleteMapping("/{productIds}")
    public AjaxResult remove(@PathVariable Long[] productIds)
    {
        return toAjax(productService.deletePetProductByIds(productIds, getUsername()));
    }
}
