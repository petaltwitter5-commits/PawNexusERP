package com.ruoyi.pet.service;

import java.util.List;
import com.ruoyi.pet.domain.PetApBill;

public interface IPetApBillService
{
    PetApBill selectPetApBillById(Long billId);

    List<PetApBill> selectPetApBillList(PetApBill apBill);
}
