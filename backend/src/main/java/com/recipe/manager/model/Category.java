package com.recipe.manager.model;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * Entity class representing a recipe category,
 * used to organize and classify recipes
 *
 * @author Laura Bracher
 * @version 1.0
 * @since 19/01/26
 */

@Entity
@Table(name = "categories")
public class Category {

    /**
     * Unique identifier for the category
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Name of the category
     */
    @Column(unique = true, nullable = false)

    /**
     * Validation annotations for error responses
     */
    @NotBlank(message = "Category name is required")
    @Size(min = 2, max = 50, message = "Category name must be between 2-50 characters")
    private String name;

    /**
     * Default constructor
     */
    public Category() {}

    /**
     * Constructor with category anme
     * @param name
     */
    public Category(String name) {
        this.name = name;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}