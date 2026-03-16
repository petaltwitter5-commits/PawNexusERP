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
import com.ruoyi.pet.domain.PetApBill;
import com.ruoyi.pet.service.IPetApBillService;

@RestController
@RequestMapping("/pet/ap")
public class PetApBillController extends BaseController
{
    @Autowired
    private IPetApBillService apBillService;

    @PreAuthorize("@ss.hasPermi('pet:ap:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetApBill apBill)
    {
        startPage();
        List<PetApBill> list = apBillService.selectPetApBillList(apBill);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:ap:export')")
    @Log(title = "应付账款", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetApBill apBill)
    {
        List<PetApBill> list = apBillService.selectPetApBillList(apBill);
        ExcelUtil<PetApBill> util = new ExcelUtil<>(PetApBill.class);
        util.exportExcel(response, list, "应付账款数据");
    }

    @PreAuthorize("@ss.hasPermi('pet:ap:query')")
    @GetMapping("/{billId}")
    public AjaxResult getInfo(@PathVariable Long billId)
    {
        return success(apBillService.selectPetApBillById(billId));
    }
}
