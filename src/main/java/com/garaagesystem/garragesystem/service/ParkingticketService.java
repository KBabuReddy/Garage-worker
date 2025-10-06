package com.garaagesystem.garragesystem.service;

import com.garaagesystem.garragesystem.models.ParkingTicket;

import java.util.List;
import java.util.Optional;

public interface ParkingticketService {

    ParkingTicket createTicket(ParkingTicket ticket);

    List<ParkingTicket> getAllTickets();

    Optional<ParkingTicket> getTicketById(Long id);

    ParkingTicket updateTicket(Long id, ParkingTicket ticket);

    void deleteTicket(Long id);
}
