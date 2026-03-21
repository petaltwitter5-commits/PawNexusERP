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
import com.ruoyi.pet.domain.PetSaleOrder;
import com.ruoyi.pet.service.IPetSaleOrderService;

@RestController
@RequestMapping("/pet/saleOrder")
public class PetSaleOrderController extends BaseController
{
    @Autowired
    private IPetSaleOrderService saleOrderService;

    @PreAuthorize("@ss.hasPermi('pet:saleOrder:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetSaleOrder saleOrder)
    {
        startPage();
        List<PetSaleOrder> list = saleOrderService.selectPetSaleOrderList(saleOrder);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:saleOrder:export')")
    @Log(title = "销售订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetSaleOrder saleOrder)
    {
        List<PetSaleOrder> list = saleOrderService.selectPetSaleOrderList(saleOrder);
        ExcelUtil<PetSaleOrder> util = new ExcelUtil<>(PetSaleOrder.class);
        util.exportExcel(response, list, "销售订单数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:saleOrder:query')")
    @GetMapping("/{orderId}")
    public AjaxResult getInfo(@PathVariable Long orderId)
    {
        return success(saleOrderService.selectPetSaleOrderById(orderId));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleOrder:add')")
    @Log(title = "销售订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetSaleOrder saleOrder)
    {
        if (!saleOrderService.checkOrderNoUnique(saleOrder))
        {
            return error("新增销售订单失败，销售单号已存在");
        }
        saleOrder.setCreateBy(getUsername());
        return toAjax(saleOrderService.insertPetSaleOrder(saleOrder));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleOrder:edit')")
    @Log(title = "销售订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetSaleOrder saleOrder)
    {
        if (!saleOrderService.checkOrderNoUnique(saleOrder))
        {
            return error("修改销售订单失败，销售单号已存在");
        }
        saleOrder.setUpdateBy(getUsername());
        return toAjax(saleOrderService.updatePetSaleOrder(saleOrder));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleOrder:remove')")
    @Log(title = "销售订单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{orderIds}")
    public AjaxResult remove(@PathVariable Long[] orderIds)
    {
        return toAjax(saleOrderService.deletePetSaleOrderByIds(orderIds, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleOrder:submit')")
    @Log(title = "销售订单", businessType = BusinessType.UPDATE)
    @PostMapping("/submit/{orderId}")
    public AjaxResult submit(@PathVariable Long orderId)
    {
        return toAjax(saleOrderService.submitPetSaleOrder(orderId, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleOrder:approve')")
    @Log(title = "销售订单", businessType = BusinessType.UPDATE)
    @PostMapping("/approve/{orderId}")
    public AjaxResult approve(@PathVariable Long orderId, @Validated @RequestBody(required = false) PetApprovalActionRequest actionRequest)
    {
        String opinion = actionRequest == null ? null : actionRequest.getOpinion();
        return toAjax(saleOrderService.approvePetSaleOrder(orderId, getUsername(), opinion));
    }

    @PreAuthorize("@ss.hasPermi('pet:saleOrder:reject')")
    @Log(title = "销售订单", businessType = BusinessType.UPDATE)
    @PostMapping("/reject/{orderId}")
    public AjaxResult reject(@PathVariable Long orderId, @Validated @RequestBody(required = false) PetApprovalActionRequest actionRequest)
    {
        String opinion = actionRequest == null ? null : actionRequest.getOpinion();
        return toAjax(saleOrderService.rejectPetSaleOrder(orderId, getUsername(), opinion));
    }
}
