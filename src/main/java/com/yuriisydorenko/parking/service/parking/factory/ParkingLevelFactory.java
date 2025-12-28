package com.yuriisydorenko.parking.service.parking.factory;

import com.yuriisydorenko.parking.model.request.CreateParkingLevelRequest;
import com.yuriisydorenko.parking.model.dto.ParkingSlot;
import com.yuriisydorenko.parking.model.entity.ParkingLevelEntity;
import com.yuriisydorenko.parking.model.entity.ParkingLotEntity;
import com.yuriisydorenko.parking.model.entity.ParkingSlotEntity;
import com.yuriisydorenko.parking.model.constant.ParkingSlotStatus;
import com.yuriisydorenko.parking.repository.ParkingLotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ParkingLevelFactory {

    private final ParkingLotRepository parkingLotRepository;

    public ParkingLevelEntity createParkingLevel(CreateParkingLevelRequest request) {
        ParkingLotEntity parkingLotEntity = getParkingLotEntity(request);

        ParkingLevelEntity parkingLevelEntity = new ParkingLevelEntity();

        parkingLevelEntity.setParkingLot(parkingLotEntity);
        parkingLevelEntity.setLevelNumber(request.getLevel().getNumber());
        parkingLevelEntity.setSlots(createParkingSlotEntities(request.getLevel().getSlots(), parkingLevelEntity));

        return parkingLevelEntity;
    }

    private ParkingLotEntity getParkingLotEntity(CreateParkingLevelRequest request) {
        return parkingLotRepository.findById(request.getLotId())
                .orElseThrow(() -> new IllegalArgumentException("No parking lot with id " + request.getLotId()));
    }

    private List<ParkingSlotEntity> createParkingSlotEntities(List<ParkingSlot> slots,
                                                              ParkingLevelEntity parkingLevelEntity) {
        return slots.stream()
                .map(slotDto -> createParkingSlotEntity(slotDto, parkingLevelEntity))
                .toList();
    }

    private ParkingSlotEntity createParkingSlotEntity(ParkingSlot slot, ParkingLevelEntity parkingLevelEntity) {
        ParkingSlotEntity parkingSlotEntity = new ParkingSlotEntity();

        parkingSlotEntity.setSlotNumber(slot.getNumber());
        parkingSlotEntity.setType(slot.getParkingSlotType());
        parkingSlotEntity.setStatus(ParkingSlotStatus.AVAILABLE);
        parkingSlotEntity.setParkingLevel(parkingLevelEntity);

        return parkingSlotEntity;
    }

}

