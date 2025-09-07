package com.saivikas.models.services;

import com.saivikas.enums.ParkingSpotType;
import com.saivikas.interfaces.ParkingSpot;
import com.saivikas.interfaces.Vehicle;
import com.saivikas.models.ParkingCapacity;
import com.saivikas.models.ParkingTicket;
import lombok.RequiredArgsConstructor;

import java.util.Random;

@RequiredArgsConstructor
public class ParkingService {
    private final ParkingCapacity parkingCapacity;
    private final Random random = new Random();

    public boolean isAvailable(ParkingSpotType spotType) {
        return !this.parkingCapacity.getCapacity().get(spotType).isEmpty();
    }

    public ParkingTicket parkVehicle(Vehicle vehicle) {
        String vehicleType = vehicle.getVehicleType();
        ParkingSpotType spotType = switch (vehicleType) {
            case "CAR" -> ParkingSpotType.COMPACT;
            case "TRUCE", "VAN" -> ParkingSpotType.LARGE;
            case "MOTORCYCLE" -> ParkingSpotType.MOTORCYCLE;
            default -> throw new IllegalStateException("Unexpected value: " + vehicleType);
        };
        if (vehicle.isHandicapPermit()) spotType = ParkingSpotType.HANDICAPPED;
        if (!isAvailable(spotType)) throw new RuntimeException("Parking Spot Unavailable");
        ParkingSpot parkingSpot = this.parkingCapacity.getCapacity().get(spotType).removeLast();
        if (parkingSpot.canFit(vehicle)) {
            parkingSpot.assignVehicle(vehicle);
        } else throw new RuntimeException("Parking Spot is sufficient for the given vehicle" + vehicle);
        this.parkingCapacity.getOccupied().put(parkingSpot.getId(), parkingSpot);
        return new ParkingTicket(random.nextInt(), parkingSpot);
    }

    public void unParkVehicle(ParkingTicket ticket) {
        ParkingSpot parkingSpot = ticket.getParkingSpot();
        this.parkingCapacity.getOccupied().remove(parkingSpot.getId());
        parkingSpot.removeVehicle();
        this.parkingCapacity.getCapacity().get(parkingSpot.getSpotType()).add(parkingSpot);
    }
}
