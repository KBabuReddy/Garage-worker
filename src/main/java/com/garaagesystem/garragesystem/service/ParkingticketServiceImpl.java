package com.garaagesystem.garragesystem.service;

import com.garaagesystem.garragesystem.models.ParkingTicket;
import com.garaagesystem.garragesystem.models.Payment;
import com.garaagesystem.garragesystem.respository.ParkingTicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParkingticketServiceImpl implements ParkingticketService {

    private final ParkingTicketRepository parkingTicketRepository;

    @Autowired
    public ParkingticketServiceImpl(ParkingTicketRepository parkingTicketRepository) {
        this.parkingTicketRepository = parkingTicketRepository;
    }

    @Override
    public ParkingTicket createTicket(ParkingTicket ticket) {
        return parkingTicketRepository.save(ticket);
    }

    @Override
    public List<ParkingTicket> getAllTickets() {
        return parkingTicketRepository.findAll();
    }

    @Override
    public Optional<ParkingTicket> getTicketById(Long id) {
        return parkingTicketRepository.findById(id);
    }

    @Override
    public ParkingTicket updateTicket(Long id, ParkingTicket updatedTicket) {
        return parkingTicketRepository.findById(id)
                .map(existingTicket -> {
                    existingTicket.setTicketId(updatedTicket.getTicketId());
                    existingTicket.setVehicleNumber(updatedTicket.getVehicleNumber());
                    existingTicket.setCheckinTime(updatedTicket.getCheckinTime());
                    existingTicket.setCheckoutTime(updatedTicket.getCheckoutTime());
                    existingTicket.setParkingSpot(updatedTicket.getParkingSpot());
                    existingTicket.setAmountPaid(updatedTicket.getAmountPaid());
                    existingTicket.setStatus(updatedTicket.getStatus());
                    return parkingTicketRepository.save(existingTicket);
                })
                .orElseThrow(() -> new RuntimeException("ParkingTicket not found with id: " + id));
    }

    @Override
    public void deleteTicket(Long id) {
        parkingTicketRepository.deleteById(id);
    }
}
