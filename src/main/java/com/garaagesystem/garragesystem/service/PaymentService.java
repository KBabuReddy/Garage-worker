package com.garaagesystem.garragesystem.service;

import com.garaagesystem.garragesystem.models.Payment;

import java.util.List;
import java.util.Optional;

public interface PaymentService {

    Payment createPayment(Payment payment);

    List<Payment> getAllPayments();

    Optional<Payment> getPaymentById(Long id);

    Payment updatePayment(Long id, Payment updatedPayment);

    void deletePayment(Long id);
}
