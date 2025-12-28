package com.yuriisydorenko.parking.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.yuriisydorenko.parking.model.dto.ParkingLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CreateParkingLevelRequest {

    @JsonProperty
    private Long lotId;

    @JsonProperty
    private ParkingLevel level;

}
