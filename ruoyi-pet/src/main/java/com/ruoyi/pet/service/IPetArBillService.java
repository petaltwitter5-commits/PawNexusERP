package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetArBill;

public interface IPetArBillService
{
    PetArBill selectPetArBillById(Long billId);

    List<PetArBill> selectPetArBillList(PetArBill arBill);
}
