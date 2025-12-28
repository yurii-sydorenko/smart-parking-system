package com.yuriisydorenko.parking.service.fee.strategy;

import com.yuriisydorenko.parking.config.FeeConfig;
import com.yuriisydorenko.parking.model.constant.FeeType;
import com.yuriisydorenko.parking.model.constant.VehicleType;
import com.yuriisydorenko.parking.model.dto.FeeContext;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DefaultFeeStrategyTest {

    private static final Long TEST_SECONDS = 7L;
    private static final BigDecimal TEST_CAR_BASE_RATE = BigDecimal.valueOf(11.11);

    @Mock
    private FeeConfig feeConfig;

    @InjectMocks
    private DefaultFeeStrategy defaultFeeStrategy;

    @Test
    void getFeeType_shouldReturnDefault() {
        assertThat(defaultFeeStrategy.getFeeType()).isEqualTo(FeeType.DEFAULT);
    }

    @Test
    void calculate_shouldReturnProperFee() {
        FeeContext feeContext = new FeeContext(TEST_SECONDS, FeeType.DEFAULT, VehicleType.CAR);

        when(feeConfig.getBaseRate(VehicleType.CAR)).thenReturn(TEST_CAR_BASE_RATE);

        BigDecimal fee = defaultFeeStrategy.calculate(feeContext);

        assertThat(fee).isEqualTo(BigDecimal.valueOf(77.77));
    }

}
