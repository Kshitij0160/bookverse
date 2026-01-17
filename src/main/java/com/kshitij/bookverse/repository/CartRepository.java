package com.kshitij.bookverse.repository;

import com.kshitij.bookverse
.model.Order;
import org.springframework.data.repository.CrudRepository;

public interface CartRepository extends CrudRepository<Order, Integer> {

    Order findByOrderCode(String orderCode);
}
