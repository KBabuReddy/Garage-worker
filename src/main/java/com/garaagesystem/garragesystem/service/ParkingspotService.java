package com.garaagesystem.garragesystem.service;

import com.garaagesystem.garragesystem.models.ParkingSpot;

import java.util.List;
import java.util.Optional;

public interface ParkingspotService {

    List<ParkingSpot> getAllSpots();

    Optional<ParkingSpot> getSpotById(Long id);

    ParkingSpot createSpot(ParkingSpot parkingSpot);

    ParkingSpot updateSpot(Long id, ParkingSpot parkingSpot);

    void deleteSpot(Long id);
}
