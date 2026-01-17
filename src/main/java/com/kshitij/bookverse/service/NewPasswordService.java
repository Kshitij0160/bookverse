package com.kshitij.bookverse.service;

import com.kshitij.bookverse
.model.Log;
import com.kshitij.bookverse
.repository.NewPasswordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class NewPasswordService {

    final NewPasswordRepository newPasswordRepository;

    public NewPasswordService(NewPasswordRepository newPasswordRepository) {
        this.newPasswordRepository = newPasswordRepository;
    }

    public Log findByToken(String token) {
        return newPasswordRepository.findByToken(token);
    }

    public void save(Log log) {
        newPasswordRepository.save(log);
    }
}
