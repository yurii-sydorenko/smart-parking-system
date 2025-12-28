package com.yuriisydorenko.parking.service.parking.factory;

import com.yuriisydorenko.parking.model.request.CreateParkingSlotRequest;
import com.yuriisydorenko.parking.model.entity.ParkingLevelEntity;
import com.yuriisydorenko.parking.model.entity.ParkingSlotEntity;
import com.yuriisydorenko.parking.model.constant.ParkingSlotStatus;
import com.yuriisydorenko.parking.repository.ParkingLevelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ParkingSlotFactory {

    private final ParkingLevelRepository parkingLevelRepository;

    public ParkingSlotEntity createParkingSlot(CreateParkingSlotRequest request) {
        ParkingLevelEntity parkingLevelEntity = getParkingLevelEntity(request);

        ParkingSlotEntity slotEntity = new ParkingSlotEntity();

        slotEntity.setParkingLevel(parkingLevelEntity);
        slotEntity.setSlotNumber(request.getSlot().getNumber());
        slotEntity.setType(request.getSlot().getParkingSlotType());
        slotEntity.setStatus(ParkingSlotStatus.AVAILABLE);

        return slotEntity;
    }

    private ParkingLevelEntity getParkingLevelEntity(CreateParkingSlotRequest request) {
        return parkingLevelRepository.findById(request.getLevelId())
                .orElseThrow(() -> new IllegalArgumentException("No parking level with id " + request.getLevelId()));
    }

}

