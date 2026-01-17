package com.kshitij.bookverse.repository;

import com.kshitij.bookverse
.model.CartItem;
import com.kshitij.bookverse
.model.Product;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;

public interface CartItemRepository extends CrudRepository<CartItem, Integer> {
    @Modifying
    @Transactional
    @Query(value = "delete from cart_item where product_product_id like ?1", nativeQuery = true)
    void removeAllByProductId(int id);
}
