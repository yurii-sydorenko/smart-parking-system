package com.yuriisydorenko.parking.service.fee;

import com.yuriisydorenko.parking.model.constant.FeeType;
import com.yuriisydorenko.parking.model.dto.FeeContext;
import com.yuriisydorenko.parking.service.fee.strategy.FeeStrategy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class FeeCalculator {

    private final Map<FeeType, FeeStrategy> feeCalculatorByFeeType;

    public FeeCalculator(List<FeeStrategy> feeStrategies) {
        this.feeCalculatorByFeeType = feeStrategies.stream()
                .collect(Collectors.toMap(FeeStrategy::getFeeType, Function.identity()));
    }

    public BigDecimal calculate(FeeContext feeContext) {
        return feeCalculatorByFeeType.get(feeContext.getFeeType()).calculate(feeContext);
    }

}
