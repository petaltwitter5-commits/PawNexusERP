package com.ruoyi.web.controller.pet;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.pet.domain.PetStock;
import com.ruoyi.pet.domain.PetStockSummary;
import com.ruoyi.pet.service.IPetStockService;

@RestController
@RequestMapping("/pet/stock")
public class PetStockController extends BaseController
{
    @Autowired
    private IPetStockService stockService;

    @PreAuthorize("@ss.hasPermi('pet:stock:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetStock stock)
    {
        startPage();
        List<PetStock> list = stockService.selectPetStockList(stock);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:stock:list')")
    @GetMapping("/summary")
    public AjaxResult summary(PetStock stock)
    {
        PetStockSummary summary = stockService.selectPetStockSummary(stock);
        return success(summary);
    }

    @PreAuthorize("@ss.hasPermi('pet:stock:export')")
    @Log(title = "库存台账", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetStock stock)
    {
        List<PetStock> list = stockService.selectPetStockList(stock);
        ExcelUtil<PetStock> util = new ExcelUtil<>(PetStock.class);
        util.exportExcel(response, list, "库存台账数据");
    }
}
