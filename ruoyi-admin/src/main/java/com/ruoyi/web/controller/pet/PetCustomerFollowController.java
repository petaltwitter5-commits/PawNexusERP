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
import com.ruoyi.pet.domain.PetCustomerFollow;
import com.ruoyi.pet.service.IPetCustomerFollowService;

@RestController
@RequestMapping("/pet/customer/follow")
public class PetCustomerFollowController extends BaseController
{
    @Autowired
    private IPetCustomerFollowService customerFollowService;

    @PreAuthorize("@ss.hasPermi('pet:customerFollow:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetCustomerFollow customerFollow)
    {
        startPage();
        List<PetCustomerFollow> list = customerFollowService.selectPetCustomerFollowList(customerFollow);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:customerFollow:export')")
    @Log(title = "客户跟进", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetCustomerFollow customerFollow)
    {
        List<PetCustomerFollow> list = customerFollowService.selectPetCustomerFollowList(customerFollow);
        ExcelUtil<PetCustomerFollow> util = new ExcelUtil<>(PetCustomerFollow.class);
        util.exportExcel(response, list, "客户跟进数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:customerFollow:query')")
    @GetMapping("/{followId}")
    public AjaxResult getInfo(@PathVariable Long followId)
    {
        return success(customerFollowService.selectPetCustomerFollowById(followId));
    }

    @PreAuthorize("@ss.hasPermi('pet:customerFollow:add')")
    @Log(title = "客户跟进", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetCustomerFollow customerFollow)
    {
        customerFollow.setCreateBy(getUsername());
        if (customerFollow.getOwnerName() == null || customerFollow.getOwnerName().isEmpty())
        {
            customerFollow.setOwnerName(getUsername());
        }
        return toAjax(customerFollowService.insertPetCustomerFollow(customerFollow));
    }

    @PreAuthorize("@ss.hasPermi('pet:customerFollow:edit')")
    @Log(title = "客户跟进", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetCustomerFollow customerFollow)
    {
        customerFollow.setUpdateBy(getUsername());
        if (customerFollow.getOwnerName() == null || customerFollow.getOwnerName().isEmpty())
        {
            customerFollow.setOwnerName(getUsername());
        }
        return toAjax(customerFollowService.updatePetCustomerFollow(customerFollow));
    }

    @PreAuthorize("@ss.hasPermi('pet:customerFollow:remove')")
    @Log(title = "客户跟进", businessType = BusinessType.DELETE)
    @DeleteMapping("/{followIds}")
    public AjaxResult remove(@PathVariable Long[] followIds)
    {
        return toAjax(customerFollowService.deletePetCustomerFollowByIds(followIds));
    }
}
