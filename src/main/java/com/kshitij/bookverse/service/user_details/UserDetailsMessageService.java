package com.kshitij.bookverse.service.user_details;

import com.kshitij.bookverse
.repository.user_details.UserDetailsMessageRepository;
import com.kshitij.bookverse
.model.Message;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserDetailsMessageService {
    final UserDetailsMessageRepository userDetailsMessageRepository;

    public UserDetailsMessageService(UserDetailsMessageRepository userDetailsMessageRepository) {
        this.userDetailsMessageRepository = userDetailsMessageRepository;
    }

    public Iterable<Message> listAll() {
        return userDetailsMessageRepository.findAll();
    }

    public Message get(int id) {
        return userDetailsMessageRepository.findById(id).get();
    }

    public void delete(int id) {
        userDetailsMessageRepository.deleteById(id);
    }

    public void save(Message message) {
        userDetailsMessageRepository.save(message);
    }
}
