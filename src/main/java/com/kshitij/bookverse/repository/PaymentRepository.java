package com.kshitij.bookverse.repository;

import com.kshitij.bookverse
.model.Payment;
import org.springframework.data.repository.CrudRepository;

public interface PaymentRepository extends CrudRepository<Payment, Integer> {

    Payment findByOrderId(int orderId);
}
