package com.saivikas.interfaces;

import com.saivikas.enums.ParkingSpotType;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public abstract class ParkingSpot {
    private final Integer id;
    private boolean isAvailable = true;
    private Vehicle vehicle;

    public abstract ParkingSpotType getSpotType();

    public abstract double fare();

    public abstract boolean canFit(Vehicle vehicle);

    public boolean assignVehicle(Vehicle vehicle) {
        if (!canFit(vehicle)) return false;
        this.vehicle = vehicle;
        this.isAvailable = false;
        return true;
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.isAvailable = true;
    }
}
