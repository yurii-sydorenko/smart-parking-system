package com.yuriisydorenko.parking.repository;

import com.yuriisydorenko.parking.model.entity.ParkingLotEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingLotRepository extends JpaRepository<ParkingLotEntity, Long> {
}
