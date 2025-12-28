package com.yuriisydorenko.parking.model.dto;

import com.yuriisydorenko.parking.model.constant.FeeType;
import com.yuriisydorenko.parking.model.constant.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FeeContext {

    private Long totalTimeInSeconds;
    private FeeType feeType;
    private VehicleType vehicleType;

}
