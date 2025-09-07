package com.saivikas.interfaces;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public abstract class Vehicle {
    private final Integer id;
    private final String license;
    private final String registration;
    private boolean handicapPermit;

    public abstract String getVehicleType();
}
