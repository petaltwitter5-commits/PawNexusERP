package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetCustomer;

public interface IPetCustomerService
{
    PetCustomer selectPetCustomerById(Long customerId);

    List<PetCustomer> selectPetCustomerList(PetCustomer customer);

    boolean checkCustomerCodeUnique(PetCustomer customer);

    int insertPetCustomer(PetCustomer customer);

    int updatePetCustomer(PetCustomer customer);

    int deletePetCustomerByIds(Long[] customerIds, String updateBy);

    String importPetCustomer(List<PetCustomer> customerList, boolean updateSupport, String operName);
}
