package com.example.elearning.category;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Category getById(Integer id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    @Override
    public Category create(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public Category update(Integer id, Category category) {
        Category oldCategory = getById(id);

        oldCategory.setName(category.getName());
        oldCategory.setIcon(category.getIcon());

        return categoryRepository.save(oldCategory);
    }

    @Override
    public void delete(Integer id) {
        Category category = getById(id);
        categoryRepository.delete(category);
    }
}