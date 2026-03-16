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
import com.ruoyi.pet.domain.PetPurchaseReturn;
import com.ruoyi.pet.service.IPetPurchaseReturnService;

@RestController
@RequestMapping("/pet/purchaseReturn")
public class PetPurchaseReturnController extends BaseController
{
    @Autowired
    private IPetPurchaseReturnService purchaseReturnService;

    @PreAuthorize("@ss.hasPermi('pet:purchaseReturn:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetPurchaseReturn purchaseReturn)
    {
        startPage();
        List<PetPurchaseReturn> list = purchaseReturnService.selectPetPurchaseReturnList(purchaseReturn);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseReturn:export')")
    @Log(title = "采购退货单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetPurchaseReturn purchaseReturn)
    {
        List<PetPurchaseReturn> list = purchaseReturnService.selectPetPurchaseReturnList(purchaseReturn);
        ExcelUtil<PetPurchaseReturn> util = new ExcelUtil<>(PetPurchaseReturn.class);
        util.exportExcel(response, list, "采购退货单数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseReturn:query')")
    @GetMapping("/{returnId}")
    public AjaxResult getInfo(@PathVariable Long returnId)
    {
        return success(purchaseReturnService.selectPetPurchaseReturnById(returnId));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseReturn:add')")
    @Log(title = "采购退货单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetPurchaseReturn purchaseReturn)
    {
        if (!purchaseReturnService.checkReturnNoUnique(purchaseReturn))
        {
            return error("新增采购退货单失败，退货单号已存在");
        }
        purchaseReturn.setCreateBy(getUsername());
        return toAjax(purchaseReturnService.insertPetPurchaseReturn(purchaseReturn));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseReturn:edit')")
    @Log(title = "采购退货单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetPurchaseReturn purchaseReturn)
    {
        if (!purchaseReturnService.checkReturnNoUnique(purchaseReturn))
        {
            return error("修改采购退货单失败，退货单号已存在");
        }
        purchaseReturn.setUpdateBy(getUsername());
        return toAjax(purchaseReturnService.updatePetPurchaseReturn(purchaseReturn));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseReturn:remove')")
    @Log(title = "采购退货单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{returnIds}")
    public AjaxResult remove(@PathVariable Long[] returnIds)
    {
        return toAjax(purchaseReturnService.deletePetPurchaseReturnByIds(returnIds, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseReturn:approve')")
    @Log(title = "采购退货单", businessType = BusinessType.UPDATE)
    @PostMapping("/approve/{returnId}")
    public AjaxResult approve(@PathVariable Long returnId)
    {
        return toAjax(purchaseReturnService.approvePetPurchaseReturn(returnId, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseReturn:outbound')")
    @Log(title = "采购退货单", businessType = BusinessType.UPDATE)
    @PostMapping("/outbound/{returnId}")
    public AjaxResult outbound(@PathVariable Long returnId)
    {
        return toAjax(purchaseReturnService.outboundPetPurchaseReturn(returnId, getUsername()));
    }
}
