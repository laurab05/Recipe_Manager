package com.recipe.manager.service;

import com.recipe.manager.dto.CreateRecipeRequest;
import com.recipe.manager.dto.RecipeDTO;
import com.recipe.manager.dto.RecipeIngredientDTO;
import com.recipe.manager.model.*;
import com.recipe.manager.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private IngredientRepository ingredientRepository;

    @Autowired
    private UserRepository userRepository;

    // ========== HELPER METHODEN ==========

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private void checkOwnership(Recipe recipe) {
        User currentUser = getCurrentUser();
        if (!recipe.getUser().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You don't have permission to access this recipe");
        }
    }

    private RecipeDTO convertToDTO(Recipe recipe) {
        RecipeDTO dto = new RecipeDTO();
        dto.setId(recipe.getId());
        dto.setTitle(recipe.getTitle());
        dto.setDescription(recipe.getDescription());
        dto.setInstructions(recipe.getInstructions());
        dto.setPrepTime(recipe.getPrepTime());
        dto.setCookTime(recipe.getCookTime());
        dto.setServings(recipe.getServings());
        dto.setFavorite(recipe.isFavorite());

        Set<String> categoryNames = recipe.getCategories().stream()
                .map(Category::getName)
                .collect(Collectors.toSet());
        dto.setCategories(categoryNames);

        Set<RecipeIngredientDTO> ingredientDTOs = recipe.getRecipeIngredients().stream()
                .map(ri -> new RecipeIngredientDTO(
                        ri.getIngredient().getName(),
                        ri.getIngredient().getUnit(),
                        ri.getQuantity()
                ))
                .collect(Collectors.toSet());
        dto.setIngredients(ingredientDTOs);

        return dto;
    }

    // ========== CRUD METHODEN ==========

    public List<RecipeDTO> getAllRecipes() {
        User currentUser = getCurrentUser();
        return recipeRepository.findByUserId(currentUser.getId()).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public RecipeDTO getRecipeById(Long id) {
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found with id: " + id));
        checkOwnership(recipe);
        return convertToDTO(recipe);
    }

    @Transactional
    public RecipeDTO createRecipe(CreateRecipeRequest request) {
        User currentUser = getCurrentUser();

        Recipe recipe = new Recipe();
        recipe.setTitle(request.getTitle());
        recipe.setDescription(request.getDescription());
        recipe.setInstructions(request.getInstructions());
        recipe.setPrepTime(request.getPrepTime());
        recipe.setCookTime(request.getCookTime());
        recipe.setServings(request.getServings());
        recipe.setFavorite(request.isFavorite());
        recipe.setUser(currentUser);

        Set<Category> categories = new HashSet<>();
        for (String categoryName : request.getCategories()) {
            Category category = categoryRepository.findByName(categoryName)
                    .orElseGet(() -> {
                        Category newCategory = new Category(categoryName);
                        return categoryRepository.save(newCategory);
                    });
            categories.add(category);
        }
        recipe.setCategories(categories);

        Recipe savedRecipe = recipeRepository.save(recipe);

        for (RecipeIngredientDTO ingredientDTO : request.getIngredients()) {
            Ingredient ingredient = ingredientRepository.findByName(ingredientDTO.getIngredientName())
                    .orElseGet(() -> {
                        Ingredient newIngredient = new Ingredient(
                                ingredientDTO.getIngredientName(),
                                ingredientDTO.getUnit()
                        );
                        return ingredientRepository.save(newIngredient);
                    });

            RecipeIngredient recipeIngredient = new RecipeIngredient(
                    savedRecipe,
                    ingredient,
                    ingredientDTO.getQuantity()
            );
            savedRecipe.getRecipeIngredients().add(recipeIngredient);
        }

        Recipe finalRecipe = recipeRepository.save(savedRecipe);
        return convertToDTO(finalRecipe);
    }

    @Transactional
    public RecipeDTO updateRecipe(Long id, CreateRecipeRequest request) {
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found with id: " + id));
        checkOwnership(recipe);

        recipe.setTitle(request.getTitle());
        recipe.setDescription(request.getDescription());
        recipe.setInstructions(request.getInstructions());
        recipe.setPrepTime(request.getPrepTime());
        recipe.setCookTime(request.getCookTime());
        recipe.setServings(request.getServings());
        recipe.setFavorite(request.isFavorite());

        Set<Category> categories = new HashSet<>();
        for (String categoryName : request.getCategories()) {
            Category category = categoryRepository.findByName(categoryName)
                    .orElseGet(() -> {
                        Category newCategory = new Category(categoryName);
                        return categoryRepository.save(newCategory);
                    });
            categories.add(category);
        }
        recipe.setCategories(categories);

        recipe.getRecipeIngredients().clear();

        for (RecipeIngredientDTO ingredientDTO : request.getIngredients()) {
            Ingredient ingredient = ingredientRepository.findByName(ingredientDTO.getIngredientName())
                    .orElseGet(() -> {
                        Ingredient newIngredient = new Ingredient(
                                ingredientDTO.getIngredientName(),
                                ingredientDTO.getUnit()
                        );
                        return ingredientRepository.save(newIngredient);
                    });

            RecipeIngredient recipeIngredient = new RecipeIngredient(
                    recipe,
                    ingredient,
                    ingredientDTO.getQuantity()
            );
            recipe.getRecipeIngredients().add(recipeIngredient);
        }

        Recipe updatedRecipe = recipeRepository.save(recipe);
        return convertToDTO(updatedRecipe);
    }

    public void deleteRecipe(Long id) {
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found with id: " + id));
        checkOwnership(recipe);
        recipeRepository.deleteById(id);
    }

    public List<RecipeDTO> getFavoriteRecipes() {
        User currentUser = getCurrentUser();
        return recipeRepository.findByUserIdAndFavoriteTrue(currentUser.getId()).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public RecipeDTO toggleFavorite(Long id) {
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found with id: " + id));
        checkOwnership(recipe);
        recipe.setFavorite(!recipe.isFavorite());
        Recipe updatedRecipe = recipeRepository.save(recipe);
        return convertToDTO(updatedRecipe);
    }

    public List<RecipeDTO> searchRecipes(String keyword) {
        User currentUser = getCurrentUser();
        return recipeRepository.findByUserIdAndTitleContainingIgnoreCase(currentUser.getId(), keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<RecipeDTO> getRecipesByCategory(Long categoryId) {
        User currentUser = getCurrentUser();
        categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));
        List<Recipe> recipes = recipeRepository.findByUserIdAndCategoriesId(currentUser.getId(), categoryId);
        return recipes.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<RecipeDTO> filterRecipesByIngredients(List<String> ingredients) {
        if (ingredients == null || ingredients.isEmpty()) {
            return getAllRecipes();
        }
        User currentUser = getCurrentUser();
        List<Recipe> userRecipes = recipeRepository.findByUserId(currentUser.getId());
        return userRecipes.stream()
                .filter(recipe -> containsAllIngredients(recipe, ingredients))
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private boolean containsAllIngredients(Recipe recipe, List<String> ingredientNames) {
        Set<String> recipeIngredientNames = recipe.getRecipeIngredients().stream()
                .map(ri -> ri.getIngredient().getName().toLowerCase())
                .collect(Collectors.toSet());

        return ingredientNames.stream()
                .map(String::toLowerCase)
                .allMatch(recipeIngredientNames::contains);
    }

    public RecipeDTO getRandomRecipe() {
        User currentUser = getCurrentUser();
        List<Recipe> userRecipes = recipeRepository.findByUserId(currentUser.getId());
        if (userRecipes.isEmpty()) {
            throw new RuntimeException("No recipes found");
        }
        int randomIndex = (int) (Math.random() * userRecipes.size());
        return convertToDTO(userRecipes.get(randomIndex));
    }
}