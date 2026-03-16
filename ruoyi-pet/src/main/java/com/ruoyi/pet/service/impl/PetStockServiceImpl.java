package com.ruoyi.pet.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.pet.domain.PetStock;
import com.ruoyi.pet.domain.PetStockSummary;
import com.ruoyi.pet.domain.PetStockTxn;
import com.ruoyi.pet.mapper.PetStockMapper;
import com.ruoyi.pet.service.IPetStockService;

@Service
public class PetStockServiceImpl implements IPetStockService
{
    @Autowired
    private PetStockMapper stockMapper;

    @Override
    public List<PetStock> selectPetStockList(PetStock stock)
    {
        return stockMapper.selectPetStockList(stock);
    }

    @Override
    public PetStockSummary selectPetStockSummary(PetStock stock)
    {
        return stockMapper.selectPetStockSummary(stock);
    }

    @Override
    public List<PetStockTxn> selectPetStockTxnList(PetStockTxn stockTxn)
    {
        return stockMapper.selectPetStockTxnList(stockTxn);
    }
}
