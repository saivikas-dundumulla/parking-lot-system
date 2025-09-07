package com.saivikas.models.parkingspots;

import com.saivikas.constants.Fare;
import com.saivikas.enums.ParkingSpotType;
import com.saivikas.interfaces.ParkingSpot;
import com.saivikas.interfaces.Vehicle;

public class LargeSpot extends ParkingSpot {
    public LargeSpot(Integer id) {
        super(id);
    }

    @Override
    public ParkingSpotType getSpotType() {
        return ParkingSpotType.LARGE;
    }

    @Override
    public double fare() {
        return Fare.LARGE;
    }

    @Override
    public boolean canFit(Vehicle vehicle) {
        String vehicleType = vehicle.getVehicleType();
        return "TRUCK".equals(vehicleType) || "VAN".equals(vehicleType);
    }
}
