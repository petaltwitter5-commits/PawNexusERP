package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetCustomerFollow;

public interface IPetCustomerFollowService
{
    PetCustomerFollow selectPetCustomerFollowById(Long followId);

    List<PetCustomerFollow> selectPetCustomerFollowList(PetCustomerFollow customerFollow);

    int insertPetCustomerFollow(PetCustomerFollow customerFollow);

    int updatePetCustomerFollow(PetCustomerFollow customerFollow);

    int deletePetCustomerFollowByIds(Long[] followIds);
}
