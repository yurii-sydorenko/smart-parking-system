package com.yuriisydorenko.parking.repository;

import com.yuriisydorenko.parking.model.constant.ParkingSlotStatus;
import com.yuriisydorenko.parking.model.constant.ParkingSlotType;
import com.yuriisydorenko.parking.model.entity.ParkingSlotEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ParkingSlotRepository extends JpaRepository<ParkingSlotEntity, Long> {

    Optional<ParkingSlotEntity> findFirstByParkingLevel_ParkingLot_IdAndTypeInAndStatus(
            Long lotId,
            List<ParkingSlotType> types,
            ParkingSlotStatus status
    );

    List<ParkingSlotEntity> findAllByVehicleIsNotNull();

}
