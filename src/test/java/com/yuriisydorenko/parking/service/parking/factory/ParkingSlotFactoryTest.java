package com.yuriisydorenko.parking.service.parking.factory;

import com.yuriisydorenko.parking.model.constant.ParkingSlotStatus;
import com.yuriisydorenko.parking.model.constant.ParkingSlotType;
import com.yuriisydorenko.parking.model.dto.ParkingLevel;
import com.yuriisydorenko.parking.model.dto.ParkingSlot;
import com.yuriisydorenko.parking.model.entity.ParkingLevelEntity;
import com.yuriisydorenko.parking.model.entity.ParkingLotEntity;
import com.yuriisydorenko.parking.model.entity.ParkingSlotEntity;
import com.yuriisydorenko.parking.model.request.CreateParkingSlotRequest;
import com.yuriisydorenko.parking.repository.ParkingLevelRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ParkingSlotFactoryTest {

    private static final Long TEST_LOT_ID = 1L;
    private static final String TEST_LOT_NAME = "Test Lot";
    private static final Long TEST_LEVEL_ID = 2L;
    private static final Integer TEST_LEVEL_NUMBER = 3;
    private static final String TEST_SLOT_NUMBER = "A1";

    @Mock
    private ParkingLevelRepository parkingLevelRepository;

    @InjectMocks
    private ParkingSlotFactory parkingSlotFactory;

    @Test
    void createParkingSlot_shouldSuccessfullyCreateParkingSlotEntity() {
        when(parkingLevelRepository.findById(TEST_LEVEL_ID)).thenReturn(Optional.of(createParkingLevelEntity()));

        ParkingSlotEntity parkingSlot = parkingSlotFactory.createParkingSlot(createRequest());

        ParkingSlotEntity expectedParkingSlotEntity = createExpectedParkingSlotEntity();
        assertThat(parkingSlot).satisfies(actualSlot -> {
            assertThat(actualSlot.getSlotNumber()).isEqualTo(expectedParkingSlotEntity.getSlotNumber());
            assertThat(actualSlot.getType()).isEqualTo(expectedParkingSlotEntity.getType());
            assertThat(actualSlot.getStatus()).isEqualTo(expectedParkingSlotEntity.getStatus());

            ParkingLevelEntity actualLevel = actualSlot.getParkingLevel();
            ParkingLevelEntity expectedLevel = expectedParkingSlotEntity.getParkingLevel();
            assertThat(actualLevel.getLevelNumber()).isEqualTo(expectedLevel.getLevelNumber());
            assertThat(actualLevel.getSlots()).hasSize(expectedLevel.getSlots().size());

            ParkingLotEntity actualLot = actualSlot.getParkingLevel().getParkingLot();
            ParkingLotEntity expectedLot = expectedParkingSlotEntity.getParkingLevel().getParkingLot();
            assertThat(actualLot.getId()).isEqualTo(expectedLot.getId());
            assertThat(actualLot.getName()).isEqualTo(expectedLot.getName());
            assertThat(actualLot.getLevels()).hasSize(expectedLot.getLevels().size());

            assertThat(actualSlot.getVehicle()).isNull();
        });
    }

    @Test
    void createParkingSlot_shouldThrowIllegalArgumentException_whenParkingLevelIsNotFound() {
        CreateParkingSlotRequest request = createRequest();

        when(parkingLevelRepository.findById(TEST_LEVEL_ID)).thenReturn(Optional.empty());

        IllegalArgumentException illegalArgumentException = assertThrows(
                IllegalArgumentException.class, () -> parkingSlotFactory.createParkingSlot(request)
        );

        assertThat(illegalArgumentException.getMessage()).isEqualTo("No parking level with id 2");
    }

    private CreateParkingSlotRequest createRequest() {
        CreateParkingSlotRequest request = new CreateParkingSlotRequest();

        request.setLevelId(TEST_LEVEL_ID);

        ParkingSlot parkingSlot = new ParkingSlot();
        parkingSlot.setNumber(TEST_SLOT_NUMBER);
        parkingSlot.setParkingSlotType(ParkingSlotType.COMPACT);

        ParkingLevel parkingLevel = new ParkingLevel();
        parkingLevel.setNumber(TEST_LEVEL_NUMBER);
        parkingLevel.setSlots(List.of(parkingSlot));

        request.setSlot(parkingSlot);

        return request;
    }

    private ParkingSlotEntity createExpectedParkingSlotEntity() {
        ParkingSlotEntity parkingSlotEntity = new ParkingSlotEntity();

        parkingSlotEntity.setSlotNumber(TEST_SLOT_NUMBER);
        parkingSlotEntity.setType(ParkingSlotType.COMPACT);
        parkingSlotEntity.setStatus(ParkingSlotStatus.AVAILABLE);
        parkingSlotEntity.setParkingLevel(createParkingLevelEntity());

        return parkingSlotEntity;
    }

    private ParkingLevelEntity createParkingLevelEntity() {
        ParkingLevelEntity parkingLevelEntity = new ParkingLevelEntity();
        parkingLevelEntity.setLevelNumber(TEST_LEVEL_NUMBER);
        parkingLevelEntity.setParkingLot(new ParkingLotEntity());

        ParkingSlotEntity parkingSlotEntity = new ParkingSlotEntity();
        parkingSlotEntity.setSlotNumber(TEST_SLOT_NUMBER);
        parkingSlotEntity.setType(ParkingSlotType.COMPACT);
        parkingSlotEntity.setStatus(ParkingSlotStatus.AVAILABLE);
        parkingSlotEntity.setParkingLevel(parkingLevelEntity);
        parkingLevelEntity.setSlots(List.of(parkingSlotEntity));

        ParkingLotEntity parkingLotEntity = new ParkingLotEntity();
        parkingLotEntity.setId(TEST_LOT_ID);
        parkingLotEntity.setName(TEST_LOT_NAME);
        parkingLevelEntity.setParkingLot(parkingLotEntity);

        return parkingLevelEntity;
    }

}
