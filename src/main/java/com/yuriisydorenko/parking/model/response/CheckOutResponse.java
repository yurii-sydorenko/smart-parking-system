package com.yuriisydorenko.parking.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@AllArgsConstructor
public class CheckOutResponse {

    @JsonProperty
    private Instant entryTimestamp;

    @JsonProperty
    private Instant exitTimestamp;

    @JsonProperty
    private String totalDuration;

    @JsonProperty
    private BigDecimal fee;

}
