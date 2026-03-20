package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetCustomerFollow;

public interface IPetCustomerFollowService
{
    PetCustomerFollow selectPetCustomerFollowById(Long followId);

    List<PetCustomerFollow> selectPetCustomerFollowList(PetCustomerFollow customerFollow);

    List<PetCustomerFollow> selectRecentPetCustomerFollowList(Long customerId, Integer limit);

    int insertPetCustomerFollow(PetCustomerFollow customerFollow);

    int updatePetCustomerFollow(PetCustomerFollow customerFollow);

    int deletePetCustomerFollowByIds(Long[] followIds);
}
