package com.kshitij.bookverse.repository.user_details;

import com.kshitij.bookverse
.model.Address;
import com.kshitij.bookverse
.model.Product;
import com.kshitij.bookverse
.model.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface UserDetailsAddressRepository extends CrudRepository<Address, Integer> {

    @Query("SELECT a FROM Address a WHERE a.addressId = ?1")
    Address findAddressById(int id);

}
