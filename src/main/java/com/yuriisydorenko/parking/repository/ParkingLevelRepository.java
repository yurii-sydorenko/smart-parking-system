package com.yuriisydorenko.parking.repository;

import com.yuriisydorenko.parking.model.entity.ParkingLevelEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingLevelRepository extends JpaRepository<ParkingLevelEntity, Long> {
}
