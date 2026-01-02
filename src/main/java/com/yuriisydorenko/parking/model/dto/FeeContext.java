package com.yuriisydorenko.parking.model.dto;

import com.yuriisydorenko.parking.model.constant.FeeType;
import com.yuriisydorenko.parking.model.constant.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Duration;

@Data
@AllArgsConstructor
public class FeeContext {

    private Duration duration;
    private FeeType feeType;
    private VehicleType vehicleType;

}
