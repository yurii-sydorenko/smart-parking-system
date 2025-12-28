package com.yuriisydorenko.parking.service.fee;

import com.yuriisydorenko.parking.model.constant.FeeType;
import com.yuriisydorenko.parking.model.constant.VehicleType;
import com.yuriisydorenko.parking.model.dto.FeeContext;
import com.yuriisydorenko.parking.service.fee.strategy.DefaultFeeStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FeeCalculatorTest {

    private static final Long TEST_SECONDS = 7L;

    @Mock
    private DefaultFeeStrategy defaultFeeStrategy;

    private FeeCalculator feeCalculator;

    @BeforeEach
    void setUp() {
        when(defaultFeeStrategy.getFeeType()).thenReturn(FeeType.DEFAULT);
        feeCalculator = new FeeCalculator(List.of(defaultFeeStrategy));
    }

    @Test
    void calculate_shouldCallDefaultFeeStrategy_whenFeeTypeIsDefault() {
        FeeContext feeContext = new FeeContext(TEST_SECONDS, FeeType.DEFAULT, VehicleType.CAR);

        feeCalculator.calculate(feeContext);

        verify(defaultFeeStrategy).calculate(feeContext);
    }

}
