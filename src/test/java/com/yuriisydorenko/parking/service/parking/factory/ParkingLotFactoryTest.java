package com.yuriisydorenko.parking.service.parking.factory;

import com.yuriisydorenko.parking.model.constant.ParkingSlotStatus;
import com.yuriisydorenko.parking.model.constant.ParkingSlotType;
import com.yuriisydorenko.parking.model.dto.ParkingLevel;
import com.yuriisydorenko.parking.model.dto.ParkingSlot;
import com.yuriisydorenko.parking.model.entity.ParkingLevelEntity;
import com.yuriisydorenko.parking.model.entity.ParkingLotEntity;
import com.yuriisydorenko.parking.model.entity.ParkingSlotEntity;
import com.yuriisydorenko.parking.model.request.CreateParkingLotRequest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ParkingLotFactoryTest {

    private static final String TEST_LOT_NAME = "Test Lot";
    private static final String TEST_SLOT_NUMBER = "A1";
    private static final Integer TEST_LEVEL_NUMBER = 3;

    private final ParkingLotFactory parkingLotFactory = new ParkingLotFactory();

    @Test
    void createParkingLotEntity_shouldSuccessfullyCreateParkingLotEntity() {
        ParkingLotEntity parkingLot = parkingLotFactory.createParkingLotEntity(createRequest());

        ParkingLotEntity expectedParkingLotEntity = createExpectedParkingLotEntity();
        assertThat(parkingLot).satisfies(actualLot -> {
            assertThat(actualLot.getId()).isEqualTo(expectedParkingLotEntity.getId());
            assertThat(actualLot.getName()).isEqualTo(expectedParkingLotEntity.getName());
            assertThat(actualLot.getLevels()).hasSize(expectedParkingLotEntity.getLevels().size());

            ParkingLevelEntity actualLevel = actualLot.getLevels().getFirst();
            ParkingLevelEntity expectedLevel = expectedParkingLotEntity.getLevels().getFirst();
            assertThat(actualLevel.getLevelNumber()).isEqualTo(expectedLevel.getLevelNumber());
            assertThat(actualLevel.getSlots()).hasSize(expectedLevel.getSlots().size());

            ParkingSlotEntity actualSlot = actualLevel.getSlots().getFirst();
            ParkingSlotEntity expectedSlot = expectedLevel.getSlots().getFirst();
            assertThat(actualSlot.getSlotNumber()).isEqualTo(expectedSlot.getSlotNumber());
            assertThat(actualSlot.getType()).isEqualTo(expectedSlot.getType());
            assertThat(actualSlot.getStatus()).isEqualTo(expectedSlot.getStatus());
        });
    }

    private CreateParkingLotRequest createRequest() {
        CreateParkingLotRequest request = new CreateParkingLotRequest();

        request.setName(TEST_LOT_NAME);

        ParkingSlot parkingSlot = new ParkingSlot();
        parkingSlot.setNumber(TEST_SLOT_NUMBER);
        parkingSlot.setParkingSlotType(ParkingSlotType.COMPACT);

        ParkingLevel parkingLevel = new ParkingLevel();
        parkingLevel.setNumber(TEST_LEVEL_NUMBER);
        parkingLevel.setSlots(List.of(parkingSlot));

        request.setLevels(List.of(parkingLevel));

        return request;
    }

    private ParkingLotEntity createExpectedParkingLotEntity() {
        ParkingLotEntity parkingLotEntity = new ParkingLotEntity();
        parkingLotEntity.setName(TEST_LOT_NAME);

        ParkingLevelEntity parkingLevelEntity = new ParkingLevelEntity();
        parkingLevelEntity.setLevelNumber(TEST_LEVEL_NUMBER);
        parkingLevelEntity.setParkingLot(new ParkingLotEntity());

        ParkingSlotEntity parkingSlotEntity = new ParkingSlotEntity();
        parkingSlotEntity.setSlotNumber(TEST_SLOT_NUMBER);
        parkingSlotEntity.setType(ParkingSlotType.COMPACT);
        parkingSlotEntity.setStatus(ParkingSlotStatus.AVAILABLE);
        parkingSlotEntity.setParkingLevel(parkingLevelEntity);

        parkingLevelEntity.setSlots(List.of(parkingSlotEntity));
        parkingLevelEntity.setParkingLot(parkingLotEntity);

        parkingLotEntity.setLevels(List.of(parkingLevelEntity));

        return parkingLotEntity;
    }

}
