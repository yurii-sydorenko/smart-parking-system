package com.yuriisydorenko.parking.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateParkingLotResponse {

    @JsonProperty
    private Long lotId;

}
