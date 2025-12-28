package com.yuriisydorenko.parking.service.parking;

import com.yuriisydorenko.parking.model.constant.ParkingSlotStatus;
import com.yuriisydorenko.parking.model.constant.ParkingSlotType;
import com.yuriisydorenko.parking.model.constant.VehicleType;
import com.yuriisydorenko.parking.model.entity.ParkingSlotEntity;
import com.yuriisydorenko.parking.model.entity.VehicleEntity;
import com.yuriisydorenko.parking.model.request.CreateParkingSlotRequest;
import com.yuriisydorenko.parking.model.request.UpdateParkingSlotRequest;
import com.yuriisydorenko.parking.model.response.CreateParkingSlotResponse;
import com.yuriisydorenko.parking.repository.ParkingSlotRepository;
import com.yuriisydorenko.parking.service.parking.factory.ParkingSlotFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DefaultParkingSlotServiceTest {

    private static final Long TEST_LOT_ID = 1L;
    private static final Long TEST_SLOT_ID = 4L;

    @Mock
    private ParkingSlotFactory parkingSlotFactory;
    @Mock
    private ParkingSlotRepository parkingSlotRepository;

    @InjectMocks
    private DefaultParkingSlotService defaultParkingSlotService;

    @Test
    void createParkingSlot_shouldSaveEntity() {
        ParkingSlotEntity toSave = mock(ParkingSlotEntity.class);

        when(parkingSlotFactory.createParkingSlot(createRequest())).thenReturn(toSave);
        when(parkingSlotRepository.save(toSave)).thenReturn(createdParkingSlotEntity());

        CreateParkingSlotResponse parkingSlot = defaultParkingSlotService.createParkingSlot(createRequest());

        assertThat(parkingSlot).isEqualTo(new CreateParkingSlotResponse(TEST_SLOT_ID));
    }

    private CreateParkingSlotRequest createRequest() {
        return new CreateParkingSlotRequest();
    }

    private ParkingSlotEntity createdParkingSlotEntity() {
        ParkingSlotEntity parkingSlotEntity = new ParkingSlotEntity();

        parkingSlotEntity.setId(TEST_SLOT_ID);

        return parkingSlotEntity;
    }

    @Test
    void findAvailableParkingSlot_shouldReturnAvailableAndCompatibleSlot() {
        ParkingSlotEntity expectedSlot = new ParkingSlotEntity();
        expectedSlot.setType(ParkingSlotType.COMPACT);
        expectedSlot.setStatus(ParkingSlotStatus.AVAILABLE);

        when(parkingSlotRepository.findFirstByParkingLevel_ParkingLot_IdAndTypeInAndStatus(
                TEST_LOT_ID, VehicleType.CAR.getCompatibleSlotTypes(), ParkingSlotStatus.AVAILABLE)
        ).thenReturn(Optional.of(expectedSlot));

        ParkingSlotEntity parkingSlot = defaultParkingSlotService.findAvailableParkingSlot(TEST_LOT_ID, VehicleType.CAR);

        assertThat(parkingSlot).isEqualTo(expectedSlot);
    }

    @Test
    void findAvailableParkingSlot_shouldThrowIllegalArgumentException_whenThereIsNoAvailableAndCompatibleSlot() {
        when(parkingSlotRepository.findFirstByParkingLevel_ParkingLot_IdAndTypeInAndStatus(
                TEST_LOT_ID, VehicleType.CAR.getCompatibleSlotTypes(), ParkingSlotStatus.AVAILABLE)
        ).thenReturn(Optional.empty());

        IllegalArgumentException illegalArgumentException = assertThrows(
                IllegalArgumentException.class, () -> defaultParkingSlotService.findAvailableParkingSlot(TEST_LOT_ID, VehicleType.CAR)
        );

        assertThat(illegalArgumentException.getMessage()).isEqualTo("No available parking slot");
    }

    @Test
    void findAllOccupiedParkingSlots_shouldCallFindAllByVehicleIsNotNull() {
        ParkingSlotEntity expectedSlot = new ParkingSlotEntity();
        expectedSlot.setVehicle(new VehicleEntity());

        when(parkingSlotRepository.findAllByVehicleIsNotNull()).thenReturn(List.of(expectedSlot));

        List<ParkingSlotEntity> allOccupiedParkingSlots = defaultParkingSlotService.findAllOccupiedParkingSlots();

        assertThat(allOccupiedParkingSlots).contains(expectedSlot);
    }

    @Test
    void occupyParkingSlot_shouldSaveParkingSlotEntityWithProvidedVehicleAndOccupiedStatus() {
        VehicleEntity vehicleEntity = new VehicleEntity();
        ParkingSlotEntity parkingSlot = new ParkingSlotEntity();

        defaultParkingSlotService.occupyParkingSlot(parkingSlot, vehicleEntity);

        parkingSlot.setVehicle(vehicleEntity);
        parkingSlot.setStatus(ParkingSlotStatus.OCCUPIED);

        verify(parkingSlotRepository).save(parkingSlot);
    }

    @Test
    void freeParkingSlot_shouldSaveParkingSlotEntityWithNullVehicleAndAvailableStatus() {
        VehicleEntity vehicleEntity = new VehicleEntity();
        ParkingSlotEntity parkingSlot = new ParkingSlotEntity();
        parkingSlot.setVehicle(vehicleEntity);
        parkingSlot.setStatus(ParkingSlotStatus.OCCUPIED);

        defaultParkingSlotService.freeParkingSlot(parkingSlot);

        parkingSlot.setVehicle(null);
        parkingSlot.setStatus(ParkingSlotStatus.AVAILABLE);

        verify(parkingSlotRepository).save(parkingSlot);
    }

    @Test
    void updateParkingSlot_shouldUpdateStatusOfExistingEntity() {
        ParkingSlotEntity existingSlot = new ParkingSlotEntity();
        existingSlot.setStatus(ParkingSlotStatus.AVAILABLE);

        when(parkingSlotRepository.findById(TEST_SLOT_ID)).thenReturn(Optional.of(existingSlot));

        defaultParkingSlotService.updateParkingSlot(TEST_SLOT_ID, new UpdateParkingSlotRequest(ParkingSlotStatus.UNDER_MAINTENANCE));

        existingSlot.setStatus(ParkingSlotStatus.UNDER_MAINTENANCE);

        verify(parkingSlotRepository).save(existingSlot);
    }

    @Test
    void deleteParkingSlot_shouldDeleteEntityById() {
        defaultParkingSlotService.deleteParkingSlot(TEST_SLOT_ID);

        verify(parkingSlotRepository).deleteById(TEST_SLOT_ID);
    }

}
