package com.saivikas.models.parkingspots;

import com.saivikas.constants.Fare;
import com.saivikas.enums.ParkingSpotType;
import com.saivikas.interfaces.ParkingSpot;
import com.saivikas.interfaces.Vehicle;

public class HandiCappedSpot extends ParkingSpot {
    public HandiCappedSpot(Integer id) {
        super(id);
    }

    @Override
    public ParkingSpotType getSpotType() {
        return ParkingSpotType.HANDICAPPED;
    }

    @Override
    public double fare() {
        return Fare.HANDICAPPED;
    }

    @Override
    public boolean canFit(Vehicle vehicle) {
        return vehicle.isHandicapPermit();
    }
}
