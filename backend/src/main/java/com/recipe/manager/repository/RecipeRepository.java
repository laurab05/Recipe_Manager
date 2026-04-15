package com.recipe.manager.repository;

import com.recipe.manager.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    List<Recipe> findByFavoriteTrue();
    List<Recipe> findByTitleContainingIgnoreCase(String keyword);
    List<Recipe> findByUserId(Long userId);
    List<Recipe> findByUserIdAndFavoriteTrue(Long userId);
    List<Recipe> findByCategoriesId(Long categoryId);
    List<Recipe> findByUserIdAndCategoriesId(Long userId, Long categoryId);
    List<Recipe> findByUserIdAndTitleContainingIgnoreCase(Long userId, String keyword);
}