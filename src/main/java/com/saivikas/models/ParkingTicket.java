package com.saivikas.models;

import com.saivikas.interfaces.ParkingSpot;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@RequiredArgsConstructor
public class ParkingTicket {
    private final int id;
    private final ParkingSpot parkingSpot;
    private final LocalDateTime entryTime = LocalDateTime.now();
    private LocalDateTime exitTime;
    private double totalFare;
}
