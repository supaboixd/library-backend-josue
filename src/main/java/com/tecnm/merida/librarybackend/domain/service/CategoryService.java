package com.tecnm.merida.librarybackend.domain.service;

import com.tecnm.merida.librarybackend.domain.Category;
import com.tecnm.merida.librarybackend.domain.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getAll() {
        return categoryRepository.getAll();
    }

    public Optional<Category> getCategory(int categoryId) {
        return categoryRepository.getCategory(categoryId);
    }

    public Category save(Category category) {
        if (category.getCategoryId() != null) {
            if (categoryRepository.getCategory(category.getCategoryId()).isPresent()) {
                throw new IllegalArgumentException("Ya existe una categoría con el ID: " + category.getCategoryId() + ". Usa PUT para actualizarla.");
            }
            category.setCategoryId(null);
        }
        if (category.getActive() == null) {
            category.setActive(true);
        }
        return categoryRepository.save(category);
    }

    public Optional<Category> update(int categoryId, Category category) {
        return getCategory(categoryId).map(existing -> {
            category.setCategoryId(categoryId);
            return categoryRepository.save(category);
        });
    }

    public boolean delete(int categoryId) {
        return getCategory(categoryId).map(category -> {
            categoryRepository.delete(categoryId);
            return true;
        }).orElse(false);
    }
}