package com.yuriisydorenko.parking.model.entity;

import com.yuriisydorenko.parking.model.constant.FeeType;
import com.yuriisydorenko.parking.model.constant.VehicleType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Getter
@Setter
@Table(name = "vehicles")
public class VehicleEntity {

    @Id
    @Column(nullable = false, unique = true)
    private String licensePlate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VehicleType vehicleType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FeeType feeType;

    @Column(nullable = false)
    private Instant entryTimestamp;

    @OneToOne(mappedBy = "vehicle")
    private ParkingSlotEntity parkingSlot;

}
