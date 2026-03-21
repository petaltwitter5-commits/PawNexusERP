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
import com.ruoyi.pet.domain.PetTransferOrder;
import com.ruoyi.pet.service.IPetTransferOrderService;

@RestController
@RequestMapping("/pet/transfer")
public class PetTransferOrderController extends BaseController
{
    @Autowired
    private IPetTransferOrderService transferOrderService;

    @PreAuthorize("@ss.hasPermi('pet:transfer:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetTransferOrder transferOrder)
    {
        startPage();
        List<PetTransferOrder> list = transferOrderService.selectPetTransferOrderList(transferOrder);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:transfer:export')")
    @Log(title = "库存调拨单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetTransferOrder transferOrder)
    {
        List<PetTransferOrder> list = transferOrderService.selectPetTransferOrderList(transferOrder);
        ExcelUtil<PetTransferOrder> util = new ExcelUtil<>(PetTransferOrder.class);
        util.exportExcel(response, list, "库存调拨单数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:transfer:query')")
    @GetMapping("/{transferId}")
    public AjaxResult getInfo(@PathVariable Long transferId)
    {
        return success(transferOrderService.selectPetTransferOrderById(transferId));
    }

    //100号问题的api
    @PreAuthorize("@ss.hasPermi('pet:transfer:add')")
    @Log(title = "库存调拨单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetTransferOrder transferOrder)
    {
        if (!transferOrderService.checkTransferNoUnique(transferOrder))
        {
            return error("新增库存调拨单失败，调拨单号已存在");
        }
        transferOrder.setCreateBy(getUsername());
        return toAjax(transferOrderService.insertPetTransferOrder(transferOrder));
    }

    @PreAuthorize("@ss.hasPermi('pet:transfer:edit')")
    @Log(title = "库存调拨单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetTransferOrder transferOrder)
    {
        if (!transferOrderService.checkTransferNoUnique(transferOrder))
        {
            return error("修改库存调拨单失败，调拨单号已存在");
        }
        transferOrder.setUpdateBy(getUsername());
        return toAjax(transferOrderService.updatePetTransferOrder(transferOrder));
    }

    @PreAuthorize("@ss.hasPermi('pet:transfer:remove')")
    @Log(title = "库存调拨单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{transferIds}")
    public AjaxResult remove(@PathVariable Long[] transferIds)
    {
        return toAjax(transferOrderService.deletePetTransferOrderByIds(transferIds, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:transfer:approve')")
    @Log(title = "库存调拨单", businessType = BusinessType.UPDATE)
    @PostMapping("/approve/{transferId}")
    public AjaxResult approve(@PathVariable Long transferId)
    {
        return toAjax(transferOrderService.approvePetTransferOrder(transferId, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:transfer:outbound')")
    @Log(title = "库存调拨单", businessType = BusinessType.UPDATE)
    @PostMapping("/outbound/{transferId}")
    public AjaxResult outbound(@PathVariable Long transferId)
    {
        return toAjax(transferOrderService.outboundPetTransferOrder(transferId, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('pet:transfer:inbound')")
    @Log(title = "库存调拨单", businessType = BusinessType.UPDATE)
    @PostMapping("/inbound/{transferId}")
    public AjaxResult inbound(@PathVariable Long transferId)
    {
        return toAjax(transferOrderService.inboundPetTransferOrder(transferId, getUsername()));
    }
}
