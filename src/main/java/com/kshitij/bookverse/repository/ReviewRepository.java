package com.kshitij.bookverse.repository;

import com.kshitij.bookverse
.model.Product;
import com.kshitij.bookverse
.model.Review;
import com.kshitij.bookverse
.model.User;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface ReviewRepository extends CrudRepository<Review, Integer> {

    Review getReviewByProductAndUser(Product product, User user);

    @Modifying
    @Transactional
    @Query(value = "delete from product_reviews where product_product_id like ?1", nativeQuery = true)
    void removeAllReviewsProductId(int id);
}
