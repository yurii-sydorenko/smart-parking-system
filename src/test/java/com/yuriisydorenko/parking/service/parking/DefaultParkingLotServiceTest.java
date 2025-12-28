package com.yuriisydorenko.parking.service.parking;

import com.yuriisydorenko.parking.model.entity.ParkingLotEntity;
import com.yuriisydorenko.parking.model.request.CreateParkingLotRequest;
import com.yuriisydorenko.parking.model.response.CreateParkingLotResponse;
import com.yuriisydorenko.parking.repository.ParkingLotRepository;
import com.yuriisydorenko.parking.service.parking.factory.ParkingLotFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DefaultParkingLotServiceTest {

    private static final Long TEST_LOT_ID = 1L;

    @Mock
    private ParkingLotRepository parkingLotRepository;
    @Mock
    private ParkingLotFactory parkingLotFactory;

    @InjectMocks
    private DefaultParkingLotService defaultParkingLotService;

    @Test
    void createParkingLevel_shouldSaveEntity() {
        ParkingLotEntity toSave = mock(ParkingLotEntity.class);

        when(parkingLotFactory.createParkingLotEntity(createRequest())).thenReturn(toSave);
        when(parkingLotRepository.save(toSave)).thenReturn(createdParkingLotEntity());

        CreateParkingLotResponse parkingLot = defaultParkingLotService.createParkingLot(createRequest());

        assertThat(parkingLot).isEqualTo(new CreateParkingLotResponse(TEST_LOT_ID));
    }

    private CreateParkingLotRequest createRequest() {
        return new CreateParkingLotRequest();
    }

    private ParkingLotEntity createdParkingLotEntity() {
        ParkingLotEntity parkingLotEntity = new ParkingLotEntity();

        parkingLotEntity.setId(TEST_LOT_ID);

        return parkingLotEntity;
    }

    @Test
    void deleteParkingLot_shouldDeleteEntityById() {
        defaultParkingLotService.deleteParkingLot(TEST_LOT_ID);

        verify(parkingLotRepository).deleteById(TEST_LOT_ID);
    }

}
