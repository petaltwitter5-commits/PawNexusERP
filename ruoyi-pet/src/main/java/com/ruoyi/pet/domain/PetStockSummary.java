package com.ruoyi.pet.domain;

import java.io.Serializable;
import java.math.BigDecimal;

public class PetStockSummary implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long totalSku;

    private Long shortage;

    private Long overflow;

    private BigDecimal stockAmount;

    public Long getTotalSku()
    {
        return totalSku;
    }

    public void setTotalSku(Long totalSku)
    {
        this.totalSku = totalSku;
    }

    public Long getShortage()
    {
        return shortage;
    }

    public void setShortage(Long shortage)
    {
        this.shortage = shortage;
    }

    public Long getOverflow()
    {
        return overflow;
    }

    public void setOverflow(Long overflow)
    {
        this.overflow = overflow;
    }

    public BigDecimal getStockAmount()
    {
        return stockAmount;
    }

    public void setStockAmount(BigDecimal stockAmount)
    {
        this.stockAmount = stockAmount;
    }
}
