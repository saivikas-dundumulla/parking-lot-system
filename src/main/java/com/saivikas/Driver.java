package com.saivikas;

import com.saivikas.enums.PaymentStatus;
import com.saivikas.interfaces.Vehicle;
import com.saivikas.models.ParkingTicket;
import com.saivikas.models.payments.Card;
import com.saivikas.models.processor.MachinePaymentProcessor;
import com.saivikas.models.vehicles.Car;


public class Driver {
    public static void main(String[] args) {
        ParkingLotSystem parkingLotSystem = ParkingLotSystem.getInstance();
        Vehicle vehicle = new Car(23, "apcasdf", "asdfadsf");
        ParkingTicket parkingTicket = parkingLotSystem.parkVehicle(vehicle, 1);
        parkingLotSystem.leaveParkingLot(parkingTicket, 3);
        double fare = parkingLotSystem.calculateFare(parkingTicket, 3);
        PaymentStatus paymentStatus = parkingLotSystem.makePayment(parkingTicket, new Card(), new MachinePaymentProcessor(), 3);
    }
}
