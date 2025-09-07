package com.saivikas.models;

import com.saivikas.enums.ParkingSpotType;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class DashBoard {
    private final ParkingCapacity capacity;

    public Map<ParkingSpotType, Integer> getAvailability() {
        return this.capacity.getCapacity()
                .entrySet()
                .stream()
                .collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().size()));
    }

    public boolean fullLotNotification() {
        return capacity.getCapacity().isEmpty();
    }
}
