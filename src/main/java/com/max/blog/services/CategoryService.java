package com.max.blog.services;

import com.max.blog.domain.entities.Category;

import java.util.List;

public interface CategoryService {
    List<Category>  listCategories();
    Category createCategory(Category  category);
}
