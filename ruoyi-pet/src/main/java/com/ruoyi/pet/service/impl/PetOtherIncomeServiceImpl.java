package com.ruoyi.pet.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.pet.domain.PetOtherIncome;
import com.ruoyi.pet.mapper.PetOtherIncomeMapper;
import com.ruoyi.pet.service.IPetOtherIncomeService;

@Service
public class PetOtherIncomeServiceImpl implements IPetOtherIncomeService
{
    @Autowired
    private PetOtherIncomeMapper otherIncomeMapper;

    @Override
    public PetOtherIncome selectPetOtherIncomeById(Long incomeId)
    {
        return otherIncomeMapper.selectPetOtherIncomeById(incomeId);
    }

    @Override
    public List<PetOtherIncome> selectPetOtherIncomeList(PetOtherIncome otherIncome)
    {
        return otherIncomeMapper.selectPetOtherIncomeList(otherIncome);
    }

    @Override
    public boolean checkIncomeNoUnique(PetOtherIncome otherIncome)
    {
        if (StringUtils.isEmpty(otherIncome.getIncomeNo()))
        {
            return true;
        }
        Long incomeId = StringUtils.isNull(otherIncome.getIncomeId()) ? -1L : otherIncome.getIncomeId();
        PetOtherIncome info = otherIncomeMapper.checkIncomeNoUnique(otherIncome.getIncomeNo());
        return StringUtils.isNull(info) || info.getIncomeId().longValue() == incomeId.longValue();
    }

    @Override
    public int insertPetOtherIncome(PetOtherIncome otherIncome)
    {
        prepareDefaults(otherIncome);
        return otherIncomeMapper.insertPetOtherIncome(otherIncome);
    }

    @Override
    public int updatePetOtherIncome(PetOtherIncome otherIncome)
    {
        prepareDefaults(otherIncome);
        return otherIncomeMapper.updatePetOtherIncome(otherIncome);
    }

    @Override
    public int deletePetOtherIncomeByIds(Long[] incomeIds)
    {
        return otherIncomeMapper.deletePetOtherIncomeByIds(incomeIds);
    }

    private void prepareDefaults(PetOtherIncome otherIncome)
    {
        if (StringUtils.isEmpty(otherIncome.getIncomeNo()))
        {
            otherIncome.setIncomeNo(generateIncomeNo());
        }
        if (otherIncome.getBusinessDate() == null)
        {
            otherIncome.setBusinessDate(DateUtils.getNowDate());
        }
        if (StringUtils.isEmpty(otherIncome.getIncomeType()))
        {
            otherIncome.setIncomeType("SERVICE");
        }
        if (StringUtils.isEmpty(otherIncome.getPayMethod()))
        {
            otherIncome.setPayMethod("BANK");
        }
        if (StringUtils.isEmpty(otherIncome.getStatus()))
        {
            otherIncome.setStatus("draft");
        }
        if (otherIncome.getAmount() == null)
        {
            otherIncome.setAmount(BigDecimal.ZERO);
        }
        if (!checkIncomeNoUnique(otherIncome))
        {
            throw new ServiceException("其他收入单号已存在");
        }
    }

    private String generateIncomeNo()
    {
        return "IN" + DateUtils.dateTimeNow("yyyyMMddHHmmss") + IdUtils.fastSimpleUUID().substring(0, 4).toUpperCase();
    }
}
