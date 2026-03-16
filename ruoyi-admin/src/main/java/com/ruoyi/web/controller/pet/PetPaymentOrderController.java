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
import com.ruoyi.pet.domain.PetPaymentOrder;
import com.ruoyi.pet.service.IPetPaymentOrderService;

@RestController
@RequestMapping("/pet/payment")
public class PetPaymentOrderController extends BaseController
{
    @Autowired
    private IPetPaymentOrderService paymentOrderService;

    @PreAuthorize("@ss.hasPermi('pet:payment:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetPaymentOrder paymentOrder)
    {
        startPage();
        List<PetPaymentOrder> list = paymentOrderService.selectPetPaymentOrderList(paymentOrder);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:payment:export')")
    @Log(title = "付款单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetPaymentOrder paymentOrder)
    {
        List<PetPaymentOrder> list = paymentOrderService.selectPetPaymentOrderList(paymentOrder);
        ExcelUtil<PetPaymentOrder> util = new ExcelUtil<>(PetPaymentOrder.class);
        util.exportExcel(response, list, "付款单数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:payment:query')")
    @GetMapping("/{paymentId}")
    public AjaxResult getInfo(@PathVariable Long paymentId)
    {
        return success(paymentOrderService.selectPetPaymentOrderById(paymentId));
    }

    @PreAuthorize("@ss.hasPermi('pet:payment:add')")
    @Log(title = "付款单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetPaymentOrder paymentOrder)
    {
        if (!paymentOrderService.checkPaymentNoUnique(paymentOrder))
        {
            return error("新增付款单失败，付款单号已存在");
        }
        paymentOrder.setCreateBy(getUsername());
        return toAjax(paymentOrderService.insertPetPaymentOrder(paymentOrder));
    }

    @PreAuthorize("@ss.hasPermi('pet:payment:edit')")
    @Log(title = "付款单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetPaymentOrder paymentOrder)
    {
        if (!paymentOrderService.checkPaymentNoUnique(paymentOrder))
        {
            return error("修改付款单失败，付款单号已存在");
        }
        paymentOrder.setUpdateBy(getUsername());
        return toAjax(paymentOrderService.updatePetPaymentOrder(paymentOrder));
    }

    @PreAuthorize("@ss.hasPermi('pet:payment:remove')")
    @Log(title = "付款单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{paymentIds}")
    public AjaxResult remove(@PathVariable Long[] paymentIds)
    {
        return toAjax(paymentOrderService.deletePetPaymentOrderByIds(paymentIds));
    }

    @PreAuthorize("@ss.hasPermi('pet:payment:settle')")
    @Log(title = "付款单", businessType = BusinessType.UPDATE)
    @PostMapping("/settle/{paymentId}")
    public AjaxResult settle(@PathVariable Long paymentId)
    {
        return toAjax(paymentOrderService.settlePetPaymentOrder(paymentId, getUsername()));
    }
}
