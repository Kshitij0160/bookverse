package com.kshitij.bookverse.repository.user_details;

import com.kshitij.bookverse
.model.Category;
import com.kshitij.bookverse
.model.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;


public interface UserDetailsInformationRepository extends CrudRepository<User, Integer> {
    @Query("SELECT t FROM User t WHERE t.email = ?1")
    User findUserByEmail(String email);

    @Query("SELECT userId FROM User  WHERE role =0")
    List<Integer> findAllIds();


}
