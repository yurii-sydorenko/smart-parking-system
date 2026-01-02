package com.yuriisydorenko.parking.service.parking;

import com.yuriisydorenko.parking.model.constant.FeeType;
import com.yuriisydorenko.parking.model.constant.VehicleType;
import com.yuriisydorenko.parking.model.dto.FeeContext;
import com.yuriisydorenko.parking.model.entity.ParkingLevelEntity;
import com.yuriisydorenko.parking.model.entity.ParkingSlotEntity;
import com.yuriisydorenko.parking.model.entity.VehicleEntity;
import com.yuriisydorenko.parking.model.request.CheckInRequest;
import com.yuriisydorenko.parking.model.response.CheckInResponse;
import com.yuriisydorenko.parking.model.response.CheckOutResponse;
import com.yuriisydorenko.parking.repository.VehicleRepository;
import com.yuriisydorenko.parking.service.fee.FeeCalculator;
import com.yuriisydorenko.parking.service.parking.factory.VehicleFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DefaultVehicleServiceTest {

    private static final Long TEST_LOT_ID = 1L;
    private static final Integer TEST_LEVEL_NUMBER_1 = 1;
    private static final Integer TEST_LEVEL_NUMBER_2 = 2;
    private static final String TEST_SLOT_NUMBER_1 = "A1";
    private static final String TEST_SLOT_NUMBER_2 = "A2";
    private static final String TEST_LICENSE_PLATE_1 = "ABC-123";
    private static final String TEST_LICENSE_PLATE_2 = "XYZ-789";
    private static final Instant TEST_ENTRY_TIMESTAMP_1 = Instant.parse("2025-11-11T11:11:11Z");
    private static final Instant TEST_ENTRY_TIMESTAMP_2 = Instant.parse("2025-12-12T12:12:12Z");
    private static final Instant TEST_EXIT_TIMESTAMP_1 = Instant.parse("2025-11-11T13:45:11Z");
    private static final Duration TEST_DURATION_1 = Duration.ofMinutes(154);
    private static final String TEST_DURATION_1_FORMATTED = "02:34:00";
    private static final BigDecimal TEST_FEE = BigDecimal.valueOf(20.0);

    @Mock
    private VehicleRepository vehicleRepository;
    @Mock
    private VehicleFactory vehicleFactory;
    @Mock
    private DefaultParkingSlotService parkingSlotService;
    @Mock
    private FeeCalculator feeCalculator;

    @InjectMocks
    private DefaultVehicleService defaultVehicleService;

    @Test
    void checkIn_shouldSuccessfullySaveVehicleAndOccupyParkingSlot() {
        CheckInRequest checkInRequest = createCheckInRequest();

        ParkingSlotEntity parkingSlotEntity = createParkingSlotEntity();
        VehicleEntity vehicleEntity = createVehicleEntity();

        when(parkingSlotService.findAvailableParkingSlot(TEST_LOT_ID, VehicleType.TRUCK)).thenReturn(parkingSlotEntity);
        when(vehicleFactory.createVehicle(checkInRequest)).thenReturn(vehicleEntity);
        when(vehicleRepository.save(vehicleEntity)).thenReturn(vehicleEntity);

        CheckInResponse checkInResponse = defaultVehicleService.checkIn(checkInRequest);

        verify(parkingSlotService).occupyParkingSlot(parkingSlotEntity, vehicleEntity);

        assertThat(checkInResponse).isEqualTo(createCheckInResponse());
    }

    private CheckInRequest createCheckInRequest() {
        CheckInRequest request = new CheckInRequest();

        request.setLotId(TEST_LOT_ID);
        request.setLicensePlate(TEST_LICENSE_PLATE_1);
        request.setVehicleType(VehicleType.TRUCK);
        request.setFeeType(FeeType.DEFAULT);

        return request;
    }

    private ParkingSlotEntity createParkingSlotEntity() {
        ParkingSlotEntity slot = new ParkingSlotEntity();

        slot.setSlotNumber(TEST_SLOT_NUMBER_1);
        ParkingLevelEntity parkingLevel = new ParkingLevelEntity();
        parkingLevel.setLevelNumber(TEST_LEVEL_NUMBER_1);
        slot.setParkingLevel(parkingLevel);

        return slot;
    }

    private VehicleEntity createVehicleEntity() {
        VehicleEntity vehicle = new VehicleEntity();

        vehicle.setLicensePlate(TEST_LICENSE_PLATE_1);
        vehicle.setVehicleType(VehicleType.TRUCK);
        vehicle.setFeeType(FeeType.DEFAULT);
        vehicle.setEntryTimestamp(TEST_ENTRY_TIMESTAMP_1);

        return vehicle;
    }

    private CheckInResponse createCheckInResponse() {
        return new CheckInResponse(
                TEST_LICENSE_PLATE_1, VehicleType.TRUCK, TEST_ENTRY_TIMESTAMP_1, TEST_LEVEL_NUMBER_1, TEST_SLOT_NUMBER_1
        );
    }

    @Test
    void getActiveCheckIns_shouldSuccessfullyReturnOccupiedParkingSlots() {
        when(parkingSlotService.findAllOccupiedParkingSlots())
                .thenReturn(createOccupiedParkingSlots());

        List<CheckInResponse> activeCheckIns = defaultVehicleService.getActiveCheckIns();

        assertThat(activeCheckIns).isEqualTo(createExpectedActiveCheckIns());
    }

    private List<ParkingSlotEntity> createOccupiedParkingSlots() {
        ParkingSlotEntity slot1 = new ParkingSlotEntity();
        slot1.setSlotNumber(TEST_SLOT_NUMBER_1);
        ParkingLevelEntity parkingLevel1 = new ParkingLevelEntity();
        parkingLevel1.setLevelNumber(TEST_LEVEL_NUMBER_1);
        slot1.setParkingLevel(parkingLevel1);
        VehicleEntity vehicle1 = new VehicleEntity();
        vehicle1.setLicensePlate(TEST_LICENSE_PLATE_1);
        vehicle1.setVehicleType(VehicleType.CAR);
        vehicle1.setEntryTimestamp(TEST_ENTRY_TIMESTAMP_1);
        slot1.setVehicle(vehicle1);

        ParkingSlotEntity slot2 = new ParkingSlotEntity();
        slot2.setSlotNumber(TEST_SLOT_NUMBER_2);
        ParkingLevelEntity parkingLevel2 = new ParkingLevelEntity();
        parkingLevel2.setLevelNumber(TEST_LEVEL_NUMBER_2);
        slot2.setParkingLevel(parkingLevel2);
        VehicleEntity vehicle2 = new VehicleEntity();
        vehicle2.setLicensePlate(TEST_LICENSE_PLATE_2);
        vehicle2.setVehicleType(VehicleType.MOTORCYCLE);
        vehicle2.setEntryTimestamp(TEST_ENTRY_TIMESTAMP_2);
        slot2.setVehicle(vehicle2);

        return List.of(slot1, slot2);
    }

    private List<CheckInResponse> createExpectedActiveCheckIns() {
        CheckInResponse checkIn1 = new CheckInResponse(
                TEST_LICENSE_PLATE_1, VehicleType.CAR, TEST_ENTRY_TIMESTAMP_1, TEST_LEVEL_NUMBER_1, TEST_SLOT_NUMBER_1
        );

        CheckInResponse checkIn2 = new CheckInResponse(
                TEST_LICENSE_PLATE_2, VehicleType.MOTORCYCLE, TEST_ENTRY_TIMESTAMP_2, TEST_LEVEL_NUMBER_2, TEST_SLOT_NUMBER_2
        );

        return List.of(checkIn1, checkIn2);
    }

    @Test
    void checkOut_shouldSuccessfullyReturnCheckOutResponseAndDeleteVehicleAndFreeSlot() {
        try (MockedStatic<Instant> mockedInstant = mockStatic(Instant.class);
             MockedStatic<Duration> mockedDuration = mockStatic(Duration.class)) {
            mockedInstant.when(Instant::now).thenReturn(TEST_EXIT_TIMESTAMP_1);
            mockedDuration.when(() -> Duration.between(TEST_ENTRY_TIMESTAMP_1, TEST_EXIT_TIMESTAMP_1))
                    .thenReturn(TEST_DURATION_1);

            VehicleEntity vehicleEntity = createCheckOutVehicleEntity();

            when(vehicleRepository.findById(TEST_LICENSE_PLATE_1))
                    .thenReturn(Optional.of(vehicleEntity));
            when(feeCalculator.calculate(any(FeeContext.class)))
                    .thenReturn(TEST_FEE);

            CheckOutResponse checkOutResponse = defaultVehicleService.checkOut(TEST_LICENSE_PLATE_1);

            verify(parkingSlotService).freeParkingSlot(vehicleEntity.getParkingSlot());
            verify(vehicleRepository).delete(vehicleEntity);

            assertThat(checkOutResponse).satisfies(actualResponse -> {
                assertThat(actualResponse.getEntryTimestamp()).isEqualTo(vehicleEntity.getEntryTimestamp());
                assertThat(actualResponse.getExitTimestamp()).isNotNull();
                assertThat(actualResponse.getTotalDuration()).isEqualTo(TEST_DURATION_1_FORMATTED);
                assertThat(actualResponse.getFee()).isEqualTo(TEST_FEE);
            });
        }
    }

    private VehicleEntity createCheckOutVehicleEntity() {
        VehicleEntity vehicle = new VehicleEntity();

        vehicle.setLicensePlate(TEST_LICENSE_PLATE_1);
        vehicle.setVehicleType(VehicleType.TRUCK);
        vehicle.setFeeType(FeeType.DEFAULT);
        vehicle.setEntryTimestamp(TEST_ENTRY_TIMESTAMP_1);
        vehicle.setParkingSlot(new ParkingSlotEntity());

        return vehicle;
    }

    @Test
    void checkOut_shouldThrowIllegalArgumentException_whenVehicleIsNotFound() {
        when(vehicleRepository.findById(TEST_LICENSE_PLATE_1))
                .thenReturn(Optional.empty());

        IllegalArgumentException illegalArgumentException = assertThrows(
                IllegalArgumentException.class, () -> defaultVehicleService.checkOut(TEST_LICENSE_PLATE_1)
        );

        assertThat(illegalArgumentException.getMessage()).isEqualTo("No vehicle found with license plate ABC-123");
    }

}
