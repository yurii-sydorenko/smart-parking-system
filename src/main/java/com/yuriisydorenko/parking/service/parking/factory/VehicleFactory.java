package com.yuriisydorenko.parking.service.parking.factory;

import com.yuriisydorenko.parking.model.constant.FeeType;
import com.yuriisydorenko.parking.model.entity.VehicleEntity;
import com.yuriisydorenko.parking.model.request.CheckInRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class VehicleFactory {

    public VehicleEntity createVehicle(CheckInRequest request) {
        VehicleEntity vehicle = new VehicleEntity();

        vehicle.setLicensePlate(request.getLicensePlate());
        vehicle.setVehicleType(request.getVehicleType());
        vehicle.setFeeType(Optional.ofNullable(request.getFeeType()).orElse(FeeType.DEFAULT));
        vehicle.setEntryTimestamp(Instant.now());

        return vehicle;
    }

}
