package com.yuriisydorenko.parking.controller.admin;

import com.yuriisydorenko.parking.model.request.CreateParkingLevelRequest;
import com.yuriisydorenko.parking.model.request.CreateParkingLotRequest;
import com.yuriisydorenko.parking.model.request.CreateParkingSlotRequest;
import com.yuriisydorenko.parking.model.request.UpdateParkingSlotRequest;
import com.yuriisydorenko.parking.model.response.CreateParkingLevelResponse;
import com.yuriisydorenko.parking.model.response.CreateParkingLotResponse;
import com.yuriisydorenko.parking.model.response.CreateParkingSlotResponse;
import com.yuriisydorenko.parking.service.parking.ParkingLevelService;
import com.yuriisydorenko.parking.service.parking.ParkingLotService;
import com.yuriisydorenko.parking.service.parking.ParkingSlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/system")
public class SystemParkingController {

    private final ParkingLotService parkingLotService;
    private final ParkingLevelService parkingLevelService;
    private final ParkingSlotService parkingSlotService;

    @PostMapping("/parking-lots")
    public CreateParkingLotResponse createParkingLot(@RequestBody CreateParkingLotRequest createParkingLotRequest) {
        return parkingLotService.createParkingLot(createParkingLotRequest);
    }

    @DeleteMapping("/parking-lots/{lotId}")
    public void deleteParkingLot(@PathVariable Long lotId) {
        parkingLotService.deleteParkingLot(lotId);
    }

    @PostMapping("/parking-levels")
    public CreateParkingLevelResponse createParkingLevel(@RequestBody CreateParkingLevelRequest createParkingLevelRequest) {
        return parkingLevelService.createParkingLevel(createParkingLevelRequest);
    }

    @DeleteMapping("/parking-levels/{levelId}")
    public void deleteParkingLevel(@PathVariable Long levelId) {
        parkingLevelService.deleteParkingLevel(levelId);
    }

    @PostMapping("/parking-slots")
    public CreateParkingSlotResponse createParkingSlot(@RequestBody CreateParkingSlotRequest createParkingLevelRequest) {
        return parkingSlotService.createParkingSlot(createParkingLevelRequest);
    }

    @PatchMapping("/parking-slots/{slotId}")
    public void updateParkingSlot(@PathVariable Long slotId,
                                  @RequestBody UpdateParkingSlotRequest updateParkingSlotRequest) {
        parkingSlotService.updateParkingSlot(slotId, updateParkingSlotRequest);
    }

    @DeleteMapping("/parking-slots/{slotId}")
    public void deleteParkingSlot(@PathVariable Long slotId) {
        parkingSlotService.deleteParkingSlot(slotId);
    }

}
