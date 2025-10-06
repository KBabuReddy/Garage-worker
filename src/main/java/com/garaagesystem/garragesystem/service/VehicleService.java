package com.garaagesystem.garragesystem.service;

import com.garaagesystem.garragesystem.models.Payment;
import com.garaagesystem.garragesystem.models.Vehicle;
import com.garaagesystem.garragesystem.respository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

public interface VehicleService {

    Vehicle createVehicle(Vehicle vehicle);

    List<Vehicle> getAllVehicles();

    Optional<Vehicle> getVehicleById(Long id);

    Vehicle updateVehicle(Long id, Vehicle updatedVehicle);

    void deleteVehicle(Long id);

}
