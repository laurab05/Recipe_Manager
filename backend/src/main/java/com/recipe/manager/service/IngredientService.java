// IngredientService.java
package com.recipe.manager.service;

import com.recipe.manager.model.Ingredient;
import com.recipe.manager.repository.IngredientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Service class for managing recipe ingredients
 * @author Laura Bracher
 * @version 1.0
 * @since 19/01/26
 */
@Service
public class IngredientService {

    @Autowired
    private IngredientRepository ingredientRepository;

    /**
     * Retrieves all ingredients from the database
     * @return
     */
    public List<Ingredient> getAllIngredients() {
        return ingredientRepository.findAll();
    }

    /**
     * Retrieves a specific ingredient by its ID
     * @param id
     * @return
     */
    public Ingredient getIngredientById(Long id) {
        return ingredientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingredient not found with id: " + id));
    }

    /**
     * Creates a new ingredient with the specified name
     * @param name
     * @return
     */
    public Ingredient createIngredient(String name) {
        ingredientRepository.findByName(name).ifPresent(i -> {
            throw new RuntimeException("Ingredient with name '" + name + "' already exists");
        });
        Ingredient ingredient = new Ingredient(name, null);
        return ingredientRepository.save(ingredient);
    }

    /**
     * Creates a new ingredient with the specified name and unit
     * @param name
     * @param unit
     * @return
     */
    public Ingredient createIngredientWithUnit(String name, String unit) {
        ingredientRepository.findByName(name).ifPresent(i -> {
            throw new RuntimeException("Ingredient with name '" + name + "' already exists");
        });

        Ingredient ingredient = new Ingredient(name, unit);
        return ingredientRepository.save(ingredient);
    }

    /**
     * Updates an existing ingredient with new name and unit
     * @param id
     * @param name
     * @param unit
     * @return
     */
    public Ingredient updateIngredient(Long id, String name, String unit) {
        Ingredient ingredient = getIngredientById(id);
        ingredientRepository.findByName(name).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new RuntimeException("Ingredient with name '" + name + "' already exists");
            }
        });
        ingredient.setName(name);
        ingredient.setUnit(unit);
        return ingredientRepository.save(ingredient);
    }

    /**
     * Deletes an ingredient by its ID
     * @param id
     */
    public void deleteIngredient(Long id) {
        Ingredient ingredient = getIngredientById(id);
        ingredientRepository.delete(ingredient);
    }

    /**
     * Searches for ingredients by name containing the given keyword
     * @param keyword
     * @return
     */
    public List<Ingredient> searchIngredients(String keyword) {
        return ingredientRepository.findByNameContainingIgnoreCase(keyword);
    }

    /**
     * Retrieves an existing ingredient by name, or creates a new one if it doesn't exist
     * @param name
     * @param unit
     * @return
     */
    public Ingredient getOrCreateIngredient(String name, String unit) {
        return ingredientRepository.findByName(name)
                .orElseGet(() -> {
                    Ingredient newIngredient = new Ingredient(name, unit);
                    return ingredientRepository.save(newIngredient);
                });
    }
}