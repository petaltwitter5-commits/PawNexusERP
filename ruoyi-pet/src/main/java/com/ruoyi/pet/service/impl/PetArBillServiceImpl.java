package com.ruoyi.pet.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.pet.domain.PetArBill;
import com.ruoyi.pet.mapper.PetArBillMapper;
import com.ruoyi.pet.service.IPetArBillService;
import com.ruoyi.pet.service.impl.support.PetFinanceSyncSupport;

@Service
public class PetArBillServiceImpl implements IPetArBillService
{
    @Autowired
    private PetArBillMapper arBillMapper;

    @Autowired
    private PetFinanceSyncSupport financeSyncSupport;

    @Override
    public PetArBill selectPetArBillById(Long billId)
    {
        financeSyncSupport.syncAllReceivableBills();
        return arBillMapper.selectPetArBillById(billId);
    }

    @Override
    public List<PetArBill> selectPetArBillList(PetArBill arBill)
    {
        financeSyncSupport.syncAllReceivableBills();
        return arBillMapper.selectPetArBillList(arBill);
    }
}
