package com.yuriisydorenko.parking.service.parking;

import com.yuriisydorenko.parking.model.request.CreateParkingLevelRequest;
import com.yuriisydorenko.parking.model.response.CreateParkingLevelResponse;

public interface ParkingLevelService {

    CreateParkingLevelResponse createParkingLevel(CreateParkingLevelRequest request);

    void deleteParkingLevel(Long levelId);

}
