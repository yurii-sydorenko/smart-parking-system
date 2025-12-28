package com.yuriisydorenko.parking.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.yuriisydorenko.parking.model.constant.ParkingSlotType;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ParkingSlot {

    @JsonProperty
    private String number;

    @JsonProperty
    private ParkingSlotType parkingSlotType;

}
