package com.saivikas.models;

import com.saivikas.interfaces.Vehicle;
import com.saivikas.models.services.ParkingService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class Entrance {
    private final int gateId;
    private final ParkingService parkingService;

    public ParkingTicket parkVehicle(Vehicle vehicle) {
        return this.parkingService.parkVehicle(vehicle);
    }
}
