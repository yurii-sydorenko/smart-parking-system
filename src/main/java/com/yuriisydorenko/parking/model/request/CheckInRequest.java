package com.yuriisydorenko.parking.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.yuriisydorenko.parking.model.constant.FeeType;
import com.yuriisydorenko.parking.model.constant.VehicleType;
import jakarta.annotation.Nullable;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CheckInRequest {

    @JsonProperty
    private Long lotId;

    @JsonProperty
    private String licensePlate;

    @JsonProperty
    private VehicleType vehicleType;

    @Nullable
    @JsonProperty
    private FeeType feeType;

}
