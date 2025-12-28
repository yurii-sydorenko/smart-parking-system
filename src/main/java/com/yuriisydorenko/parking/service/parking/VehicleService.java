package com.yuriisydorenko.parking.service.parking;

import com.yuriisydorenko.parking.model.request.CheckInRequest;
import com.yuriisydorenko.parking.model.response.CheckInResponse;
import com.yuriisydorenko.parking.model.response.CheckOutResponse;

import java.util.List;

public interface VehicleService {

    CheckInResponse checkIn(CheckInRequest request);

    List<CheckInResponse> getActiveCheckIns();

    CheckOutResponse checkOut(String licensePlate);

}
