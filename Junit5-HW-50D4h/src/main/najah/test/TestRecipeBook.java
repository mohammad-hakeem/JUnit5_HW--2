package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;

@DisplayName("Recipe Book Tests")
public class TestRecipeBook {

    RecipeBook book;
    Recipe recipe;

    @BeforeEach
    void setUp() {
        book = new RecipeBook();
        recipe = new Recipe();
        recipe.setName("Mocha");
    }

    @Test
    @DisplayName("Add recipe successfully")
    void testAddRecipeSuccessfully() {
        assertTrue(book.addRecipe(recipe));
    }

    @Test
    @DisplayName("Do not allow duplicate recipe")
    void testAddDuplicateRecipe() {
        book.addRecipe(recipe);

        Recipe another = new Recipe();
        another.setName("Mocha");

        assertFalse(book.addRecipe(another));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Latte", "Espresso", "Cappuccino"})
    @DisplayName("Add different recipe names successfully")
    void testAddRecipeParameterized(String name) {
        Recipe r = new Recipe();
        r.setName(name);
        assertTrue(book.addRecipe(r));
    }

    @Test
    @DisplayName("Delete existing recipe successfully")
    void testDeleteExistingRecipe() {
        book.addRecipe(recipe);
        assertEquals("Mocha", book.deleteRecipe(0));
    }

    @Test
    @DisplayName("Return null when deleting non existing recipe")
    void testDeleteNonExistingRecipe() {
        assertNull(book.deleteRecipe(0));
    }

    @Test
    @DisplayName("Edit existing recipe successfully")
    void testEditExistingRecipe() {
        book.addRecipe(recipe);

        Recipe newRecipe = new Recipe();
        newRecipe.setName("Latte");

        assertEquals("Mocha", book.editRecipe(0, newRecipe));
    }

    @Test
    @DisplayName("Return null when editing non existing recipe")
    void testEditNonExistingRecipe() {
        Recipe newRecipe = new Recipe();
        newRecipe.setName("Latte");

        assertNull(book.editRecipe(0, newRecipe));
    }

    @Test
    @DisplayName("Get recipes array successfully")
    void testGetRecipes() {
        assertNotNull(book.getRecipes());
        assertEquals(4, book.getRecipes().length);
    }

    @Test
    @Timeout(1)
    @DisplayName("Recipe operations should finish within one second")
    void testRecipeBookTimeout() {
        assertTrue(book.addRecipe(recipe));
    }
}