package com.garaagesystem.garragesystem.models;

import jakarta.persistence.*;
import lombok.*;

@Table(name="vehicle")
@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String vehicleNumber;
    private String vehicleType;
    private String ownerName;
    private String ownerContact;

}
