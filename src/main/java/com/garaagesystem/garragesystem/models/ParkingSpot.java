package com.garaagesystem.garragesystem.models;

import jakarta.persistence.*;
import lombok.*;

@Table(name="parkingspot")
@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
public class ParkingSpot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    public Long id;
    public String spotNumber;
    public String spotType;
    public boolean isOccupied;
    public String vehicleNumber;
    public String level;
    public String section;
    public String reservedFor;

}
