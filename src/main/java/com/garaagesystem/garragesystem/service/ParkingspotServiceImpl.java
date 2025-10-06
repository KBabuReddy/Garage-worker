package com.garaagesystem.garragesystem.service;

import com.garaagesystem.garragesystem.models.ParkingSpot;
import com.garaagesystem.garragesystem.respository.ParkingSpotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParkingspotServiceImpl implements ParkingspotService{

    @Autowired
    private ParkingSpotRepository parkingSpotRepository;

    @Override
    public List<ParkingSpot> getAllSpots() {
        return parkingSpotRepository.findAll();
    }

    @Override
    public Optional<ParkingSpot> getSpotById(Long id) {
        return parkingSpotRepository.findById(id);
    }

    @Override
    public ParkingSpot createSpot(ParkingSpot parkingSpot) {
        return parkingSpotRepository.save(parkingSpot);
    }

    @Override
    public ParkingSpot updateSpot(Long id, ParkingSpot updatedSpot) {
        return parkingSpotRepository.findById(id)
                .map(existingSpot -> {
                    existingSpot.setSpotNumber(updatedSpot.getSpotNumber());
                    existingSpot.setSpotType(updatedSpot.getSpotType());
                    existingSpot.setOccupied(updatedSpot.isOccupied());
                    existingSpot.setVehicleNumber(updatedSpot.getVehicleNumber());
                    existingSpot.setLevel(updatedSpot.getLevel());
                    existingSpot.setSection(updatedSpot.getSection());
                    existingSpot.setReservedFor(updatedSpot.getReservedFor());
                    return parkingSpotRepository.save(existingSpot);
                })
                .orElseThrow(() -> new RuntimeException("ParkingSpot not found with id " + id));
    }

    @Override
    public void deleteSpot(Long id) {
        parkingSpotRepository.deleteById(id);
    }

}
