package com.ruoyi.pet.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.pet.domain.PetCustomer;

public interface PetCustomerMapper
{
    PetCustomer selectPetCustomerById(Long customerId);

    List<PetCustomer> selectPetCustomerList(PetCustomer customer);

    PetCustomer checkCustomerCodeUnique(@Param("customerCode") String customerCode);

    int insertPetCustomer(PetCustomer customer);

    int updatePetCustomer(PetCustomer customer);

    int deletePetCustomerByIds(@Param("customerIds") Long[] customerIds, @Param("updateBy") String updateBy);
}
