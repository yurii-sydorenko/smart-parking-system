package com.yuriisydorenko.parking.config;

import com.yuriisydorenko.parking.model.constant.VehicleType;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Setter
@Component
@ConfigurationProperties(prefix = "parking-system.fee")
public class FeeConfig {

    private Map<VehicleType, BigDecimal> baseRateByVehicleType;

    public BigDecimal getBaseRate(VehicleType vehicleType) {
        return baseRateByVehicleType.get(vehicleType);
    }

}
