package com.ruoyi.pet.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.pet.domain.PetApBill;
import com.ruoyi.pet.mapper.PetApBillMapper;
import com.ruoyi.pet.service.IPetApBillService;
import com.ruoyi.pet.service.impl.support.PetFinanceSyncSupport;

@Service
public class PetApBillServiceImpl implements IPetApBillService
{
    @Autowired
    private PetApBillMapper apBillMapper;

    @Autowired
    private PetFinanceSyncSupport financeSyncSupport;

    @Override
    public PetApBill selectPetApBillById(Long billId)
    {
        financeSyncSupport.syncAllPayableBills();
        return apBillMapper.selectPetApBillById(billId);
    }

    @Override
    public List<PetApBill> selectPetApBillList(PetApBill apBill)
    {
        financeSyncSupport.syncAllPayableBills();
        return apBillMapper.selectPetApBillList(apBill);
    }
}
