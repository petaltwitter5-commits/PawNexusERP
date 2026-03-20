package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetCustomerFollow;

public interface PetCustomerFollowMapper
{
    PetCustomerFollow selectPetCustomerFollowById(Long followId);

    List<PetCustomerFollow> selectPetCustomerFollowList(PetCustomerFollow customerFollow);

    List<PetCustomerFollow> selectRecentPetCustomerFollowList(@Param("customerId") Long customerId, @Param("limit") Integer limit);

    int insertPetCustomerFollow(PetCustomerFollow customerFollow);

    int updatePetCustomerFollow(PetCustomerFollow customerFollow);

    int deletePetCustomerFollowByIds(@Param("followIds") Long[] followIds);
}
