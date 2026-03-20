package com.ruoyi.pet.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pet.domain.PetCustomer;
import com.ruoyi.pet.mapper.PetCustomerMapper;
import com.ruoyi.pet.service.IPetCustomerService;

@Service
public class PetCustomerServiceImpl implements IPetCustomerService
{
    @Autowired
    private PetCustomerMapper customerMapper;

    @Override
    public PetCustomer selectPetCustomerById(Long customerId)
    {
        return customerMapper.selectPetCustomerById(customerId);
    }

    @Override
    public List<PetCustomer> selectPetCustomerList(PetCustomer customer)
    {
        return customerMapper.selectPetCustomerList(customer);
    }

    @Override
    public boolean checkCustomerCodeUnique(PetCustomer customer)
    {
        Long customerId = StringUtils.isNull(customer.getCustomerId()) ? -1L : customer.getCustomerId();
        PetCustomer info = customerMapper.checkCustomerCodeUnique(customer.getCustomerCode());
        return StringUtils.isNull(info) || info.getCustomerId().longValue() == customerId.longValue();
    }

    @Override
    public int insertPetCustomer(PetCustomer customer)
    {
        validateNumericFields(customer);
        fillDefaults(customer);
        return customerMapper.insertPetCustomer(customer);
    }

    @Override
    public int updatePetCustomer(PetCustomer customer)
    {
        validateNumericFields(customer);
        fillDefaults(customer);
        return customerMapper.updatePetCustomer(customer);
    }

    @Override
    public int deletePetCustomerByIds(Long[] customerIds, String updateBy)
    {
        return customerMapper.deletePetCustomerByIds(customerIds, updateBy);
    }

    @Override
    public String importPetCustomer(List<PetCustomer> customerList, boolean updateSupport, String operName)
    {
        if (StringUtils.isNull(customerList) || customerList.isEmpty())
        {
            throw new ServiceException("导入客户数据不能为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (PetCustomer customer : customerList)
        {
            try
            {
                if (StringUtils.isEmpty(customer.getCustomerCode()) || StringUtils.isEmpty(customer.getCustomerName()))
                {
                    failureNum++;
                    failureMsg.append("<br/>").append(failureNum).append("、客户编码或客户名称为空");
                    continue;
                }
                validateNumericFields(customer);
                PetCustomer exists = customerMapper.checkCustomerCodeUnique(customer.getCustomerCode());
                if (StringUtils.isNull(exists))
                {
                    customer.setCreateBy(operName);
                    fillDefaults(customer);
                    customerMapper.insertPetCustomer(customer);
                    successNum++;
                    successMsg.append("<br/>").append(successNum).append("、客户 ").append(customer.getCustomerCode()).append(" 导入成功");
                }
                else if (updateSupport)
                {
                    customer.setCustomerId(exists.getCustomerId());
                    customer.setUpdateBy(operName);
                    fillDefaults(customer);
                    customerMapper.updatePetCustomer(customer);
                    successNum++;
                    successMsg.append("<br/>").append(successNum).append("、客户 ").append(customer.getCustomerCode()).append(" 更新成功");
                }
                else
                {
                    failureNum++;
                    failureMsg.append("<br/>").append(failureNum).append("、客户 ").append(customer.getCustomerCode()).append(" 已存在");
                }
            }
            catch (Exception e)
            {
                failureNum++;
                failureMsg.append("<br/>").append(failureNum).append("、客户 ").append(customer.getCustomerCode()).append(" 导入失败：").append(e.getMessage());
            }
        }
        if (failureNum > 0)
        {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据异常，错误如下：");
            throw new ServiceException(failureMsg.toString());
        }
        successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，详情如下：");
        return successMsg.toString();
    }

    private void validateNumericFields(PetCustomer customer)
    {
        if (StringUtils.isNotEmpty(customer.getContactPhone()) && !StringUtils.isNumeric(customer.getContactPhone()))
        {
            throw new ServiceException("\u8054\u7cfb\u7535\u8bdd\u53ea\u80fd\u4e3a\u6570\u5b57");
        }
    }

    private void fillDefaults(PetCustomer customer)
    {
        if (StringUtils.isEmpty(customer.getCustomerType()))
        {
            customer.setCustomerType("NORMAL");
        }
        if (StringUtils.isEmpty(customer.getStatus()))
        {
            customer.setStatus("0");
        }
        if (customer.getCreditLimit() == null)
        {
            customer.setCreditLimit(BigDecimal.ZERO);
        }
    }
}
