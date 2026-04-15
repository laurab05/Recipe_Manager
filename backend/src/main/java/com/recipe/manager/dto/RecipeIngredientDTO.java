package com.recipe.manager.dto;

public class RecipeIngredientDTO {
    private String ingredientName;
    private String unit;
    private Double quantity;

    /**
     * Data Transfer Object for recipe ingredients
     * @author Laura Bracher
     * @version 1.0
     * @since 19/01/26
     */
    public RecipeIngredientDTO() {}

    /**
     * Name of the ingredient,
     * Measurement unit for the ingredient,
     * Quantity of the ingredient needed.
     * @param ingredientName
     * @param unit
     * @param quantity
     */
    public RecipeIngredientDTO(String ingredientName, String unit, Double quantity) {
        this.ingredientName = ingredientName;
        this.unit = unit;
        this.quantity = quantity;
    }

    public String getIngredientName() { return ingredientName; }
    public void setIngredientName(String ingredientName) { this.ingredientName = ingredientName; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public Double getQuantity() { return quantity; }
    public void setQuantity(Double quantity) { this.quantity = quantity; }
}