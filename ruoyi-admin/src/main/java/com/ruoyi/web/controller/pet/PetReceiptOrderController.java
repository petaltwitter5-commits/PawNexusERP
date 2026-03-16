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
import com.ruoyi.pet.domain.PetReceiptOrder;
import com.ruoyi.pet.service.IPetReceiptOrderService;

@RestController
@RequestMapping("/pet/receipt")
public class PetReceiptOrderController extends BaseController
{
    @Autowired
    private IPetReceiptOrderService receiptOrderService;

    @PreAuthorize("@ss.hasPermi('pet:receipt:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetReceiptOrder receiptOrder)
    {
        startPage();
        List<PetReceiptOrder> list = receiptOrderService.selectPetReceiptOrderList(receiptOrder);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:receipt:export')")
    @Log(title = "收款单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetReceiptOrder receiptOrder)
    {
        List<PetReceiptOrder> list = receiptOrderService.selectPetReceiptOrderList(receiptOrder);
        ExcelUtil<PetReceiptOrder> util = new ExcelUtil<>(PetReceiptOrder.class);
        util.exportExcel(response, list, "收款单数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:receipt:query')")
    @GetMapping("/{receiptId}")
    public AjaxResult getInfo(@PathVariable Long receiptId)
    {
        return success(receiptOrderService.selectPetReceiptOrderById(receiptId));
    }

    @PreAuthorize("@ss.hasPermi('pet:receipt:add')")
    @Log(title = "收款单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetReceiptOrder receiptOrder)
    {
        if (!receiptOrderService.checkReceiptNoUnique(receiptOrder))
        {
            return error("新增收款单失败，收款单号已存在");
        }
        receiptOrder.setCreateBy(getUsername());
        return toAjax(receiptOrderService.insertPetReceiptOrder(receiptOrder));
    }

    @PreAuthorize("@ss.hasPermi('pet:receipt:edit')")
    @Log(title = "收款单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetReceiptOrder receiptOrder)
    {
        if (!receiptOrderService.checkReceiptNoUnique(receiptOrder))
        {
            return error("修改收款单失败，收款单号已存在");
        }
        receiptOrder.setUpdateBy(getUsername());
        return toAjax(receiptOrderService.updatePetReceiptOrder(receiptOrder));
    }

    @PreAuthorize("@ss.hasPermi('pet:receipt:remove')")
    @Log(title = "收款单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{receiptIds}")
    public AjaxResult remove(@PathVariable Long[] receiptIds)
    {
        return toAjax(receiptOrderService.deletePetReceiptOrderByIds(receiptIds));
    }

    @PreAuthorize("@ss.hasPermi('pet:receipt:settle')")
    @Log(title = "收款单", businessType = BusinessType.UPDATE)
    @PostMapping("/settle/{receiptId}")
    public AjaxResult settle(@PathVariable Long receiptId)
    {
        return toAjax(receiptOrderService.settlePetReceiptOrder(receiptId, getUsername()));
    }
}
