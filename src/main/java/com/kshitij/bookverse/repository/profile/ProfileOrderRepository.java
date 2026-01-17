package com.kshitij.bookverse.repository.profile;

import com.kshitij.bookverse
.model.Order;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ProfileOrderRepository extends CrudRepository<Order, Integer> {

    List<Order> findByUserId(int userId);

    List<Order> findByUserIdOrderByOrderDateDesc(int userId);

    List<Order> findByUserIdOrderByOrderDateAsc(int userId);

    List<Order> findByUserIdOrderByTotalAmountDesc(int userId);

    List<Order> findByUserIdOrderByTotalAmountAsc(int userId);

    List<Order> findByUserIdOrderByShippingCompanyDesc(int userId);

    List<Order> findByUserIdOrderByShippingCompanyAsc(int userId);
}
