package com.yuriisydorenko.parking.service.fee.strategy;

import com.yuriisydorenko.parking.config.FeeConfig;
import com.yuriisydorenko.parking.model.constant.FeeType;
import com.yuriisydorenko.parking.model.dto.FeeContext;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;

@Service
public class DefaultFeeStrategy extends FeeStrategy {

    public DefaultFeeStrategy(FeeConfig feeConfig) {
        super(FeeType.DEFAULT, feeConfig);
    }

    @Override
    public BigDecimal calculate(FeeContext feeContext) {
        BigDecimal baseRate = feeConfig.getBaseRate(feeContext.getVehicleType());
        return baseRate.multiply(getHoursToBill(feeContext)).setScale(CENTS_PART, RoundingMode.CEILING);
    }

    private BigDecimal getHoursToBill(FeeContext feeContext) {
        return getHoursFromDuration(feeContext.getDuration()).max(BigDecimal.ONE);
    }

    private BigDecimal getHoursFromDuration(Duration duration) {
        return BigDecimal.valueOf(duration.toMinutes()).divide(BigDecimal.valueOf(60), 0, RoundingMode.CEILING);
    }

}
