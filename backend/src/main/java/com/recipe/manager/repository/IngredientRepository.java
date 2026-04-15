// IngredientRepository.java - Add this method to your existing repository
package com.recipe.manager.repository;

import com.recipe.manager.model.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
    Optional<Ingredient> findByName(String name);

    // Add this method for searching
    List<Ingredient> findByNameContainingIgnoreCase(String keyword);
}