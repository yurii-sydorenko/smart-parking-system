package com.yuriisydorenko.parking.service.parking;

import com.yuriisydorenko.parking.model.constant.VehicleType;
import com.yuriisydorenko.parking.model.entity.ParkingSlotEntity;
import com.yuriisydorenko.parking.model.entity.VehicleEntity;
import com.yuriisydorenko.parking.model.request.CreateParkingSlotRequest;
import com.yuriisydorenko.parking.model.request.UpdateParkingSlotRequest;
import com.yuriisydorenko.parking.model.response.CreateParkingSlotResponse;

import java.util.List;

public interface ParkingSlotService {

    CreateParkingSlotResponse createParkingSlot(CreateParkingSlotRequest request);

    ParkingSlotEntity findAvailableParkingSlot(Long lotId, VehicleType vehicleType);

    List<ParkingSlotEntity> findAllOccupiedParkingSlots();

    void occupyParkingSlot(ParkingSlotEntity slot, VehicleEntity vehicleEntity);

    void freeParkingSlot(ParkingSlotEntity slot);

    void updateParkingSlot(Long slotId, UpdateParkingSlotRequest updateParkingSlotRequest);

    void deleteParkingSlot(Long slotId);

}
