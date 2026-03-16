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
import com.ruoyi.pet.domain.PetSaleOutbound;
import com.ruoyi.pet.service.IPetSaleOutboundService;

@RestController
@RequestMapping("/pet/saleOutbound")
public class PetSaleOutboundController extends BaseController
{
    @Autowired
    private IPetSaleOutboundService saleOutboundService;

    @PreAuthorize("@ss.hasPermi('pet:saleOutbound:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetSaleOutbound saleOutbound)
    {
        startPage();
        List<PetSaleOutbound> list = saleOutboundService.selectPetSaleOutboundList(saleOutbound);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:saleOutbound:export')")
    @Log(title = "销售出库单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetSaleOutbound saleOutbound)
    {
        List<PetSaleOutbound> list = saleOutboundService.selectPetSaleOutboundList(saleOutbound);
        ExcelUtil<PetSaleOutbound> util = new ExcelUtil<>(PetSaleOutbound.class);
        util.exportExcel(response, list, "销售出库单数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:saleOutbound:query')")
    @GetMapping("/{outboundId}")
    public AjaxResult getInfo(@PathVariable Long outboundId)
    {
        return success(saleOutboundService.selectPetSaleOutboundById(outboundId));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleOutbound:add')")
    @Log(title = "销售出库单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetSaleOutbound saleOutbound)
    {
        if (!saleOutboundService.checkOutboundNoUnique(saleOutbound))
        {
            return error("新增销售出库单失败，出库单号已存在");
        }
        saleOutbound.setCreateBy(getUsername());
        return toAjax(saleOutboundService.insertPetSaleOutbound(saleOutbound));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleOutbound:edit')")
    @Log(title = "销售出库单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetSaleOutbound saleOutbound)
    {
        if (!saleOutboundService.checkOutboundNoUnique(saleOutbound))
        {
            return error("修改销售出库单失败，出库单号已存在");
        }
        saleOutbound.setUpdateBy(getUsername());
        return toAjax(saleOutboundService.updatePetSaleOutbound(saleOutbound));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleOutbound:remove')")
    @Log(title = "销售出库单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{outboundIds}")
    public AjaxResult remove(@PathVariable Long[] outboundIds)
    {
        return toAjax(saleOutboundService.deletePetSaleOutboundByIds(outboundIds, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleOutbound:outbound')")
    @Log(title = "销售出库单", businessType = BusinessType.UPDATE)
    @PostMapping("/outbound/{outboundId}")
    public AjaxResult outbound(@PathVariable Long outboundId)
    {
        return toAjax(saleOutboundService.outboundPetSaleOutbound(outboundId, getUsername()));
    }
}
