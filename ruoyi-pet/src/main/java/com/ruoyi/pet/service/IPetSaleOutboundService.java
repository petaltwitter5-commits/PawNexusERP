package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetSaleOutbound;

public interface IPetSaleOutboundService
{
    PetSaleOutbound selectPetSaleOutboundById(Long outboundId);

    List<PetSaleOutbound> selectPetSaleOutboundList(PetSaleOutbound saleOutbound);

    boolean checkOutboundNoUnique(PetSaleOutbound saleOutbound);

    int insertPetSaleOutbound(PetSaleOutbound saleOutbound);

    int updatePetSaleOutbound(PetSaleOutbound saleOutbound);

    int deletePetSaleOutboundByIds(Long[] outboundIds, String updateBy);

    int outboundPetSaleOutbound(Long outboundId, String updateBy);
}
