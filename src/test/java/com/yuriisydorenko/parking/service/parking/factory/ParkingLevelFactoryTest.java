package com.yuriisydorenko.parking.service.parking.factory;

import com.yuriisydorenko.parking.model.constant.ParkingSlotStatus;
import com.yuriisydorenko.parking.model.constant.ParkingSlotType;
import com.yuriisydorenko.parking.model.dto.ParkingLevel;
import com.yuriisydorenko.parking.model.dto.ParkingSlot;
import com.yuriisydorenko.parking.model.entity.ParkingLevelEntity;
import com.yuriisydorenko.parking.model.entity.ParkingLotEntity;
import com.yuriisydorenko.parking.model.entity.ParkingSlotEntity;
import com.yuriisydorenko.parking.model.request.CreateParkingLevelRequest;
import com.yuriisydorenko.parking.repository.ParkingLotRepository;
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
class ParkingLevelFactoryTest {

    private static final Long TEST_LOT_ID = 1L;
    private static final String TEST_LOT_NAME = "Test Lot";
    private static final Integer TEST_LEVEL_NUMBER = 3;
    private static final String TEST_SLOT_NUMBER = "A1";

    @Mock
    private ParkingLotRepository parkingLotRepository;

    @InjectMocks
    private ParkingLevelFactory parkingLevelFactory;

    @Test
    void createParkingLevel_shouldSuccessfullyCreateParkingLevelEntity() {
        when(parkingLotRepository.findById(TEST_LOT_ID)).thenReturn(Optional.of(createParkingLotEntity()));

        ParkingLevelEntity parkingLevel = parkingLevelFactory.createParkingLevel(createRequest());

        ParkingLevelEntity expectedParkingLevelEntity = createExpectedParkingLevelEntity();
        assertThat(parkingLevel).satisfies(actualLevel -> {
            assertThat(actualLevel.getLevelNumber()).isEqualTo(expectedParkingLevelEntity.getLevelNumber());
            assertThat(actualLevel.getSlots()).hasSize(expectedParkingLevelEntity.getSlots().size());

            ParkingSlotEntity actualSlot = actualLevel.getSlots().getFirst();
            ParkingSlotEntity expectedSlot = expectedParkingLevelEntity.getSlots().getFirst();
            assertThat(actualSlot.getSlotNumber()).isEqualTo(expectedSlot.getSlotNumber());
            assertThat(actualSlot.getType()).isEqualTo(expectedSlot.getType());
            assertThat(actualSlot.getStatus()).isEqualTo(expectedSlot.getStatus());

            ParkingLotEntity actualLot = actualLevel.getParkingLot();
            ParkingLotEntity expectedLot = expectedParkingLevelEntity.getParkingLot();
            assertThat(actualLot.getId()).isEqualTo(expectedLot.getId());
            assertThat(actualLot.getName()).isEqualTo(expectedLot.getName());
            assertThat(actualLot.getLevels()).hasSize(expectedLot.getLevels().size());
        });
    }

    @Test
    void createParkingLevel_shouldThrowIllegalArgumentException_whenParkingLotIsNotFound() {
        CreateParkingLevelRequest request = createRequest();

        when(parkingLotRepository.findById(TEST_LOT_ID)).thenReturn(Optional.empty());

        IllegalArgumentException illegalArgumentException = assertThrows(
                IllegalArgumentException.class, () -> parkingLevelFactory.createParkingLevel(request)
        );

        assertThat(illegalArgumentException.getMessage()).isEqualTo("No parking lot with id 1");
    }

    private CreateParkingLevelRequest createRequest() {
        CreateParkingLevelRequest request = new CreateParkingLevelRequest();

        request.setLotId(TEST_LOT_ID);

        ParkingSlot parkingSlot = new ParkingSlot();
        parkingSlot.setNumber(TEST_SLOT_NUMBER);
        parkingSlot.setParkingSlotType(ParkingSlotType.COMPACT);

        ParkingLevel parkingLevel = new ParkingLevel();
        parkingLevel.setNumber(TEST_LEVEL_NUMBER);
        parkingLevel.setSlots(List.of(parkingSlot));

        request.setLevel(parkingLevel);

        return request;
    }

    private ParkingLevelEntity createExpectedParkingLevelEntity() {
        ParkingLevelEntity parkingLevelEntity = new ParkingLevelEntity();
        parkingLevelEntity.setLevelNumber(TEST_LEVEL_NUMBER);
        parkingLevelEntity.setParkingLot(new ParkingLotEntity());

        ParkingSlotEntity parkingSlotEntity = new ParkingSlotEntity();
        parkingSlotEntity.setSlotNumber(TEST_SLOT_NUMBER);
        parkingSlotEntity.setType(ParkingSlotType.COMPACT);
        parkingSlotEntity.setStatus(ParkingSlotStatus.AVAILABLE);
        parkingSlotEntity.setParkingLevel(parkingLevelEntity);

        parkingLevelEntity.setSlots(List.of(parkingSlotEntity));
        parkingLevelEntity.setParkingLot(createParkingLotEntity());

        return parkingLevelEntity;
    }

    private ParkingLotEntity createParkingLotEntity() {
        ParkingLotEntity parkingLotEntity = new ParkingLotEntity();

        parkingLotEntity.setId(TEST_LOT_ID);
        parkingLotEntity.setName(TEST_LOT_NAME);

        return parkingLotEntity;
    }

}
