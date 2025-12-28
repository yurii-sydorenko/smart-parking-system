package com.yuriisydorenko.parking.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.yuriisydorenko.parking.model.dto.ParkingSlot;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CreateParkingSlotRequest {

    @JsonProperty
    private Long levelId;

    @JsonProperty
    private ParkingSlot slot;

}
