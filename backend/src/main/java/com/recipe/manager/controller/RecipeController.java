package com.recipe.manager.controller;

import com.recipe.manager.dto.CreateRecipeRequest;
import com.recipe.manager.dto.RecipeDTO;
import com.recipe.manager.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * Manages recipes for recipe app through an API
 * @author Laura Bracher
 * @version 1.0
 * @since 19/01/26
 */

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    /**
     * Retrieves all recipes from the system
     * @return
     */

    @GetMapping
    public ResponseEntity<List<RecipeDTO>> getAllRecipes() {
        List<RecipeDTO> recipes = recipeService.getAllRecipes();
        return ResponseEntity.ok(recipes);
    }

    /**
     * Retrieves a specific recipe by its ID
     * @param id
     * @return
     */

    @GetMapping("/{id}")
    public ResponseEntity<RecipeDTO> getRecipeById(@PathVariable Long id) {
        RecipeDTO recipe = recipeService.getRecipeById(id);
        return ResponseEntity.ok(recipe);
    }

    /**
     * Creates a new recipe with the provided details.
     * @param request
     * @return
     */

    @PostMapping
    public ResponseEntity<RecipeDTO> createRecipe(@Valid @RequestBody CreateRecipeRequest request) {
        RecipeDTO createdRecipe = recipeService.createRecipe(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdRecipe);
    }

    /**
     * Updates an existing recipe with new information.
     * @param id
     * @param request
     * @return
     */

    @PutMapping("/{id}")
    public ResponseEntity<RecipeDTO> updateRecipe(
            @PathVariable Long id,
            @Valid @RequestBody CreateRecipeRequest request) {
        RecipeDTO updatedRecipe = recipeService.updateRecipe(id, request);
        return ResponseEntity.ok(updatedRecipe);
    }

    /**
     * Deletes a recipe by its ID
     * @param id
     * @return
     */

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecipe(@PathVariable Long id) {
        recipeService.deleteRecipe(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Retrieves all recipes belonging to a specific category
     * @param categoryId
     * @return
     */

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<RecipeDTO>> getRecipesByCategory(@PathVariable Long categoryId) {
        List<RecipeDTO> recipes = recipeService.getRecipesByCategory(categoryId);
        return ResponseEntity.ok(recipes);
    }

    /**
     * Searches for recipes by title containing given keyword
     * (search is case-insensitive)
     * @param keyword
     * @return
     */

    @GetMapping("/search")
    public ResponseEntity<List<RecipeDTO>> searchRecipes(@RequestParam String keyword) {
        List<RecipeDTO> results = recipeService.searchRecipes(keyword);
        return ResponseEntity.ok(results);
    }

    /**
     * Filters recipes that contain all specified ingredients.
     * @param ingredients
     * @return
     */

    @GetMapping("/filter")
    public ResponseEntity<List<RecipeDTO>> filterRecipesByIngredients(
            @RequestParam List<String> ingredients) {
        List<RecipeDTO> results = recipeService.filterRecipesByIngredients(ingredients);
        return ResponseEntity.ok(results);
    }

    /**
     * Retrieves a ranom recipe from the system.
     * @return
     */

    @GetMapping("/random")
    public ResponseEntity<RecipeDTO> getRandomRecipe() {
        RecipeDTO randomRecipe = recipeService.getRandomRecipe();
        return ResponseEntity.ok(randomRecipe);
    }

    /**
     * Retrieves all recipes marked as favorites.
     * @return
     */

    @GetMapping("/favorites")
    public ResponseEntity<List<RecipeDTO>> getFavoriteRecipes() {
        List<RecipeDTO> favorites = recipeService.getFavoriteRecipes();
        return ResponseEntity.ok(favorites);
    }

    /**
     * Toggles the favorite status of a recipe
     * @param id
     * @return
     */

    @PatchMapping("/{id}/favorite")
    public ResponseEntity<RecipeDTO> toggleFavorite(@PathVariable Long id) {
        RecipeDTO updatedRecipe = recipeService.toggleFavorite(id);
        return ResponseEntity.ok(updatedRecipe);
    }
}