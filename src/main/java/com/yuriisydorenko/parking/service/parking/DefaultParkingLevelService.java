package com.yuriisydorenko.parking.service.parking;

import com.yuriisydorenko.parking.model.request.CreateParkingLevelRequest;
import com.yuriisydorenko.parking.model.response.CreateParkingLevelResponse;
import com.yuriisydorenko.parking.model.entity.ParkingLevelEntity;
import com.yuriisydorenko.parking.repository.ParkingLevelRepository;
import com.yuriisydorenko.parking.service.parking.factory.ParkingLevelFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DefaultParkingLevelService implements ParkingLevelService {

    private final ParkingLevelFactory parkingLevelFactory;
    private final ParkingLevelRepository parkingLevelRepository;

    @Override
    public CreateParkingLevelResponse createParkingLevel(CreateParkingLevelRequest request) {
        ParkingLevelEntity levelToSave = parkingLevelFactory.createParkingLevel(request);
        ParkingLevelEntity savedLevel = parkingLevelRepository.save(levelToSave);
        return new CreateParkingLevelResponse(savedLevel.getId());
    }

    @Override
    public void deleteParkingLevel(Long levelId) {
        parkingLevelRepository.deleteById(levelId);
    }

}
