package com.garaagesystem.garragesystem.controller;

import com.garaagesystem.garragesystem.models.ParkingSpot;
import com.garaagesystem.garragesystem.service.ParkingspotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parkingspots")
public class ParkingSpotController {

    @Autowired
    private ParkingspotService parkingSpotService;

    @GetMapping
    public List<ParkingSpot> getAllSpots() {
        return parkingSpotService.getAllSpots();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParkingSpot> getSpotById(@PathVariable Long id) {
        return parkingSpotService.getSpotById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/create")
    public ParkingSpot createSpot(@RequestBody ParkingSpot parkingSpot) {
        return parkingSpotService.createSpot(parkingSpot);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParkingSpot> updateSpot(@PathVariable Long id, @RequestBody ParkingSpot updatedSpot) {
        try {
            return ResponseEntity.ok(parkingSpotService.updateSpot(id, updatedSpot));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpot(@PathVariable Long id) {
        parkingSpotService.deleteSpot(id);
        return ResponseEntity.noContent().build();
    }

}
