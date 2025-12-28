package com.yuriisydorenko.parking.controller.api;

import com.yuriisydorenko.parking.model.request.CheckInRequest;
import com.yuriisydorenko.parking.model.response.CheckInResponse;
import com.yuriisydorenko.parking.model.response.CheckOutResponse;
import com.yuriisydorenko.parking.service.parking.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    public CheckInResponse checkIn(@RequestBody CheckInRequest checkInRequest) {
        return vehicleService.checkIn(checkInRequest);
    }

    @GetMapping
    public List<CheckInResponse> getActiveCheckIns() {
        return vehicleService.getActiveCheckIns();
    }

    @DeleteMapping("/{licensePlate}")
    public CheckOutResponse checkOut(@PathVariable String licensePlate) {
        return vehicleService.checkOut(licensePlate);
    }

}
