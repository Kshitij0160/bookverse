package com.kshitij.bookverse.service;

import com.kshitij.bookverse
.model.Product;
import com.kshitij.bookverse
.model.Review;
import com.kshitij.bookverse
.model.User;
import com.kshitij.bookverse
.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ReviewService {
    final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public Iterable<Review> listAll() {
        return reviewRepository.findAll();
    }

    public void save(Review review) {
        reviewRepository.save(review);
    }

    public Review get(int id) {
        return reviewRepository.findById(id).get();
    }

    public void delete(int id) {
        reviewRepository.deleteById(id);
    }

    public Review checkUserReviewsForProduct(Product product, User user) {
        return reviewRepository.getReviewByProductAndUser(product, user);
    }
}
