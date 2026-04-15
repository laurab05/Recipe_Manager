package com.recipe.manager.model;

import javax.persistence.*;

/**
 * Entity class representing the relationship between a recipe and an ingredient.
 *
 * @author Laura Bracher
 * @version 1.0
 * @since 19/01/26
 */
@Entity
@Table(name = "recipe_ingredients")
public class RecipeIngredient {

    /**
     * Unique identifier for the recipe-ingredient relationship
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The recipe that required this ingredient
     */
    @ManyToOne
    @JoinColumn(name = "recipe_id", nullable = false)
    private Recipe recipe;

    /**
     * The ingredient required by the recipe
     */
    @ManyToOne
    @JoinColumn(name = "ingredient_id", nullable = false)
    private Ingredient ingredient;

    /**
     * Quantity of the ingredient required for the recipe
     */
    private Double quantity;

    /**
     * Default constructor
     */
    public RecipeIngredient() {}

    /**
     * Constructor with all fields
     * @param recipe
     * @param ingredient
     * @param quantity
     */
    public RecipeIngredient(Recipe recipe, Ingredient ingredient, Double quantity) {
        this.recipe = recipe;
        this.ingredient = ingredient;
        this.quantity = quantity;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Recipe getRecipe() { return recipe; }
    public void setRecipe(Recipe recipe) { this.recipe = recipe; }

    public Ingredient getIngredient() { return ingredient; }
    public void setIngredient(Ingredient ingredient) { this.ingredient = ingredient; }

    public Double getQuantity() { return quantity; }
    public void setQuantity(Double quantity) { this.quantity = quantity; }
}