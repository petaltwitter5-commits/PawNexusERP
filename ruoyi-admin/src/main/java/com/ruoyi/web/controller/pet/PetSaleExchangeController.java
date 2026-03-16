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
import com.ruoyi.pet.domain.PetSaleExchange;
import com.ruoyi.pet.service.IPetSaleExchangeService;

@RestController
@RequestMapping("/pet/saleExchange")
public class PetSaleExchangeController extends BaseController
{
    @Autowired
    private IPetSaleExchangeService saleExchangeService;

    @PreAuthorize("@ss.hasPermi('pet:saleExchange:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetSaleExchange saleExchange)
    {
        startPage();
        List<PetSaleExchange> list = saleExchangeService.selectPetSaleExchangeList(saleExchange);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:saleExchange:export')")
    @Log(title = "销售换货单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetSaleExchange saleExchange)
    {
        List<PetSaleExchange> list = saleExchangeService.selectPetSaleExchangeList(saleExchange);
        ExcelUtil<PetSaleExchange> util = new ExcelUtil<>(PetSaleExchange.class);
        util.exportExcel(response, list, "销售换货单数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:saleExchange:query')")
    @GetMapping("/{exchangeId}")
    public AjaxResult getInfo(@PathVariable Long exchangeId)
    {
        return success(saleExchangeService.selectPetSaleExchangeById(exchangeId));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleExchange:add')")
    @Log(title = "销售换货单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetSaleExchange saleExchange)
    {
        if (!saleExchangeService.checkExchangeNoUnique(saleExchange))
        {
            return error("新增销售换货单失败，换货单号已存在");
        }
        saleExchange.setCreateBy(getUsername());
        return toAjax(saleExchangeService.insertPetSaleExchange(saleExchange));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleExchange:edit')")
    @Log(title = "销售换货单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetSaleExchange saleExchange)
    {
        if (!saleExchangeService.checkExchangeNoUnique(saleExchange))
        {
            return error("修改销售换货单失败，换货单号已存在");
        }
        saleExchange.setUpdateBy(getUsername());
        return toAjax(saleExchangeService.updatePetSaleExchange(saleExchange));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleExchange:remove')")
    @Log(title = "销售换货单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{exchangeIds}")
    public AjaxResult remove(@PathVariable Long[] exchangeIds)
    {
        return toAjax(saleExchangeService.deletePetSaleExchangeByIds(exchangeIds, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleExchange:approve')")
    @Log(title = "销售换货单", businessType = BusinessType.UPDATE)
    @PostMapping("/approve/{exchangeId}")
    public AjaxResult approve(@PathVariable Long exchangeId)
    {
        return toAjax(saleExchangeService.approvePetSaleExchange(exchangeId, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleExchange:reject')")
    @Log(title = "销售换货单", businessType = BusinessType.UPDATE)
    @PostMapping("/reject/{exchangeId}")
    public AjaxResult reject(@PathVariable Long exchangeId)
    {
        return toAjax(saleExchangeService.rejectPetSaleExchange(exchangeId, getUsername()));
    }
}
