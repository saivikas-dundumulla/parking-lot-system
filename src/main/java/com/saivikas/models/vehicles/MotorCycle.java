package com.saivikas.models.vehicles;

import com.saivikas.interfaces.Vehicle;

public class MotorCycle extends Vehicle {
    public MotorCycle(Integer id, String license, String registration) {
        super(id, license, registration);
    }

    @Override
    public String getVehicleType() {
        return "MOTORCYCLE";
    }
}
