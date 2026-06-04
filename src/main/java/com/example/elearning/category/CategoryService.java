package com.example.elearning.category;

import java.util.List;

public interface CategoryService {

    List<Category> getAll();

    Category getById(Integer id);

    Category create(Category category);

    Category update(Integer id, Category category);

    void delete(Integer id);
}