package com.kshitij.bookverse.repository;

import com.kshitij.bookverse
.model.Order;
import org.springframework.data.repository.CrudRepository;

public interface CheckoutRepository extends CrudRepository<Order,Integer> {

}
