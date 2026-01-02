package com.yuriisydorenko.parking.service.fee.strategy;

import com.yuriisydorenko.parking.config.FeeConfig;
import com.yuriisydorenko.parking.model.dto.FeeContext;
import com.yuriisydorenko.parking.model.constant.FeeType;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@RequiredArgsConstructor
public abstract class FeeStrategy {

    protected static final Integer CENTS_PART = 2;

    @Getter
    protected final FeeType feeType;
    protected final FeeConfig feeConfig;

    public abstract BigDecimal calculate(FeeContext feeContext);

}
