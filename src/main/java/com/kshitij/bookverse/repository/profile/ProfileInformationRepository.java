package com.kshitij.bookverse.repository.profile;

import com.kshitij.bookverse
.model.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface ProfileInformationRepository extends CrudRepository<User, Integer> {
    @Query("SELECT t FROM User t WHERE t.email = ?1")
    User findUserByEmail(String email);
}
