package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetSaleOutbound;
import com.ruoyi.pet.domain.PetSaleOutboundItem;

public interface PetSaleOutboundMapper
{
    PetSaleOutbound selectPetSaleOutboundById(Long outboundId);

    List<PetSaleOutbound> selectPetSaleOutboundList(PetSaleOutbound saleOutbound);

    PetSaleOutbound checkOutboundNoUnique(String outboundNo);

    int insertPetSaleOutbound(PetSaleOutbound saleOutbound);

    int updatePetSaleOutbound(PetSaleOutbound saleOutbound);

    int updatePetSaleOutboundStatus(PetSaleOutbound saleOutbound);

    int deletePetSaleOutboundByIds(@Param("outboundIds") Long[] outboundIds, @Param("updateBy") String updateBy);

    List<PetSaleOutboundItem> selectPetSaleOutboundItemList(Long outboundId);

    int deletePetSaleOutboundItemByOutboundId(Long outboundId);

    int deletePetSaleOutboundItemByOutboundIds(Long[] outboundIds);

    int batchPetSaleOutboundItem(List<PetSaleOutboundItem> itemList);
}
