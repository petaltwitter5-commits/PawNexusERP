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
import com.ruoyi.pet.domain.PetSaleReturn;
import com.ruoyi.pet.service.IPetSaleReturnService;

@RestController
@RequestMapping("/pet/saleReturn")
public class PetSaleReturnController extends BaseController
{
    @Autowired
    private IPetSaleReturnService saleReturnService;

    @PreAuthorize("@ss.hasPermi('pet:saleReturn:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetSaleReturn saleReturn)
    {
        startPage();
        List<PetSaleReturn> list = saleReturnService.selectPetSaleReturnList(saleReturn);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:saleReturn:export')")
    @Log(title = "销售退货单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetSaleReturn saleReturn)
    {
        List<PetSaleReturn> list = saleReturnService.selectPetSaleReturnList(saleReturn);
        ExcelUtil<PetSaleReturn> util = new ExcelUtil<>(PetSaleReturn.class);
        util.exportExcel(response, list, "销售退货单数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:saleReturn:query')")
    @GetMapping("/{returnId}")
    public AjaxResult getInfo(@PathVariable Long returnId)
    {
        return success(saleReturnService.selectPetSaleReturnById(returnId));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleReturn:add')")
    @Log(title = "销售退货单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetSaleReturn saleReturn)
    {
        if (!saleReturnService.checkReturnNoUnique(saleReturn))
        {
            return error("新增销售退货单失败，退货单号已存在");
        }
        saleReturn.setCreateBy(getUsername());
        return toAjax(saleReturnService.insertPetSaleReturn(saleReturn));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleReturn:edit')")
    @Log(title = "销售退货单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetSaleReturn saleReturn)
    {
        if (!saleReturnService.checkReturnNoUnique(saleReturn))
        {
            return error("修改销售退货单失败，退货单号已存在");
        }
        saleReturn.setUpdateBy(getUsername());
        return toAjax(saleReturnService.updatePetSaleReturn(saleReturn));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleReturn:remove')")
    @Log(title = "销售退货单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{returnIds}")
    public AjaxResult remove(@PathVariable Long[] returnIds)
    {
        return toAjax(saleReturnService.deletePetSaleReturnByIds(returnIds, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleReturn:approve')")
    @Log(title = "销售退货单", businessType = BusinessType.UPDATE)
    @PostMapping("/approve/{returnId}")
    public AjaxResult approve(@PathVariable Long returnId)
    {
        return toAjax(saleReturnService.approvePetSaleReturn(returnId, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleReturn:inbound')")
    @Log(title = "销售退货单", businessType = BusinessType.UPDATE)
    @PostMapping("/inbound/{returnId}")
    public AjaxResult inbound(@PathVariable Long returnId)
    {
        return toAjax(saleReturnService.inboundPetSaleReturn(returnId, getUsername()));
    }
}
