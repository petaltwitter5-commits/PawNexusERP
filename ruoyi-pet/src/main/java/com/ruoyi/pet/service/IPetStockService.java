package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetStock;
import com.ruoyi.pet.domain.PetStockSummary;
import com.ruoyi.pet.domain.PetStockTxn;

public interface IPetStockService
{
    List<PetStock> selectPetStockList(PetStock stock);

    PetStockSummary selectPetStockSummary(PetStock stock);

    List<PetStockTxn> selectPetStockTxnList(PetStockTxn stockTxn);
}
