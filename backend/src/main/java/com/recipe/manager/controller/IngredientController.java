package com.recipe.manager.controller;

import com.recipe.manager.model.Ingredient;
import com.recipe.manager.service.IngredientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * Manages ingredients for recipe app through an API
 * @author Laura Bracher
 * @version 1.0
 * @since 19/01/26
 */

@RestController
@RequestMapping("/api/ingredients")
public class IngredientController {

    @Autowired
    private IngredientService ingredientService;

    /**
     * Retrieves all ingredients from the system,
     * @return
     */

    @GetMapping
    public ResponseEntity<List<Ingredient>> getAllIngredients() {
        List<Ingredient> ingredients = ingredientService.getAllIngredients();
        return ResponseEntity.ok(ingredients);
    }

    /**
     * Retrieves a specific ingredient by its ID
     * @param id
     * @return
     */

    @GetMapping("/{id}")
    public ResponseEntity<Ingredient> getIngredientById(@PathVariable Long id) {
        Ingredient ingredient = ingredientService.getIngredientById(id);
        return ResponseEntity.ok(ingredient);
    }

    /**
     * Creates a new ingredient with the given name
     * @param request
     * @return
     */

    @PostMapping
    public ResponseEntity<Ingredient> createIngredient(@Valid @RequestBody Map<String, String> request) {
        String name = request.get("name");
        if (name == null || name.trim().isEmpty()) {
            throw new RuntimeException("Ingredient name is required");
        }

        Ingredient ingredient = ingredientService.createIngredient(name);
        return ResponseEntity.status(HttpStatus.CREATED).body(ingredient);
    }

    /**
     * Updates an existing ingredient with new information.
     * @param id
     * @param request
     * @return
     */

    @PutMapping("/{id}")
    public ResponseEntity<Ingredient> updateIngredient(
            @PathVariable Long id,
            @Valid @RequestBody Map<String, String> request) {
        String name = request.get("name");
        String unit = request.get("unit");

        if (name == null || name.trim().isEmpty()) {
            throw new RuntimeException("Ingredient name is required");
        }

        Ingredient updatedIngredient = ingredientService.updateIngredient(id, name, unit);
        return ResponseEntity.ok(updatedIngredient);
    }

    /**
     * Deletes an ingredient by its ID
     * @param id
     * @return
     */

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIngredient(@PathVariable Long id) {
        ingredientService.deleteIngredient(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Searches for ingredients by name containing the given keyword.
     * (Search is case-insensitive)
     * @param keyword
     * @return
     */

    @GetMapping("/search")
    public ResponseEntity<List<Ingredient>> searchIngredients(
            @RequestParam String keyword) {
        List<Ingredient> results = ingredientService.searchIngredients(keyword);
        return ResponseEntity.ok(results);
    }
}