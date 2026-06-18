package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestDrinkCollection {
    private DrinkCollection testDrinkCollection;
    private Drink drink1;
    private Drink drink2;
    private LocalDate date;

    @BeforeEach
    public void runBefore() {
        testDrinkCollection = new DrinkCollection();
        drink1 = new Drink("Strawberry Matcha Latte", 6, "CowDog", date,
                "", false, 0, "Medium Green", "N/A", "50%", "Light");
        drink2 = new Drink("Matcha Frappe", 7, "Starbucks", date,
                "", false, 0, "Light Green", "N/A", "100%", "Medium");
    }

    @Test
    public void testConstructor() {
        assertTrue(testDrinkCollection.getAllDrinks().isEmpty());
        assertEquals(0, testDrinkCollection.getAllDrinks().size());
    }

    @Test
    public void testAddDrink() {
        testDrinkCollection.addDrink(drink1);
        assertEquals(1, testDrinkCollection.getAllDrinks().size());
        assertEquals(drink1, testDrinkCollection.getAllDrinks().get(0));
        assertFalse(testDrinkCollection.addDrink(drink1));
        assertFalse(testDrinkCollection.addDrink(drink1));
        assertEquals(1, testDrinkCollection.getAllDrinks().size());
        assertEquals(drink1, testDrinkCollection.getAllDrinks().get(0));
    }

    @Test
    public void testAddMultipleDrinks() {
        testDrinkCollection.addDrink(drink1);
        testDrinkCollection.addDrink(drink2);
        assertEquals(2, testDrinkCollection.getAllDrinks().size());
        assertEquals(drink1, testDrinkCollection.getAllDrinks().get(0));
        assertEquals(drink2, testDrinkCollection.getAllDrinks().get(1));
        assertFalse(testDrinkCollection.addDrink(drink1));
        assertFalse(testDrinkCollection.addDrink(drink2));
        assertFalse(testDrinkCollection.addDrink(drink1));
        assertFalse(testDrinkCollection.addDrink(drink2));
        assertEquals(2, testDrinkCollection.getAllDrinks().size());
        assertEquals(drink1, testDrinkCollection.getAllDrinks().get(0));
        assertEquals(drink2, testDrinkCollection.getAllDrinks().get(1));

    }

    @Test
    public void testRemoveDrink() {
        testDrinkCollection.addDrink(drink1);
        assertEquals(1, testDrinkCollection.getAllDrinks().size());
        assertEquals(drink1, testDrinkCollection.getAllDrinks().get(0));
        assertTrue(testDrinkCollection.removeDrink(drink1));
        assertEquals(0, testDrinkCollection.getAllDrinks().size());

    }

    @Test
    public void testRemoveMultipleDrinks() {
        testDrinkCollection.addDrink(drink1);
        testDrinkCollection.addDrink(drink2);
        assertEquals(2, testDrinkCollection.getAllDrinks().size());
        assertEquals(drink1, testDrinkCollection.getAllDrinks().get(0));
        assertEquals(drink2, testDrinkCollection.getAllDrinks().get(1));
        testDrinkCollection.removeDrink(drink1);
        assertEquals(1, testDrinkCollection.getAllDrinks().size());
        assertEquals(drink2, testDrinkCollection.getAllDrinks().get(0));
        testDrinkCollection.removeDrink(drink2);
        assertEquals(0, testDrinkCollection.getAllDrinks().size());

    }

    @Test
    public void testRemoveDrinkOutOfBounds() {
        testDrinkCollection.addDrink(drink1);
        assertEquals(1, testDrinkCollection.getAllDrinks().size());
        assertEquals(drink1, testDrinkCollection.getAllDrinks().get(0));
        assertTrue(testDrinkCollection.removeDrink(drink1));
        assertEquals(0, testDrinkCollection.getAllDrinks().size());
        assertFalse(testDrinkCollection.removeDrink(drink1));

    }

    @Test
    public void testGetDrinkByName() {
        testDrinkCollection.addDrink(drink1);
        testDrinkCollection.addDrink(drink2);
        assertEquals(drink1, testDrinkCollection.getDrinkByName("Strawberry Matcha Latte"));
        assertEquals(drink2, testDrinkCollection.getDrinkByName("Matcha Frappe"));
    }

    @Test
    public void testGetDrinkByNameNotFound() {
        testDrinkCollection.addDrink(drink1);
        testDrinkCollection.addDrink(drink2);
        assertEquals(2, testDrinkCollection.getAllDrinks().size());
        assertTrue(testDrinkCollection.getAllDrinks().contains(drink1));
        assertTrue(testDrinkCollection.getAllDrinks().contains(drink2));
    }

    @Test
    public void testGetFavoriteDrinks() {
        drink1.markFavorite();
        drink2.markFavorite();
        testDrinkCollection.addDrink(drink1);
        testDrinkCollection.addDrink(drink2);

        List<Drink> favoriteDrinks = testDrinkCollection.getFavoriteDrinks();
        assertEquals(2, favoriteDrinks.size());
        assertEquals(drink1, favoriteDrinks.get(0));
        assertEquals(drink2, favoriteDrinks.get(1));
        assertTrue(favoriteDrinks.contains(drink1));
        assertTrue(favoriteDrinks.contains(drink2));

    }

}
