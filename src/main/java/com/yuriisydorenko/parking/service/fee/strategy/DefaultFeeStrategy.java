package com.yuriisydorenko.parking.service.fee.strategy;

import com.yuriisydorenko.parking.config.FeeConfig;
import com.yuriisydorenko.parking.model.dto.FeeContext;
import com.yuriisydorenko.parking.model.constant.FeeType;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class DefaultFeeStrategy extends FeeStrategy {

    public DefaultFeeStrategy(FeeConfig feeConfig) {
        super(FeeType.DEFAULT, feeConfig);
    }

    @Override
    public BigDecimal calculate(FeeContext feeContext) {
        BigDecimal baseRate = feeConfig.getBaseRate(feeContext.getVehicleType());
        return baseRate.multiply(BigDecimal.valueOf(feeContext.getTotalTimeInSeconds()));
    }

}
