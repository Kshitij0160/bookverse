package com.kshitij.bookverse.service;

import com.kshitij.bookverse
.model.Product;
import com.kshitij.bookverse
.repository.ProductDetailsRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductDetailsService {

    final ProductDetailsRepository productDetailsRepository;

    public ProductDetailsService(ProductDetailsRepository productDetailsRepository) {
        this.productDetailsRepository = productDetailsRepository;
    }

    public Product get(int id) {
        return productDetailsRepository.findById(id).get();
    }
}
