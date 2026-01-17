package com.kshitij.bookverse.repository;

import com.kshitij.bookverse
.model.Coupon;
import org.springframework.data.repository.CrudRepository;

public interface CouponDetailsRepository extends CrudRepository<Coupon, Integer> {
    Coupon findByCouponCode(String code);
}
