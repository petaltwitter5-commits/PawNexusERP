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
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.pet.domain.PetStockTxn;
import com.ruoyi.pet.service.IPetStockService;

@RestController
@RequestMapping("/pet/stockTxn")
public class PetStockTxnController extends BaseController
{
    @Autowired
    private IPetStockService stockService;

    @PreAuthorize("@ss.hasPermi('pet:stockTxn:list')")
    @GetMapping("/list")
    public TableDataInfo list(PetStockTxn stockTxn)
    {
        startPage();
        List<PetStockTxn> list = stockService.selectPetStockTxnList(stockTxn);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('pet:stockTxn:export')")
    @Log(title = "库存流水", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PetStockTxn stockTxn)
    {
        List<PetStockTxn> list = stockService.selectPetStockTxnList(stockTxn);
        ExcelUtil<PetStockTxn> util = new ExcelUtil<>(PetStockTxn.class);
        util.exportExcel(response, list, "库存流水数据");
    }
}
