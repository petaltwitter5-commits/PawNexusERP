package com.ruoyi.pet.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.pet.domain.PetArBill;
import com.ruoyi.pet.domain.PetReceiptOrder;
import com.ruoyi.pet.domain.PetSaleOrder;
import com.ruoyi.pet.mapper.PetArBillMapper;
import com.ruoyi.pet.mapper.PetReceiptOrderMapper;
import com.ruoyi.pet.mapper.PetSaleOrderMapper;
import com.ruoyi.pet.service.IPetReceiptOrderService;
import com.ruoyi.pet.service.impl.support.PetFinanceSyncSupport;

@Service
public class PetReceiptOrderServiceImpl implements IPetReceiptOrderService
{
    private static final String STATUS_DRAFT = "draft";
    private static final String STATUS_SETTLED = "settled";
    private static final String STATUS_APPROVED = "approved";
    private static final String SOURCE_TYPE_SALE_ORDER = "SALE_ORDER";
    private static final String PAY_METHOD_BANK = "BANK";

    @Autowired
    private PetReceiptOrderMapper receiptOrderMapper;

    @Autowired
    private PetSaleOrderMapper saleOrderMapper;

    @Autowired
    private PetArBillMapper arBillMapper;

    @Autowired
    private PetFinanceSyncSupport financeSyncSupport;

    @Override
    public PetReceiptOrder selectPetReceiptOrderById(Long receiptId)
    {
        return receiptOrderMapper.selectPetReceiptOrderById(receiptId);
    }

    @Override
    public List<PetReceiptOrder> selectPetReceiptOrderList(PetReceiptOrder receiptOrder)
    {
        return receiptOrderMapper.selectPetReceiptOrderList(receiptOrder);
    }

    @Override
    public boolean checkReceiptNoUnique(PetReceiptOrder receiptOrder)
    {
        if (StringUtils.isEmpty(receiptOrder.getReceiptNo()))
        {
            return true;
        }
        Long receiptId = StringUtils.isNull(receiptOrder.getReceiptId()) ? -1L : receiptOrder.getReceiptId();
        PetReceiptOrder info = receiptOrderMapper.checkReceiptNoUnique(receiptOrder.getReceiptNo());
        return StringUtils.isNull(info) || info.getReceiptId().longValue() == receiptId.longValue();
    }

    @Transactional
    @Override
    public int insertPetReceiptOrder(PetReceiptOrder receiptOrder)
    {
        prepareNewReceiptOrder(receiptOrder);
        return receiptOrderMapper.insertPetReceiptOrder(receiptOrder);
    }

    @Transactional
    @Override
    public int updatePetReceiptOrder(PetReceiptOrder receiptOrder)
    {
        PetReceiptOrder current = getRequiredReceiptOrder(receiptOrder.getReceiptId());
        assertDraft(current);
        prepareExistingReceiptOrder(receiptOrder, current);
        return receiptOrderMapper.updatePetReceiptOrder(receiptOrder);
    }

    @Transactional
    @Override
    public int deletePetReceiptOrderByIds(Long[] receiptIds)
    {
        for (Long receiptId : receiptIds)
        {
            assertDraft(getRequiredReceiptOrder(receiptId));
        }
        return receiptOrderMapper.deletePetReceiptOrderByIds(receiptIds);
    }

    @Transactional
    @Override
    public int settlePetReceiptOrder(Long receiptId, String updateBy)
    {
        PetReceiptOrder receiptOrder = getRequiredReceiptOrder(receiptId);
        assertDraft(receiptOrder);
        financeSyncSupport.syncReceivableBillBySaleOrder(receiptOrder.getSourceId(), updateBy);
        PetArBill arBill = getOpenArBill(receiptOrder.getSourceId());
        BigDecimal settleAmount = normalizeAmount(receiptOrder.getAmount());
        if (settleAmount.compareTo(BigDecimal.ZERO) <= 0)
        {
            throw new ServiceException("收款金额必须大于0");
        }
        if (settleAmount.compareTo(normalizeAmount(arBill.getBalanceAmount())) > 0)
        {
            throw new ServiceException("收款金额不能大于应收余额");
        }
        receiptOrder.setSettledAmount(settleAmount);
        receiptOrder.setStatus(STATUS_SETTLED);
        receiptOrder.setUpdateBy(updateBy);
        receiptOrderMapper.updatePetReceiptOrderStatus(receiptOrder);
        financeSyncSupport.syncReceivableBillBySaleOrder(receiptOrder.getSourceId(), updateBy);
        return 1;
    }

    private void prepareNewReceiptOrder(PetReceiptOrder receiptOrder)
    {
        if (StringUtils.isEmpty(receiptOrder.getReceiptNo()))
        {
            receiptOrder.setReceiptNo(generateReceiptNo());
        }
        if (!checkReceiptNoUnique(receiptOrder))
        {
            throw new ServiceException("收款单号已存在");
        }
        receiptOrder.setStatus(STATUS_DRAFT);
        receiptOrder.setSettledAmount(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP));
        fillReceiptSource(receiptOrder);
    }

    private void prepareExistingReceiptOrder(PetReceiptOrder receiptOrder, PetReceiptOrder current)
    {
        receiptOrder.setReceiptNo(current.getReceiptNo());
        receiptOrder.setStatus(current.getStatus());
        receiptOrder.setSettledAmount(current.getSettledAmount());
        if (receiptOrder.getReceiptDate() == null)
        {
            receiptOrder.setReceiptDate(current.getReceiptDate());
        }
        if (StringUtils.isEmpty(receiptOrder.getPayMethod()))
        {
            receiptOrder.setPayMethod(current.getPayMethod());
        }
        fillReceiptSource(receiptOrder);
    }

    private void fillReceiptSource(PetReceiptOrder receiptOrder)
    {
        if (receiptOrder.getSourceId() == null)
        {
            throw new ServiceException("来源销售订单不能为空");
        }
        receiptOrder.setSourceType(SOURCE_TYPE_SALE_ORDER);
        PetSaleOrder saleOrder = saleOrderMapper.selectPetSaleOrderById(receiptOrder.getSourceId());
        if (StringUtils.isNull(saleOrder))
        {
            throw new ServiceException("来源销售订单不存在");
        }
        if (!StringUtils.equals(STATUS_APPROVED, saleOrder.getApprovalStatus()))
        {
            throw new ServiceException("只有已审核销售订单才能生成收款单");
        }
        financeSyncSupport.syncReceivableBillBySaleOrder(saleOrder.getOrderId(), receiptOrder.getUpdateBy());
        PetArBill arBill = getOpenArBill(saleOrder.getOrderId());
        BigDecimal balanceAmount = normalizeAmount(arBill.getBalanceAmount());
        if (receiptOrder.getAmount() == null)
        {
            receiptOrder.setAmount(balanceAmount);
        }
        if (normalizeAmount(receiptOrder.getAmount()).compareTo(BigDecimal.ZERO) <= 0)
        {
            throw new ServiceException("收款金额必须大于0");
        }
        if (normalizeAmount(receiptOrder.getAmount()).compareTo(balanceAmount) > 0)
        {
            throw new ServiceException("收款金额不能大于应收余额");
        }
        if (receiptOrder.getReceiptDate() == null)
        {
            receiptOrder.setReceiptDate(DateUtils.getNowDate());
        }
        if (StringUtils.isEmpty(receiptOrder.getPayMethod()))
        {
            receiptOrder.setPayMethod(PAY_METHOD_BANK);
        }
        receiptOrder.setSourceNo(saleOrder.getOrderNo());
        receiptOrder.setCustomerId(saleOrder.getCustomerId());
        receiptOrder.setCustomerName(saleOrder.getCustomerName());
        receiptOrder.setSalespersonId(saleOrder.getSalespersonId());
        receiptOrder.setSalespersonName(saleOrder.getSalespersonName());
        receiptOrder.setAmount(normalizeAmount(receiptOrder.getAmount()));
    }

    private PetArBill getOpenArBill(Long sourceId)
    {
        PetArBill arBill = arBillMapper.selectPetArBillBySource(SOURCE_TYPE_SALE_ORDER, sourceId);
        if (StringUtils.isNull(arBill) || normalizeAmount(arBill.getBalanceAmount()).compareTo(BigDecimal.ZERO) <= 0)
        {
            throw new ServiceException("当前销售订单没有可核销的应收余额");
        }
        return arBill;
    }

    private PetReceiptOrder getRequiredReceiptOrder(Long receiptId)
    {
        PetReceiptOrder receiptOrder = receiptOrderMapper.selectPetReceiptOrderById(receiptId);
        if (StringUtils.isNull(receiptOrder))
        {
            throw new ServiceException("收款单不存在");
        }
        return receiptOrder;
    }

    private void assertDraft(PetReceiptOrder receiptOrder)
    {
        if (!StringUtils.equals(STATUS_DRAFT, receiptOrder.getStatus()))
        {
            throw new ServiceException("当前收款单状态不允许修改、删除或核销");
        }
    }

    private BigDecimal normalizeAmount(BigDecimal value)
    {
        return value == null ? BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP) : value.setScale(2, RoundingMode.HALF_UP);
    }

    private String generateReceiptNo()
    {
        return "RC" + DateUtils.dateTimeNow("yyyyMMddHHmmss") + IdUtils.fastSimpleUUID().substring(0, 4).toUpperCase();
    }
}
