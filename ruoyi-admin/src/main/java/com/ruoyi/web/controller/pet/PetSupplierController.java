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
import com.ruoyi.pet.domain.PetSupplier;
import com.ruoyi.pet.service.IPetSupplierService;

@RestController
@RequestMapping("/pet/supplier")
public class PetSupplierController extends BaseController
{
    @Autowired
    private IPetSupplierService supplierService;

    @PreAuthorize("@ss.hasPermi('pet:supplier:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetSupplier supplier)
    {
        startPage();
        List<PetSupplier> list = supplierService.selectPetSupplierList(supplier);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:supplier:export')")
    @Log(title = "供应商档案", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetSupplier supplier)
    {
        List<PetSupplier> list = supplierService.selectPetSupplierList(supplier);
        ExcelUtil<PetSupplier> util = new ExcelUtil<>(PetSupplier.class);
        util.exportExcel(response, list, "供应商档案数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:supplier:query')")
    @GetMapping("/{supplierId}")
    public AjaxResult getInfo(@PathVariable Long supplierId)
    {
        return success(supplierService.selectPetSupplierById(supplierId));
    }

    @PreAuthorize("@ss.hasPermi('pet:supplier:add')")
    @Log(title = "供应商档案", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetSupplier supplier)
    {
        if (!supplierService.checkSupplierCodeUnique(supplier))
        {
            return error("新增供应商失败，供应商编码已存在");
        }
        supplier.setCreateBy(getUsername());
        return toAjax(supplierService.insertPetSupplier(supplier));
    }

    @PreAuthorize("@ss.hasPermi('pet:supplier:edit')")
    @Log(title = "供应商档案", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetSupplier supplier)
    {
        if (!supplierService.checkSupplierCodeUnique(supplier))
        {
            return error("修改供应商失败，供应商编码已存在");
        }
        supplier.setUpdateBy(getUsername());
        return toAjax(supplierService.updatePetSupplier(supplier));
    }

    @PreAuthorize("@ss.hasPermi('pet:supplier:remove')")
    @Log(title = "供应商档案", businessType = BusinessType.DELETE)
    @DeleteMapping("/{supplierIds}")
    public AjaxResult remove(@PathVariable Long[] supplierIds)
    {
        return toAjax(supplierService.deletePetSupplierByIds(supplierIds, getUsername()));
    }
}
