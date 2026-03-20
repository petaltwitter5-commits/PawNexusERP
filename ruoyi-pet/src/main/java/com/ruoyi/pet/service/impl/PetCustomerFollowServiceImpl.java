package com.ruoyi.pet.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pet.domain.PetCustomerFollow;
import com.ruoyi.pet.mapper.PetCustomerFollowMapper;
import com.ruoyi.pet.service.IPetCustomerFollowService;

@Service
public class PetCustomerFollowServiceImpl implements IPetCustomerFollowService
{
    @Autowired
    private PetCustomerFollowMapper customerFollowMapper;

    @Override
    public PetCustomerFollow selectPetCustomerFollowById(Long followId)
    {
        return customerFollowMapper.selectPetCustomerFollowById(followId);
    }

    @Override
    public List<PetCustomerFollow> selectPetCustomerFollowList(PetCustomerFollow customerFollow)
    {
        return customerFollowMapper.selectPetCustomerFollowList(customerFollow);
    }

    @Override
    public List<PetCustomerFollow> selectRecentPetCustomerFollowList(Long customerId, Integer limit)
    {
        return customerFollowMapper.selectRecentPetCustomerFollowList(customerId, limit);
    }

    @Override
    public int insertPetCustomerFollow(PetCustomerFollow customerFollow)
    {
        fillDefaults(customerFollow);
        return customerFollowMapper.insertPetCustomerFollow(customerFollow);
    }

    @Override
    public int updatePetCustomerFollow(PetCustomerFollow customerFollow)
    {
        fillDefaults(customerFollow);
        return customerFollowMapper.updatePetCustomerFollow(customerFollow);
    }

    @Override
    public int deletePetCustomerFollowByIds(Long[] followIds)
    {
        return customerFollowMapper.deletePetCustomerFollowByIds(followIds);
    }

    private void fillDefaults(PetCustomerFollow customerFollow)
    {
        if (customerFollow.getFollowDate() == null)
        {
            customerFollow.setFollowDate(new Date());
        }
        if (StringUtils.isEmpty(customerFollow.getFollowType()))
        {
            customerFollow.setFollowType("PHONE");
        }
    }
}
