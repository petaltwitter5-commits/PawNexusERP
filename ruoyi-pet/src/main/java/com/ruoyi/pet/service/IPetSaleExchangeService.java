package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetSaleExchange;

public interface IPetSaleExchangeService
{
    PetSaleExchange selectPetSaleExchangeById(Long exchangeId);

    List<PetSaleExchange> selectPetSaleExchangeList(PetSaleExchange saleExchange);

    boolean checkExchangeNoUnique(PetSaleExchange saleExchange);

    int insertPetSaleExchange(PetSaleExchange saleExchange);

    int updatePetSaleExchange(PetSaleExchange saleExchange);

    int deletePetSaleExchangeByIds(Long[] exchangeIds, String updateBy);

    int approvePetSaleExchange(Long exchangeId, String updateBy);

    int rejectPetSaleExchange(Long exchangeId, String updateBy);
}
