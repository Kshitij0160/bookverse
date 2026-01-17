package com.kshitij.bookverse.repository.user_details;

import org.springframework.data.repository.CrudRepository;
import com.kshitij.bookverse
.model.Message;


public interface UserDetailsMessageRepository extends CrudRepository<Message, Integer> {
}
