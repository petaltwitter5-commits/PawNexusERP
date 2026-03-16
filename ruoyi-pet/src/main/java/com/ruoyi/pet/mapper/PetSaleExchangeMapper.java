package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetSaleExchange;

public interface PetSaleExchangeMapper
{
    PetSaleExchange selectPetSaleExchangeById(Long exchangeId);

    List<PetSaleExchange> selectPetSaleExchangeList(PetSaleExchange saleExchange);

    PetSaleExchange checkExchangeNoUnique(String exchangeNo);

    int insertPetSaleExchange(PetSaleExchange saleExchange);

    int updatePetSaleExchange(PetSaleExchange saleExchange);

    int updatePetSaleExchangeStatus(PetSaleExchange saleExchange);

    int deletePetSaleExchangeByIds(@Param("exchangeIds") Long[] exchangeIds, @Param("updateBy") String updateBy);
}
