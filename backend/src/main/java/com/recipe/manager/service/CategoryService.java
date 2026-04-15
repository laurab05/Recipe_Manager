// CategoryService.java
package com.recipe.manager.service;

import com.recipe.manager.model.Category;
import com.recipe.manager.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class for managing recipe categories
 * @author Laura Bracher
 * @version 1.0
 * @since 19/01/26
 */
@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    /**
     * Retrieves all categories from the database
     * @return
     */
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    /**
     * Retrieves a specific category by its ID
     * @param id
     * @return
     */
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
    }

    /**
     * Creates a new category with the specified name
     * @param name
     * @return
     */
    public Category createCategory(String name) {
        categoryRepository.findByName(name).ifPresent(c -> {
            throw new RuntimeException("Category with name '" + name + "' already exists");
        });
        Category category = new Category(name);
        return categoryRepository.save(category);
    }

    /**
     * Updates an existing category with a new name
     * @param id
     * @param name
     * @return
     */
    public Category updateCategory(Long id, String name) {
        Category category = getCategoryById(id);
        categoryRepository.findByName(name).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new RuntimeException("Category with name '" + name + "' already exists");
            }
        });

        category.setName(name);
        return categoryRepository.save(category);
    }

    /**
     * Deletes a category by its ID
     * @param id
     */
    public void deleteCategory(Long id) {
        Category category = getCategoryById(id);
        categoryRepository.delete(category);
    }
}