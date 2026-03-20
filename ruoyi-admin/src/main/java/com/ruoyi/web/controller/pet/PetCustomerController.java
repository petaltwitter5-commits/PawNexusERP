package com.ruoyi.web.controller.pet;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.pet.domain.PetCustomer;
import com.ruoyi.pet.domain.PetCustomerFollow;
import com.ruoyi.pet.service.IPetCustomerFollowService;
import com.ruoyi.pet.service.IPetCustomerService;

@RestController
@RequestMapping("/pet/customer")
public class PetCustomerController extends BaseController
{
    @Autowired
    private IPetCustomerService customerService;

    @Autowired
    private IPetCustomerFollowService customerFollowService;

    @PreAuthorize("@ss.hasPermi('pet:customer:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetCustomer customer)
    {
        startPage();
        List<PetCustomer> list = customerService.selectPetCustomerList(customer);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:customer:export')")
    @Log(title = "客户档案", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetCustomer customer)
    {
        List<PetCustomer> list = customerService.selectPetCustomerList(customer);
        ExcelUtil<PetCustomer> util = new ExcelUtil<>(PetCustomer.class);
        util.exportExcel(response, list, "客户档案数据");
    }

    @Log(title = "客户档案", businessType = BusinessType.IMPORT)
    @PreAuthorize("@ss.hasPermi('pet:customer:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<PetCustomer> util = new ExcelUtil<>(PetCustomer.class);
        List<PetCustomer> customerList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = customerService.importPetCustomer(customerList, updateSupport, operName);
        return success(message);
    }

    @PreAuthorize("@ss.hasPermi('pet:customer:import')")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<PetCustomer> util = new ExcelUtil<>(PetCustomer.class);
        util.importTemplateExcel(response, "客户档案数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:customer:query')")
    @GetMapping("/{customerId}")
    public AjaxResult getInfo(@PathVariable Long customerId)
    {
        return success(customerService.selectPetCustomerById(customerId));
    }

    @PreAuthorize("@ss.hasPermi('pet:customer:detail')")
    @GetMapping("/detail/{customerId}")
    public AjaxResult detail(@PathVariable Long customerId)
    {
        PetCustomer customer = customerService.selectPetCustomerById(customerId);
        if (customer == null)
        {
            return error("客户不存在");
        }

        List<PetCustomerFollow> followList = customerFollowService.selectRecentPetCustomerFollowList(customerId, 100);
        Map<String, Object> detail = new HashMap<>(2);
        detail.put("customer", customer);
        detail.put("followList", followList);
        return success(detail);
    }

    @PreAuthorize("@ss.hasPermi('pet:customer:add')")
    @Log(title = "客户档案", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PetCustomer customer)
    {
        if (!customerService.checkCustomerCodeUnique(customer))
        {
            return error("新增客户失败，客户编码已存在");
        }
        customer.setCreateBy(getUsername());
        return toAjax(customerService.insertPetCustomer(customer));
    }

    @PreAuthorize("@ss.hasPermi('pet:customer:edit')")
    @Log(title = "客户档案", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody PetCustomer customer)
    {
        if (!customerService.checkCustomerCodeUnique(customer))
        {
            return error("修改客户失败，客户编码已存在");
        }
        customer.setUpdateBy(getUsername());
        return toAjax(customerService.updatePetCustomer(customer));
    }

    @PreAuthorize("@ss.hasPermi('pet:customer:remove')")
    @Log(title = "客户档案", businessType = BusinessType.DELETE)
    @DeleteMapping("/{customerIds}")
    public AjaxResult remove(@PathVariable Long[] customerIds)
    {
        return toAjax(customerService.deletePetCustomerByIds(customerIds, getUsername()));
    }
}
