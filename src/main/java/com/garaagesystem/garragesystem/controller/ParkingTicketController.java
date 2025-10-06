package com.garaagesystem.garragesystem.controller;

import com.garaagesystem.garragesystem.models.ParkingTicket;
import com.garaagesystem.garragesystem.service.ParkingticketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/parking-tickets")
public class ParkingTicketController {

    private final ParkingticketService parkingTicketService;

    @Autowired
    public ParkingTicketController(ParkingticketService parkingTicketService) {
        this.parkingTicketService = parkingTicketService;
    }


    @PostMapping
    public ResponseEntity<ParkingTicket> createTicket(@RequestBody ParkingTicket ticket) {
        ParkingTicket savedTicket = parkingTicketService.createTicket(ticket);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTicket);
    }


    @GetMapping
    public ResponseEntity<List<ParkingTicket>> getAllTickets() {
        return ResponseEntity.ok(parkingTicketService.getAllTickets());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParkingTicket> getTicketById(@PathVariable Long id) {
        return parkingTicketService.getTicketById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PutMapping("/{id}")
    public ResponseEntity<ParkingTicket> updateTicket(@PathVariable Long id, @RequestBody ParkingTicket updatedTicket) {
        try {
            ParkingTicket saved = parkingTicketService.updateTicket(id, updatedTicket);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        parkingTicketService.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }
}
