package com.ruoyi.pet.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.pet.domain.PetSaleExchange;
import com.ruoyi.pet.mapper.PetSaleExchangeMapper;
import com.ruoyi.pet.service.IPetSaleExchangeService;

@Service
public class PetSaleExchangeServiceImpl implements IPetSaleExchangeService
{
    @Autowired
    private PetSaleExchangeMapper saleExchangeMapper;

    @Override
    public PetSaleExchange selectPetSaleExchangeById(Long exchangeId)
    {
        return saleExchangeMapper.selectPetSaleExchangeById(exchangeId);
    }

    @Override
    public List<PetSaleExchange> selectPetSaleExchangeList(PetSaleExchange saleExchange)
    {
        return saleExchangeMapper.selectPetSaleExchangeList(saleExchange);
    }

    @Override
    public boolean checkExchangeNoUnique(PetSaleExchange saleExchange)
    {
        if (StringUtils.isEmpty(saleExchange.getExchangeNo()))
        {
            return true;
        }
        Long exchangeId = StringUtils.isNull(saleExchange.getExchangeId()) ? -1L : saleExchange.getExchangeId();
        PetSaleExchange info = saleExchangeMapper.checkExchangeNoUnique(saleExchange.getExchangeNo());
        return StringUtils.isNull(info) || info.getExchangeId().longValue() == exchangeId.longValue();
    }

    @Override
    public int insertPetSaleExchange(PetSaleExchange saleExchange)
    {
        prepareDefaults(saleExchange);
        saleExchange.setStatus("draft");
        saleExchange.setApprovalStatus("draft");
        return saleExchangeMapper.insertPetSaleExchange(saleExchange);
    }

    @Override
    public int updatePetSaleExchange(PetSaleExchange saleExchange)
    {
        PetSaleExchange current = requireExchange(saleExchange.getExchangeId());
        if (!StringUtils.equals("draft", current.getStatus()))
        {
            throw new ServiceException("当前换货单状态不允许修改");
        }
        saleExchange.setStatus(current.getStatus());
        saleExchange.setApprovalStatus(current.getApprovalStatus());
        saleExchange.setReviewById(current.getReviewById());
        saleExchange.setReviewByName(current.getReviewByName());
        saleExchange.setReviewTime(current.getReviewTime());
        prepareDefaults(saleExchange);
        return saleExchangeMapper.updatePetSaleExchange(saleExchange);
    }

    @Override
    public int deletePetSaleExchangeByIds(Long[] exchangeIds, String updateBy)
    {
        for (Long exchangeId : exchangeIds)
        {
            PetSaleExchange current = requireExchange(exchangeId);
            if (!StringUtils.equals("draft", current.getStatus()))
            {
                throw new ServiceException("仅草稿状态换货单可删除");
            }
        }
        return saleExchangeMapper.deletePetSaleExchangeByIds(exchangeIds, updateBy);
    }

    @Override
    public int approvePetSaleExchange(Long exchangeId, String updateBy)
    {
        PetSaleExchange current = requireExchange(exchangeId);
        if (!StringUtils.equals("draft", current.getStatus()))
        {
            throw new ServiceException("仅草稿状态换货单可审核");
        }
        current.setStatus("approved");
        current.setApprovalStatus("approved");
        current.setReviewById(SecurityUtils.getUserId());
        current.setReviewByName(getCurrentOperatorName());
        current.setReviewTime(new Date());
        current.setUpdateBy(updateBy);
        return saleExchangeMapper.updatePetSaleExchangeStatus(current);
    }

    @Override
    public int rejectPetSaleExchange(Long exchangeId, String updateBy)
    {
        PetSaleExchange current = requireExchange(exchangeId);
        if (!StringUtils.equals("draft", current.getStatus()))
        {
            throw new ServiceException("仅草稿状态换货单可驳回");
        }
        current.setStatus("rejected");
        current.setApprovalStatus("rejected");
        current.setReviewById(SecurityUtils.getUserId());
        current.setReviewByName(getCurrentOperatorName());
        current.setReviewTime(new Date());
        current.setUpdateBy(updateBy);
        return saleExchangeMapper.updatePetSaleExchangeStatus(current);
    }

    private PetSaleExchange requireExchange(Long exchangeId)
    {
        PetSaleExchange saleExchange = saleExchangeMapper.selectPetSaleExchangeById(exchangeId);
        if (StringUtils.isNull(saleExchange))
        {
            throw new ServiceException("销售换货单不存在");
        }
        return saleExchange;
    }

    private void prepareDefaults(PetSaleExchange saleExchange)
    {
        if (StringUtils.isEmpty(saleExchange.getExchangeNo()))
        {
            saleExchange.setExchangeNo(generateExchangeNo());
        }
        if (saleExchange.getExchangeDate() == null)
        {
            saleExchange.setExchangeDate(DateUtils.getNowDate());
        }
        if (StringUtils.isEmpty(saleExchange.getExchangeMode()))
        {
            saleExchange.setExchangeMode("return_then_exchange");
        }
        if (saleExchange.getReturnAmount() == null)
        {
            saleExchange.setReturnAmount(BigDecimal.ZERO);
        }
        if (saleExchange.getExchangeAmount() == null)
        {
            saleExchange.setExchangeAmount(BigDecimal.ZERO);
        }
        saleExchange.setDifferenceAmount(saleExchange.getExchangeAmount().subtract(saleExchange.getReturnAmount()));
        if (!checkExchangeNoUnique(saleExchange))
        {
            throw new ServiceException("换货单号已存在");
        }
    }

    private String generateExchangeNo()
    {
        return "EX" + DateUtils.dateTimeNow("yyyyMMddHHmmss") + IdUtils.fastSimpleUUID().substring(0, 4).toUpperCase();
    }

    private String getCurrentOperatorName()
    {
        String nickName = SecurityUtils.getLoginUser().getUser().getNickName();
        return StringUtils.isNotEmpty(nickName) ? nickName : SecurityUtils.getUsername();
    }
}
