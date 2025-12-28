package com.yuriisydorenko.parking.service.parking;

import com.yuriisydorenko.parking.model.request.CreateParkingLotRequest;
import com.yuriisydorenko.parking.model.response.CreateParkingLotResponse;
import com.yuriisydorenko.parking.model.entity.ParkingLotEntity;
import com.yuriisydorenko.parking.repository.ParkingLotRepository;
import com.yuriisydorenko.parking.service.parking.factory.ParkingLotFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DefaultParkingLotService implements ParkingLotService {

    private final ParkingLotRepository parkingLotRepository;
    private final ParkingLotFactory parkingLotFactory;

    @Override
    public CreateParkingLotResponse createParkingLot(CreateParkingLotRequest request) {
        ParkingLotEntity lotToSave = parkingLotFactory.createParkingLotEntity(request);
        ParkingLotEntity savedLot = parkingLotRepository.save(lotToSave);
        return new CreateParkingLotResponse(savedLot.getId());
    }

    @Override
    public void deleteParkingLot(Long lotId) {
        parkingLotRepository.deleteById(lotId);
    }

}
