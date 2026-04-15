// CategoryController.java
package com.recipe.manager.controller;

import com.recipe.manager.model.Category;
import com.recipe.manager.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * Manages recipe categories through an API
 * @author Laura Bracher
 * @version 1.0
 * @since 19/01/26
 */

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    /**
     * Retrieves all categories from the system.
     * @return
     */

    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories() {
        List<Category> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    /**
     * Retrieves a specific category by its ID.
     * @param id
     * @return
     */

    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        Category category = categoryService.getCategoryById(id);
        return ResponseEntity.ok(category);
    }

    /**
     * Creates a new category with the given name.
     * @param name
     * @return
     */

    @PostMapping
    public ResponseEntity<Category> createCategory(@Valid @RequestBody String name) {
        Category category = categoryService.createCategory(name);
        return ResponseEntity.status(HttpStatus.CREATED).body(category);
    }

    /**
     * Updates an existing category with new information.
     * @param id
     * @param name
     * @return
     */

    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody String name) {
        Category updatedCategory = categoryService.updateCategory(id, name);
        return ResponseEntity.ok(updatedCategory);
    }

    /**
     * Deletes a category by its ID
     * @param id
     * @return
     */

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
}