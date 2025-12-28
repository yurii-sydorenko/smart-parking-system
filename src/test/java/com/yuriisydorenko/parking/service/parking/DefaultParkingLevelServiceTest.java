package com.yuriisydorenko.parking.service.parking;

import com.yuriisydorenko.parking.model.entity.ParkingLevelEntity;
import com.yuriisydorenko.parking.model.request.CreateParkingLevelRequest;
import com.yuriisydorenko.parking.model.response.CreateParkingLevelResponse;
import com.yuriisydorenko.parking.repository.ParkingLevelRepository;
import com.yuriisydorenko.parking.service.parking.factory.ParkingLevelFactory;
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
class DefaultParkingLevelServiceTest {

    private static final Long TEST_LEVEL_ID = 2L;

    @Mock
    private ParkingLevelFactory parkingLevelFactory;
    @Mock
    private ParkingLevelRepository parkingLevelRepository;

    @InjectMocks
    private DefaultParkingLevelService defaultParkingLevelService;

    @Test
    void createParkingLevel_shouldSaveEntity() {
        ParkingLevelEntity toSave = mock(ParkingLevelEntity.class);

        when(parkingLevelFactory.createParkingLevel(createRequest())).thenReturn(toSave);
        when(parkingLevelRepository.save(toSave)).thenReturn(createdParkingLevelEntity());

        CreateParkingLevelResponse parkingLevel = defaultParkingLevelService.createParkingLevel(createRequest());

        assertThat(parkingLevel).isEqualTo(new CreateParkingLevelResponse(TEST_LEVEL_ID));
    }

    private CreateParkingLevelRequest createRequest() {
        return new CreateParkingLevelRequest();
    }

    private ParkingLevelEntity createdParkingLevelEntity() {
        ParkingLevelEntity parkingLevelEntity = new ParkingLevelEntity();

        parkingLevelEntity.setId(TEST_LEVEL_ID);

        return parkingLevelEntity;
    }

    @Test
    void deleteParkingLevel_shouldDeleteEntityById() {
        defaultParkingLevelService.deleteParkingLevel(TEST_LEVEL_ID);

        verify(parkingLevelRepository).deleteById(TEST_LEVEL_ID);
    }

}
