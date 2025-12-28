package com.yuriisydorenko.parking.model.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Getter
@RequiredArgsConstructor
public enum VehicleType {

    CAR(List.of(ParkingSlotType.COMPACT, ParkingSlotType.LARGE, ParkingSlotType.HANDICAPPED)),
    MOTORCYCLE(List.of(ParkingSlotType.MOTORCYCLE, ParkingSlotType.COMPACT, ParkingSlotType.LARGE)),
    TRUCK(List.of(ParkingSlotType.LARGE));

    private final List<ParkingSlotType> compatibleSlotTypes;

}
