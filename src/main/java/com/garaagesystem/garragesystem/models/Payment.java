package com.garaagesystem.garragesystem.models;

import jakarta.persistence.*;
import lombok.*;

@Table(name="parking")
@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    public Long id;
    public Long ticketId;
    public Double amount;
    public String paymentMethod;
    public String paymentStatus;
    public String paymentTime;


}
