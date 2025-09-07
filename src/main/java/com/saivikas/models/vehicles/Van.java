package com.saivikas.models.vehicles;

import com.saivikas.interfaces.Vehicle;

public class Van extends Vehicle {
    public Van(Integer id, String license, String registration) {
        super(id, license, registration);
    }

    @Override
    public String getVehicleType() {
        return "VAN";
    }
}
