package com.yuriisydorenko.parking.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class ParkingLevel {

    @JsonProperty
    private Integer number;

    @JsonProperty
    private List<ParkingSlot> slots;

}
