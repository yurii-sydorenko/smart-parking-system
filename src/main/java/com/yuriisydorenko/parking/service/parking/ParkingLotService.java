package com.yuriisydorenko.parking.service.parking;

import com.yuriisydorenko.parking.model.request.CreateParkingLotRequest;
import com.yuriisydorenko.parking.model.response.CreateParkingLotResponse;

public interface ParkingLotService {

    CreateParkingLotResponse createParkingLot(CreateParkingLotRequest request);

    void deleteParkingLot(Long lotId);

}
