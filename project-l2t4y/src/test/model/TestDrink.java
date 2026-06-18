package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestDrink {
    private Drink testDrink;
    private LocalDate date;

    @BeforeEach
    void runBefore() {
        testDrink = new Drink("Matcha Latte", 7, "Chatime", date, 
        "", false, 0, "Dark Green", "Premium", "50%", "Light");
    }

    @Test
    void testConstructor() {
        assertEquals("Matcha Latte", testDrink.getName());
        assertEquals(7, testDrink.getPrice());
        assertEquals("Chatime", testDrink.getLocation());
        assertEquals(date, testDrink.getDate());
        assertEquals("", testDrink.getComments());
        assertFalse(testDrink.hasComments());
        assertFalse(testDrink.isFavorite());
        assertEquals(0, testDrink.getRating());
        assertFalse(testDrink.hasRating());
        assertEquals("Dark Green", testDrink.getColor());
        assertEquals("Premium", testDrink.getCeremonialGrade());
        assertEquals("50%", testDrink.getSugarLevel());
        assertEquals("Light", testDrink.getIceLevel());
        
    }

    @Test 
    void testMarkAsFavorite() {
        testDrink.markFavorite();
        assertTrue(testDrink.isFavorite());
    }

    @Test 
    void testMarkAsFavoriteMultipleTimes() {
        testDrink.markFavorite();
        assertTrue(testDrink.isFavorite());
        testDrink.markFavorite();
        assertTrue(testDrink.isFavorite());
    }

    @Test 
    void testUnmarkAsFavorite() {
        testDrink.unmarkFavorite();
        assertFalse(testDrink.isFavorite());
    }

    @Test 
    void testUnmarkAsFavoriteMultipleTimes() {
        testDrink.unmarkFavorite();
        assertFalse(testDrink.isFavorite());
        testDrink.unmarkFavorite();
        assertFalse(testDrink.isFavorite());
    }

    @Test
    void testFavoriteStatusToggle() {
        testDrink.markFavorite();
        assertTrue(testDrink.isFavorite());
        testDrink.unmarkFavorite();
        assertFalse(testDrink.isFavorite());
        testDrink.markFavorite();
        assertTrue(testDrink.isFavorite());
    }

    @Test
    void testRateDrinks() {
        testDrink.rateDrink(3);
        assertEquals(3, testDrink.getRating());
        assertTrue(testDrink.hasRating());

    }

    @Test
    void testRateDrinksMultipleTimes() {
        testDrink.rateDrink(3);
        assertEquals(3, testDrink.getRating());
        assertTrue(testDrink.hasRating());
        testDrink.rateDrink(4);
        assertEquals(4, testDrink.getRating());
        assertTrue(testDrink.hasRating());

    }

    @Test
    void testRateDrinksBoundary() {
        testDrink.rateDrink(1);
        assertEquals(1, testDrink.getRating());
        assertTrue(testDrink.hasRating());
        testDrink.rateDrink(5);
        assertEquals(5, testDrink.getRating());
        assertTrue(testDrink.hasRating());

    }

    @Test
    void testRateDrinksOutofBounds() {
        testDrink.rateDrink(0);
        assertEquals(0, testDrink.getRating());
        assertFalse(testDrink.hasRating());
        testDrink.rateDrink(6);
        assertEquals(0, testDrink.getRating());
        assertFalse(testDrink.hasRating());
    }

    @Test 
    void testChangeStandardInformation() {
        LocalDate newDate = LocalDate.of(2025, 1, 1);
        testDrink.setName("Ube Matcha Latte");
        testDrink.setPrice(8);
        testDrink.setLocation("Blenz Coffee");
        testDrink.setDate(newDate);

        assertEquals("Ube Matcha Latte", testDrink.getName());
        assertEquals(8, testDrink.getPrice());
        assertEquals("Blenz Coffee", testDrink.getLocation());
        assertEquals(newDate, testDrink.getDate());
        assertFalse(testDrink.hasRating());
        assertFalse(testDrink.hasComments());
        assertFalse(testDrink.isFavorite());

    }

    @Test
    void testComment() {
        testDrink.setComments("Very yummy! Smooth taste and strong flavors.");
        assertTrue(testDrink.hasComments());
        assertEquals("Very yummy! Smooth taste and strong flavors.", 
                testDrink.getComments());
    }

    @Test 
    void testChangeOptionalInformation() {
        testDrink.setColor("Light Green");
        testDrink.setCeremonialGrade("Standard");
        testDrink.setSugarLevel("30%");
        testDrink.setIceLevel("Medium");

        assertEquals("Light Green", testDrink. getColor());
        assertEquals("Standard", testDrink.getCeremonialGrade());
        assertEquals("30%", testDrink.getSugarLevel());
        assertEquals("Medium", testDrink.getIceLevel());
    }


}