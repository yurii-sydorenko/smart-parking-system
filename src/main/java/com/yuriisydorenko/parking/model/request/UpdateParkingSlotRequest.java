package com.yuriisydorenko.parking.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.yuriisydorenko.parking.model.constant.ParkingSlotStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateParkingSlotRequest {

    @JsonProperty
    private ParkingSlotStatus status;

}
