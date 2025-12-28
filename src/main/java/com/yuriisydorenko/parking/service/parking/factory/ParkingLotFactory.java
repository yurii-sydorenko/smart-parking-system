package com.yuriisydorenko.parking.service.parking.factory;

import com.yuriisydorenko.parking.model.request.CreateParkingLotRequest;
import com.yuriisydorenko.parking.model.dto.ParkingLevel;
import com.yuriisydorenko.parking.model.dto.ParkingSlot;
import com.yuriisydorenko.parking.model.entity.ParkingLevelEntity;
import com.yuriisydorenko.parking.model.entity.ParkingLotEntity;
import com.yuriisydorenko.parking.model.entity.ParkingSlotEntity;
import com.yuriisydorenko.parking.model.constant.ParkingSlotStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ParkingLotFactory {

    public ParkingLotEntity createParkingLotEntity(CreateParkingLotRequest request) {
        ParkingLotEntity parkingLotEntity = new ParkingLotEntity();

        parkingLotEntity.setName(request.getName());
        parkingLotEntity.setLevels(createParkingLevelEntities(request.getLevels(), parkingLotEntity));

        return parkingLotEntity;
    }

    private List<ParkingLevelEntity> createParkingLevelEntities(List<ParkingLevel> levels,
                                                                ParkingLotEntity parkingLotEntity) {
        return levels.stream()
                .map(levelDto -> createParkingLevelEntity(levelDto, parkingLotEntity))
                .toList();
    }

    private ParkingLevelEntity createParkingLevelEntity(ParkingLevel level,
                                                        ParkingLotEntity parkingLotEntity) {
        ParkingLevelEntity parkingLevelEntity = new ParkingLevelEntity();

        parkingLevelEntity.setLevelNumber(level.getNumber());
        parkingLevelEntity.setParkingLot(parkingLotEntity);
        parkingLevelEntity.setSlots(createParkingSlotEntities(level.getSlots(), parkingLevelEntity));

        return parkingLevelEntity;
    }

    private List<ParkingSlotEntity> createParkingSlotEntities(List<ParkingSlot> slots,
                                                              ParkingLevelEntity parkingLevelEntity) {
        return slots.stream()
                .map(slotDto -> createParkingSlotEntity(slotDto, parkingLevelEntity))
                .toList();
    }

    private ParkingSlotEntity createParkingSlotEntity(ParkingSlot slot,
                                                      ParkingLevelEntity parkingLevelEntity) {
        ParkingSlotEntity parkingSlotEntity = new ParkingSlotEntity();

        parkingSlotEntity.setSlotNumber(slot.getNumber());
        parkingSlotEntity.setType(slot.getParkingSlotType());
        parkingSlotEntity.setStatus(ParkingSlotStatus.AVAILABLE);
        parkingSlotEntity.setParkingLevel(parkingLevelEntity);

        return parkingSlotEntity;
    }

}
