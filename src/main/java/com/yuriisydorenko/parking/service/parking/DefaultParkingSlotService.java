package com.yuriisydorenko.parking.service.parking;

import com.yuriisydorenko.parking.model.constant.ParkingSlotStatus;
import com.yuriisydorenko.parking.model.constant.VehicleType;
import com.yuriisydorenko.parking.model.entity.ParkingSlotEntity;
import com.yuriisydorenko.parking.model.entity.VehicleEntity;
import com.yuriisydorenko.parking.model.request.CreateParkingSlotRequest;
import com.yuriisydorenko.parking.model.request.UpdateParkingSlotRequest;
import com.yuriisydorenko.parking.model.response.CreateParkingSlotResponse;
import com.yuriisydorenko.parking.repository.ParkingSlotRepository;
import com.yuriisydorenko.parking.service.parking.factory.ParkingSlotFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DefaultParkingSlotService implements ParkingSlotService {

    private final ParkingSlotFactory parkingSlotFactory;
    private final ParkingSlotRepository parkingSlotRepository;

    @Override
    public CreateParkingSlotResponse createParkingSlot(CreateParkingSlotRequest request) {
        ParkingSlotEntity slotToSave = parkingSlotFactory.createParkingSlot(request);
        ParkingSlotEntity savedSlot = parkingSlotRepository.save(slotToSave);
        return new CreateParkingSlotResponse(savedSlot.getId());
    }

    @Override
    public ParkingSlotEntity findAvailableParkingSlot(Long lotId, VehicleType vehicleType) {
        return parkingSlotRepository.findFirstByParkingLevel_ParkingLot_IdAndTypeInAndStatus(
                lotId, vehicleType.getCompatibleSlotTypes(), ParkingSlotStatus.AVAILABLE
        ).orElseThrow(() -> new IllegalArgumentException("No available parking slot"));
    }

    @Override
    public List<ParkingSlotEntity> findAllOccupiedParkingSlots() {
        return parkingSlotRepository.findAllByVehicleIsNotNull();
    }

    @Override
    public void occupyParkingSlot(ParkingSlotEntity slot, VehicleEntity vehicleEntity) {
        slot.setVehicle(vehicleEntity);
        slot.setStatus(ParkingSlotStatus.OCCUPIED);
        parkingSlotRepository.save(slot);
    }

    @Override
    public void freeParkingSlot(ParkingSlotEntity slot) {
        slot.setVehicle(null);
        slot.setStatus(ParkingSlotStatus.AVAILABLE);
        parkingSlotRepository.save(slot);
    }

    @Override
    public void updateParkingSlot(Long slotId, UpdateParkingSlotRequest updateParkingSlotRequest) {
        ParkingSlotEntity slot = parkingSlotRepository.findById(slotId)
                .orElseThrow(() -> new IllegalArgumentException("No parking slot with id " + slotId));

        slot.setStatus(updateParkingSlotRequest.getStatus());

        parkingSlotRepository.save(slot);
    }

    @Override
    public void deleteParkingSlot(Long slotId) {
        parkingSlotRepository.deleteById(slotId);
    }

}
