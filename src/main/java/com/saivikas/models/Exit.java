package com.saivikas.models;

import com.saivikas.enums.PaymentStatus;
import com.saivikas.interfaces.Payment;
import com.saivikas.interfaces.PaymentProcessor;
import com.saivikas.models.services.ParkingService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.Duration;
import java.time.LocalDateTime;

@Getter
@RequiredArgsConstructor
public class Exit {
    private final int gateId;
    private final ParkingService parkingService;

    public void leaveParkingLot(ParkingTicket ticket) {
        this.parkingService.unParkVehicle(ticket);
    }

    public double calculateFare(ParkingTicket ticket) {
        ticket.setExitTime(LocalDateTime.now());
        long hours = Duration.between(ticket.getEntryTime(), ticket.getExitTime()).toHours();
        double totalBill = Math.toIntExact(hours) * ticket.getParkingSpot().fare();
        ticket.setTotalFare(totalBill);
        return totalBill;
    }

    public PaymentStatus makePayment(ParkingTicket ticket, Payment payment, PaymentProcessor processor) {
        double fare = calculateFare(ticket);
        return processor.processPayment(fare, payment);
    }
}
