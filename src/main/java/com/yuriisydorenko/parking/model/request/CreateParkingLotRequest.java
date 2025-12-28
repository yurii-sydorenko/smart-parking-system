package com.yuriisydorenko.parking.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.yuriisydorenko.parking.model.dto.ParkingLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class CreateParkingLotRequest {

    @JsonProperty
    private String name;

    @JsonProperty
    private List<ParkingLevel> levels;

}
