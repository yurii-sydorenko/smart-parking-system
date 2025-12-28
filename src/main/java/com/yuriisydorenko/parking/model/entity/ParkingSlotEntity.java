package com.yuriisydorenko.parking.model.entity;

import com.yuriisydorenko.parking.model.constant.ParkingSlotStatus;
import com.yuriisydorenko.parking.model.constant.ParkingSlotType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "parking_slots", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"parking_level_id", "slot_number"}),
        @UniqueConstraint(columnNames = "license_plate")
})
public class ParkingSlotEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String slotNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ParkingSlotType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ParkingSlotStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parking_level_id", nullable = false)
    private ParkingLevelEntity parkingLevel;

    @OneToOne
    @JoinColumn(name = "license_plate", unique = true)
    private VehicleEntity vehicle;

}
