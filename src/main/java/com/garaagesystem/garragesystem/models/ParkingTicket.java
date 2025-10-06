package com.garaagesystem.garragesystem.models;

import jakarta.persistence.*;
import lombok.*;

@Table(name="parkingticket")
@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ParkingTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    public Long id;
    public String ticketId;
    public String vehicleNumber;
    public String checkinTime;
    public String checkoutTime;
    public String parkingSpot;
    public String amountPaid;
    public String status;

}
