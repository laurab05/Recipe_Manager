package com.recipe.manager.dto;

import javax.validation.constraints.NotBlank;
import java.util.HashSet;
import java.util.Set;

/**
 * Data Transfer Object for creating new recipes.
 * @author Laura Bracher
 * @version 1.0
 * @since 19/01/26
 */

public class CreateRecipeRequest {

    /**
     * The title of the recipe, this field is required.
     */
    @NotBlank(message = "Title is required")
    private String title;

    /**
     * Brief description of the recipe
     */
    private String description;
    /**
     * Step-by-step cooking instructions for the recipe
     */
    private String instructions;
    /**
     * Preparation time in minutes
     */
    private Integer prepTime;
    /**
     * Cooking time in minutes
     */
    private Integer cookTime;
    /**
     * Number of servings the recipe yields
     */
    private Integer servings;
    /**
     * Favorite status of the recipe
     */
    private boolean favorite;
    /**
     * Set of category names associated with the recipe
     */
    private Set<String> categories = new HashSet<>();
    /**
     * Set of ingredients required for the recipe
     */
    private Set<RecipeIngredientDTO> ingredients = new HashSet<>();

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }

    public Integer getPrepTime() { return prepTime; }
    public void setPrepTime(Integer prepTime) { this.prepTime = prepTime; }

    public Integer getCookTime() { return cookTime; }
    public void setCookTime(Integer cookTime) { this.cookTime = cookTime; }

    public Integer getServings() { return servings; }
    public void setServings(Integer servings) { this.servings = servings; }

    public boolean isFavorite() { return favorite; }
    public void setFavorite(boolean favorite) { this.favorite = favorite; }

    public Set<String> getCategories() { return categories; }
    public void setCategories(Set<String> categories) { this.categories = categories; }

    public Set<RecipeIngredientDTO> getIngredients() { return ingredients; }
    public void setIngredients(Set<RecipeIngredientDTO> ingredients) { this.ingredients = ingredients; }
}