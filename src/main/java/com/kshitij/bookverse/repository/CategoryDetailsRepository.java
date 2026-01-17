package com.kshitij.bookverse.repository;

import com.kshitij.bookverse
.model.Category;
import org.springframework.data.repository.CrudRepository;

public interface CategoryDetailsRepository extends CrudRepository<Category, Integer> {
}
