package com.ruoyi.web.controller.pet;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.pet.domain.PetArBill;
import com.ruoyi.pet.service.IPetArBillService;

@RestController
@RequestMapping("/pet/ar")
public class PetArBillController extends BaseController
{
    @Autowired
    private IPetArBillService arBillService;

    @PreAuthorize("@ss.hasPermi('pet:ar:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetArBill arBill)
    {
        startPage();
        List<PetArBill> list = arBillService.selectPetArBillList(arBill);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:ar:export')")
    @Log(title = "应收账款", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetArBill arBill)
    {
        List<PetArBill> list = arBillService.selectPetArBillList(arBill);
        ExcelUtil<PetArBill> util = new ExcelUtil<>(PetArBill.class);
        util.exportExcel(response, list, "应收账款数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:ar:query')")
    @GetMapping("/{billId}")
    public AjaxResult getInfo(@PathVariable Long billId)
    {
        return success(arBillService.selectPetArBillById(billId));
    }
}
