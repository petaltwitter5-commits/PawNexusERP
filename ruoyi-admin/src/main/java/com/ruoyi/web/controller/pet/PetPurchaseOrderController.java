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
import com.ruoyi.pet.domain.PetApprovalActionRequest;
import com.ruoyi.pet.domain.PetPurchaseOrder;
import com.ruoyi.pet.service.IPetPurchaseOrderService;

@RestController
@RequestMapping("/pet/purchaseOrder")
public class PetPurchaseOrderController extends BaseController
{
    @Autowired
    private IPetPurchaseOrderService purchaseOrderService;

    @PreAuthorize("@ss.hasPermi('pet:purchaseOrder:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetPurchaseOrder purchaseOrder)
    {
        startPage();
        List<PetPurchaseOrder> list = purchaseOrderService.selectPetPurchaseOrderList(purchaseOrder);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseOrder:export')")
    @Log(title = "采购订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetPurchaseOrder purchaseOrder)
    {
        List<PetPurchaseOrder> list = purchaseOrderService.selectPetPurchaseOrderList(purchaseOrder);
        ExcelUtil<PetPurchaseOrder> util = new ExcelUtil<>(PetPurchaseOrder.class);
        util.exportExcel(response, list, "采购订单数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseOrder:query')")
    @GetMapping("/{orderId}")
    public AjaxResult getInfo(@PathVariable Long orderId)
    {
        return success(purchaseOrderService.selectPetPurchaseOrderById(orderId));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseOrder:add')")
    @Log(title = "采购订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetPurchaseOrder purchaseOrder)
    {
        if (!purchaseOrderService.checkOrderNoUnique(purchaseOrder))
        {
            return error("新增采购订单失败，采购单号已存在");
        }
        purchaseOrder.setCreateBy(getUsername());
        return toAjax(purchaseOrderService.insertPetPurchaseOrder(purchaseOrder));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseOrder:edit')")
    @Log(title = "采购订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetPurchaseOrder purchaseOrder)
    {
        if (!purchaseOrderService.checkOrderNoUnique(purchaseOrder))
        {
            return error("修改采购订单失败，采购单号已存在");
        }
        purchaseOrder.setUpdateBy(getUsername());
        return toAjax(purchaseOrderService.updatePetPurchaseOrder(purchaseOrder));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseOrder:remove')")
    @Log(title = "采购订单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{orderIds}")
    public AjaxResult remove(@PathVariable Long[] orderIds)
    {
        return toAjax(purchaseOrderService.deletePetPurchaseOrderByIds(orderIds, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseOrder:submit')")
    @Log(title = "采购订单", businessType = BusinessType.UPDATE)
    @PostMapping("/submit/{orderId}")
    public AjaxResult submit(@PathVariable Long orderId)
    {
        return toAjax(purchaseOrderService.submitPetPurchaseOrder(orderId, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseOrder:approve')")
    @Log(title = "采购订单", businessType = BusinessType.UPDATE)
    @PostMapping("/approve/{orderId}")
    public AjaxResult approve(@PathVariable Long orderId, @Validated @RequestBody(required = false) PetApprovalActionRequest actionRequest)
    {
        String opinion = actionRequest == null ? null : actionRequest.getOpinion();
        return toAjax(purchaseOrderService.approvePetPurchaseOrder(orderId, getUsername(), opinion));
    }

    @PreAuthorize("@ss.hasPermi('pet:purchaseOrder:reject')")
    @Log(title = "采购订单", businessType = BusinessType.UPDATE)
    @PostMapping("/reject/{orderId}")
    public AjaxResult reject(@PathVariable Long orderId, @Validated @RequestBody(required = false) PetApprovalActionRequest actionRequest)
    {
        String opinion = actionRequest == null ? null : actionRequest.getOpinion();
        return toAjax(purchaseOrderService.rejectPetPurchaseOrder(orderId, getUsername(), opinion));
    }
}
