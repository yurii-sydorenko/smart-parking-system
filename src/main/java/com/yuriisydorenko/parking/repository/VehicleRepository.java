package com.yuriisydorenko.parking.repository;

import com.yuriisydorenko.parking.model.entity.VehicleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<VehicleEntity, String> {

}
