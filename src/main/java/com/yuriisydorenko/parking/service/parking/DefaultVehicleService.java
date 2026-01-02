package com.yuriisydorenko.parking.service.parking;

import com.yuriisydorenko.parking.model.dto.FeeContext;
import com.yuriisydorenko.parking.model.entity.ParkingSlotEntity;
import com.yuriisydorenko.parking.model.entity.VehicleEntity;
import com.yuriisydorenko.parking.model.request.CheckInRequest;
import com.yuriisydorenko.parking.model.response.CheckInResponse;
import com.yuriisydorenko.parking.model.response.CheckOutResponse;
import com.yuriisydorenko.parking.repository.VehicleRepository;
import com.yuriisydorenko.parking.service.fee.FeeCalculator;
import com.yuriisydorenko.parking.service.parking.factory.VehicleFactory;
import com.yuriisydorenko.parking.util.DurationFormatter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DefaultVehicleService implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final VehicleFactory vehicleFactory;
    private final DefaultParkingSlotService parkingSlotService;
    private final FeeCalculator feeCalculator;

    @Override
    @Transactional
    public CheckInResponse checkIn(CheckInRequest request) {
        ParkingSlotEntity slot = parkingSlotService.findAvailableParkingSlot(request.getLotId(), request.getVehicleType());

        VehicleEntity vehicle = vehicleFactory.createVehicle(request);
        VehicleEntity savedVehicle = vehicleRepository.save(vehicle);

        parkingSlotService.occupyParkingSlot(slot, savedVehicle);

        return mapToCheckInResponse(vehicle, slot);
    }

    @Override
    public List<CheckInResponse> getActiveCheckIns() {
        return parkingSlotService.findAllOccupiedParkingSlots().stream()
                .map(slot -> mapToCheckInResponse(slot.getVehicle(), slot))
                .toList();
    }

    private CheckInResponse mapToCheckInResponse(VehicleEntity vehicle, ParkingSlotEntity slot) {
        return new CheckInResponse(
                vehicle.getLicensePlate(), vehicle.getVehicleType(), vehicle.getEntryTimestamp(),
                slot.getParkingLevel().getLevelNumber(), slot.getSlotNumber()
        );
    }

    @Override
    @Transactional
    public CheckOutResponse checkOut(String licensePlate) {
        VehicleEntity vehicle = vehicleRepository.findById(licensePlate)
                .orElseThrow(() -> new IllegalArgumentException("No vehicle found with license plate " + licensePlate));

        parkingSlotService.freeParkingSlot(vehicle.getParkingSlot());
        vehicleRepository.delete(vehicle);

        Instant exitTimestamp = Instant.now();
        Duration duration = Duration.between(vehicle.getEntryTimestamp(), exitTimestamp);

        FeeContext feeContext = new FeeContext(duration, vehicle.getFeeType(), vehicle.getVehicleType());
        BigDecimal fee = feeCalculator.calculate(feeContext);

        return new CheckOutResponse(vehicle.getEntryTimestamp(), exitTimestamp, DurationFormatter.formatToHMS(duration), fee);
    }

}
