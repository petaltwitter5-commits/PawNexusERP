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
import com.ruoyi.pet.domain.PetOtherIncome;
import com.ruoyi.pet.service.IPetOtherIncomeService;

@RestController
@RequestMapping("/pet/income")
public class PetOtherIncomeController extends BaseController
{
    @Autowired
    private IPetOtherIncomeService otherIncomeService;

    @PreAuthorize("@ss.hasPermi('pet:income:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetOtherIncome otherIncome)
    {
        startPage();
        List<PetOtherIncome> list = otherIncomeService.selectPetOtherIncomeList(otherIncome);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:income:export')")
    @Log(title = "其他收入", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetOtherIncome otherIncome)
    {
        List<PetOtherIncome> list = otherIncomeService.selectPetOtherIncomeList(otherIncome);
        ExcelUtil<PetOtherIncome> util = new ExcelUtil<>(PetOtherIncome.class);
        util.exportExcel(response, list, "其他收入数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:income:query')")
    @GetMapping("/{incomeId}")
    public AjaxResult getInfo(@PathVariable Long incomeId)
    {
        return success(otherIncomeService.selectPetOtherIncomeById(incomeId));
    }

    @PreAuthorize("@ss.hasPermi('pet:income:add')")
    @Log(title = "其他收入", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetOtherIncome otherIncome)
    {
        if (!otherIncomeService.checkIncomeNoUnique(otherIncome))
        {
            return error("新增其他收入失败，单号已存在");
        }
        otherIncome.setCreateBy(getUsername());
        return toAjax(otherIncomeService.insertPetOtherIncome(otherIncome));
    }

    @PreAuthorize("@ss.hasPermi('pet:income:edit')")
    @Log(title = "其他收入", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetOtherIncome otherIncome)
    {
        if (!otherIncomeService.checkIncomeNoUnique(otherIncome))
        {
            return error("修改其他收入失败，单号已存在");
        }
        otherIncome.setUpdateBy(getUsername());
        return toAjax(otherIncomeService.updatePetOtherIncome(otherIncome));
    }

    @PreAuthorize("@ss.hasPermi('pet:income:remove')")
    @Log(title = "其他收入", businessType = BusinessType.DELETE)
    @DeleteMapping("/{incomeIds}")
    public AjaxResult remove(@PathVariable Long[] incomeIds)
    {
        return toAjax(otherIncomeService.deletePetOtherIncomeByIds(incomeIds));
    }
}
