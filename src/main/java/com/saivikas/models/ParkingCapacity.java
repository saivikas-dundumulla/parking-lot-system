package com.saivikas.models;

import com.saivikas.enums.ParkingSpotType;
import com.saivikas.interfaces.ParkingSpot;
import com.saivikas.models.parkingspots.CompactSpot;
import com.saivikas.models.parkingspots.HandiCappedSpot;
import com.saivikas.models.parkingspots.LargeSpot;
import com.saivikas.models.parkingspots.MotorCycleSpot;
import lombok.Getter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import static com.saivikas.enums.ParkingSpotType.*;

@Getter
public class ParkingCapacity {

    private final Map<ParkingSpotType, List<ParkingSpot>> capacity = new HashMap<>();

    private final Map<Integer, ParkingSpot> occupied = new HashMap<>();

    public ParkingCapacity() {
        List<HandiCappedSpot> handiCapList = IntStream.range(1, 10)
                .mapToObj(HandiCappedSpot::new).toList();
        List<CompactSpot> compactList = IntStream.range(1, 10)
                .mapToObj(CompactSpot::new).toList();
        List<LargeSpot> largeList = IntStream.range(1, 10)
                .mapToObj(LargeSpot::new).toList();
        List<MotorCycleSpot> twoWheelerList = IntStream.range(1, 10)
                .mapToObj(MotorCycleSpot::new).toList();
        capacity.put(HANDICAPPED, new ArrayList<>(handiCapList));
        capacity.put(COMPACT, new ArrayList<>(compactList));
        capacity.put(LARGE, new ArrayList<>(largeList));
        capacity.put(MOTORCYCLE, new ArrayList<>(twoWheelerList));

    }

}
