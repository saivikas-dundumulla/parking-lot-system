package com.saivikas.models.parkingspots;

import com.saivikas.constants.Fare;
import com.saivikas.enums.ParkingSpotType;
import com.saivikas.interfaces.ParkingSpot;
import com.saivikas.interfaces.Vehicle;

public class CompactSpot extends ParkingSpot {
    public CompactSpot(Integer id) {
        super(id);
    }

    @Override
    public ParkingSpotType getSpotType() {
        return ParkingSpotType.COMPACT;
    }

    @Override
    public double fare() {
        return Fare.COMPACT;
    }

    @Override
    public boolean canFit(Vehicle vehicle) {
        return "CAR".equals(vehicle.getVehicleType());
    }
}
