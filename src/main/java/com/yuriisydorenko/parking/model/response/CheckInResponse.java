package com.yuriisydorenko.parking.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.yuriisydorenko.parking.model.constant.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
public class CheckInResponse {

    @JsonProperty
    private String licensePlate;

    @JsonProperty
    private VehicleType vehicleType;

    @JsonProperty
    private Instant entryTimestamp;

    @JsonProperty
    private Integer levelNumber;

    @JsonProperty
    private String slotNumber;

}
