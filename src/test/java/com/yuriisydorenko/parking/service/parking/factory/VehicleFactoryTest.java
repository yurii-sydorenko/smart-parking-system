package com.yuriisydorenko.parking.service.parking.factory;

import com.yuriisydorenko.parking.model.constant.FeeType;
import com.yuriisydorenko.parking.model.constant.VehicleType;
import com.yuriisydorenko.parking.model.entity.VehicleEntity;
import com.yuriisydorenko.parking.model.request.CheckInRequest;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mockStatic;

class VehicleFactoryTest {

    private static final String TEST_LICENSE_PLATE = "ABC-123";
    private static final Instant TEST_FIXED_INSTANT = Instant.parse("2025-11-11T11:11:11Z");

    private final VehicleFactory vehicleFactory = new VehicleFactory();

    @Test
    void createVehicle_shouldSuccessfullyCreateVehicleEntity() {
        try (MockedStatic<Instant> mockedInstant = mockStatic(Instant.class)) {
            mockedInstant.when(Instant::now).thenReturn(TEST_FIXED_INSTANT);

            VehicleEntity vehicle = vehicleFactory.createVehicle(createRequest());

            VehicleEntity expectedVehicle = createExpectedVehicleEntity();
            assertThat(vehicle).satisfies(actualVehicle -> {
                assertThat(actualVehicle.getLicensePlate()).isEqualTo(expectedVehicle.getLicensePlate());
                assertThat(actualVehicle.getVehicleType()).isEqualTo(expectedVehicle.getVehicleType());
                assertThat(actualVehicle.getFeeType()).isEqualTo(expectedVehicle.getFeeType());
                assertThat(actualVehicle.getEntryTimestamp()).isEqualTo(expectedVehicle.getEntryTimestamp());
            });
        }
    }

    private CheckInRequest createRequest() {
        CheckInRequest request = new CheckInRequest();

        request.setLicensePlate(TEST_LICENSE_PLATE);
        request.setVehicleType(VehicleType.CAR);
        request.setFeeType(FeeType.DEFAULT);

        return request;
    }

    private VehicleEntity createExpectedVehicleEntity() {
        VehicleEntity vehicle = new VehicleEntity();

        vehicle.setLicensePlate(TEST_LICENSE_PLATE);
        vehicle.setVehicleType(VehicleType.CAR);
        vehicle.setFeeType(FeeType.DEFAULT);
        vehicle.setEntryTimestamp(TEST_FIXED_INSTANT);

        return vehicle;
    }

}
