package com.saivikas;

import com.saivikas.enums.ParkingSpotType;
import com.saivikas.enums.PaymentStatus;
import com.saivikas.interfaces.Payment;
import com.saivikas.interfaces.PaymentProcessor;
import com.saivikas.interfaces.Vehicle;
import com.saivikas.models.*;
import com.saivikas.models.services.ParkingService;

import java.util.List;
import java.util.Map;

public class ParkingLotSystem {
    private final ParkingCapacity parkingCapacity = new ParkingCapacity();
    private final ParkingService parkingService = new ParkingService(parkingCapacity);
    private final List<Entrance> entrances = List.of(new Entrance(1, parkingService), new Entrance(2, parkingService));
    private final List<Exit> exits = List.of(new Exit(3, parkingService), new Exit(4, parkingService));
    private final DashBoard dashBoard = new DashBoard(parkingCapacity);
    private ParkingLotSystem() {
    }

    public static ParkingLotSystem getInstance() {
        return LazyHolder.instance;
    }

    public ParkingTicket parkVehicle(Vehicle vehicle, int entryId) {
        return entrances.stream()
                .filter(entry -> entryId == entry.getGateId())
                .findAny()
                .orElseThrow(() -> new RuntimeException("No Such Entrance"))
                .parkVehicle(vehicle);
    }

    public void leaveParkingLot(ParkingTicket ticket, int exitId) {
        exits.stream()
                .filter(exit -> exitId == exit.getGateId())
                .findAny()
                .orElseThrow(() -> new RuntimeException("No Such Exit"))
                .leaveParkingLot(ticket);
    }

    public double calculateFare(ParkingTicket ticket, int exitId) {
        return exits.stream()
                .filter(exit -> exitId == exit.getGateId())
                .findAny()
                .orElseThrow(() -> new RuntimeException("No Such Exit"))
                .calculateFare(ticket);
    }

    public PaymentStatus makePayment(ParkingTicket ticket, Payment payment, PaymentProcessor processor, int exitId) {
        return exits.stream()
                .filter(exit -> exitId == exit.getGateId())
                .findAny()
                .orElseThrow(() -> new RuntimeException("No Such Exit"))
                .makePayment(ticket, payment, processor);
    }

    public boolean fullLotNotification() {
        return this.dashBoard.fullLotNotification();
    }

    public Map<ParkingSpotType, Integer> getAvailability() {
        return this.dashBoard.getAvailability();
    }

    private static class LazyHolder {
        private static final ParkingLotSystem instance = new ParkingLotSystem();
    }
}
