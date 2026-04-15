package com.recipe.manager.model;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * Entity class representing an ingredient
 *
 * @author Laura Bracher
 * @version 1.0
 * @since 19/01/26
 */
@Entity
@Table(name = "ingredients")
public class Ingredient {

    /**
     * Unique identifier for the ingredient
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Name of the ingredient
     */
    @Column(unique = true, nullable = false)
    /**
     * Validation annotations for error responses
     */
    @NotBlank(message = "Ingredient name is required")
    @Size(min = 2, max = 100, message = "Ingredient name must be between 2-100 characters")
    private String name;

    /**
     * Measurement unit for the ingredient
     */
    private String unit;

    /**
     * Defualt constructor
     */
    public Ingredient() {}

    /**
     * Constructor with ingredient name and unit
     * @param name
     * @param unit
     */
    public Ingredient(String name, String unit) {
        this.name = name;
        this.unit = unit;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
}