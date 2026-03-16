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
import com.ruoyi.pet.domain.PetPurchaseReceipt;
import com.ruoyi.pet.service.IPetPurchaseReceiptService;

@RestController
@RequestMapping("/pet/purchaseReceipt")
public class PetPurchaseReceiptController extends BaseController
{
    @Autowired
    private IPetPurchaseReceiptService purchaseReceiptService;

    @PreAuthorize("@ss.hasPermi('pet:purchaseReceipt:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetPurchaseReceipt purchaseReceipt)
    {
        startPage();
        List<PetPurchaseReceipt> list = purchaseReceiptService.selectPetPurchaseReceiptList(purchaseReceipt);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseReceipt:export')")
    @Log(title = "采购入库单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetPurchaseReceipt purchaseReceipt)
    {
        List<PetPurchaseReceipt> list = purchaseReceiptService.selectPetPurchaseReceiptList(purchaseReceipt);
        ExcelUtil<PetPurchaseReceipt> util = new ExcelUtil<>(PetPurchaseReceipt.class);
        util.exportExcel(response, list, "采购入库单数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseReceipt:query')")
    @GetMapping("/{receiptId}")
    public AjaxResult getInfo(@PathVariable Long receiptId)
    {
        return success(purchaseReceiptService.selectPetPurchaseReceiptById(receiptId));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseReceipt:add')")
    @Log(title = "采购入库单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetPurchaseReceipt purchaseReceipt)
    {
        if (!purchaseReceiptService.checkReceiptNoUnique(purchaseReceipt))
        {
            return error("新增采购入库单失败，入库单号已存在");
        }
        purchaseReceipt.setCreateBy(getUsername());
        return toAjax(purchaseReceiptService.insertPetPurchaseReceipt(purchaseReceipt));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseReceipt:edit')")
    @Log(title = "采购入库单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetPurchaseReceipt purchaseReceipt)
    {
        if (!purchaseReceiptService.checkReceiptNoUnique(purchaseReceipt))
        {
            return error("修改采购入库单失败，入库单号已存在");
        }
        purchaseReceipt.setUpdateBy(getUsername());
        return toAjax(purchaseReceiptService.updatePetPurchaseReceipt(purchaseReceipt));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseReceipt:remove')")
    @Log(title = "采购入库单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{receiptIds}")
    public AjaxResult remove(@PathVariable Long[] receiptIds)
    {
        return toAjax(purchaseReceiptService.deletePetPurchaseReceiptByIds(receiptIds, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseReceipt:inbound')")
    @Log(title = "采购入库单", businessType = BusinessType.UPDATE)
    @PostMapping("/inbound/{receiptId}")
    public AjaxResult inbound(@PathVariable Long receiptId)
    {
        return toAjax(purchaseReceiptService.inboundPetPurchaseReceipt(receiptId, getUsername()));
    }
}
