package com.kshitij.bookverse.repository.user_details;

import com.kshitij.bookverse
.model.Product;
import org.springframework.data.repository.CrudRepository;

public interface UserDetailsCartRepository extends CrudRepository<Product, Integer> {
}
