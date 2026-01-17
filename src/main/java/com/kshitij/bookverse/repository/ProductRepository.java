package com.kshitij.bookverse.repository;

import com.kshitij.bookverse
.model.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product, Integer> {
}
