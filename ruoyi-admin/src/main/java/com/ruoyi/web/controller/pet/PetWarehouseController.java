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
import com.ruoyi.pet.domain.PetWarehouse;
import com.ruoyi.pet.service.IPetWarehouseService;

@RestController
@RequestMapping("/pet/warehouse")
public class PetWarehouseController extends BaseController
{
    @Autowired
    private IPetWarehouseService warehouseService;

    @PreAuthorize("@ss.hasPermi('pet:warehouse:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetWarehouse warehouse)
    {
        startPage();
        List<PetWarehouse> list = warehouseService.selectPetWarehouseList(warehouse);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:warehouse:export')")
    @Log(title = "仓库档案", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetWarehouse warehouse)
    {
        List<PetWarehouse> list = warehouseService.selectPetWarehouseList(warehouse);
        ExcelUtil<PetWarehouse> util = new ExcelUtil<>(PetWarehouse.class);
        util.exportExcel(response, list, "仓库档案数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:warehouse:query')")
    @GetMapping("/{warehouseId}")
    public AjaxResult getInfo(@PathVariable Long warehouseId)
    {
        return success(warehouseService.selectPetWarehouseById(warehouseId));
    }

    @PreAuthorize("@ss.hasPermi('pet:warehouse:add')")
    @Log(title = "仓库档案", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetWarehouse warehouse)
    {
        if (!warehouseService.checkWarehouseCodeUnique(warehouse))
        {
            return error("新增仓库失败，仓库编码已存在");
        }
        warehouse.setCreateBy(getUsername());
        return toAjax(warehouseService.insertPetWarehouse(warehouse));
    }

    @PreAuthorize("@ss.hasPermi('pet:warehouse:edit')")
    @Log(title = "仓库档案", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetWarehouse warehouse)
    {
        if (!warehouseService.checkWarehouseCodeUnique(warehouse))
        {
            return error("修改仓库失败，仓库编码已存在");
        }
        warehouse.setUpdateBy(getUsername());
        return toAjax(warehouseService.updatePetWarehouse(warehouse));
    }
    // 问题101号，仓库可以随便删除
    @PreAuthorize("@ss.hasPermi('pet:warehouse:remove')")
    @Log(title = "仓库档案", businessType = BusinessType.DELETE)
    @DeleteMapping("/{warehouseIds}")
    public AjaxResult remove(@PathVariable Long[] warehouseIds)
    {
        return toAjax(warehouseService.deletePetWarehouseByIds(warehouseIds, getUsername()));
    }
}
