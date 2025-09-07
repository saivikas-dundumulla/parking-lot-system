package com.saivikas.models.parkingspots;

import com.saivikas.constants.Fare;
import com.saivikas.enums.ParkingSpotType;
import com.saivikas.interfaces.ParkingSpot;
import com.saivikas.interfaces.Vehicle;

public class MotorCycleSpot extends ParkingSpot {
    public MotorCycleSpot(Integer id) {
        super(id);
    }

    @Override
    public ParkingSpotType getSpotType() {
        return ParkingSpotType.MOTORCYCLE;
    }

    @Override
    public double fare() {
        return Fare.MOTORCYCLE;
    }

    @Override
    public boolean canFit(Vehicle vehicle) {
        return "MOTORCYCLE".equals(vehicle.getVehicleType());
    }
}
