package com.kshitij.bookverse.repository;

import com.kshitij.bookverse
.model.Category;
import com.kshitij.bookverse
.model.Subcategory;
import org.springframework.data.repository.CrudRepository;

public interface CategoryRepository extends CrudRepository<Category, Integer> {
    Category getCategoryByName(String name);

    Category getCategoryBySubcategories(Subcategory subcategory);
}
