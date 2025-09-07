package com.saivikas.models.vehicles;

import com.saivikas.interfaces.Vehicle;

public class Truck extends Vehicle {
    public Truck(Integer id, String license, String registration) {
        super(id, license, registration);
    }

    @Override
    public String getVehicleType() {
        return "TRUCK";
    }
}
