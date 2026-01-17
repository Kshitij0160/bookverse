package com.kshitij.bookverse.service;


import com.kshitij.bookverse
.repository.CheckoutRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CheckoutService {

    final CheckoutRepository checkoutRepository;

    public CheckoutService(CheckoutRepository checkoutRepository){ this.checkoutRepository = checkoutRepository; }

}
