package com.saivikas.models.vehicles;

import com.saivikas.interfaces.Vehicle;

public class Car extends Vehicle {

    public Car(Integer id, String license, String registration) {
        super(id, license, registration);
    }

    @Override
    public String getVehicleType() {
        return "CAR";
    }
}
