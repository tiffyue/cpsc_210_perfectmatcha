package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Drink;

@ExcludeFromJacocoGeneratedReport
public class JsonTest {
    protected void checkDrink(String name, double price, String location, String date,
            String comments, boolean favorite, int rating, String color,
            String ceremonialGrade, String sugarLevel, String iceLevel, Drink drink) {

        assertEquals(name, drink.getName());
        assertEquals(price, drink.getPrice());
        assertEquals(location, drink.getLocation());
        assertEquals(LocalDate.parse(date), drink.getDate());
        assertEquals(comments, drink.getComments());
        assertEquals(favorite, drink.isFavorite());
        assertEquals(rating, drink.getRating());
        assertEquals(color, drink.getColor());
        assertEquals(ceremonialGrade, drink.getCeremonialGrade());
        assertEquals(sugarLevel, drink.getSugarLevel());
        assertEquals(iceLevel, drink.getIceLevel());
    }

}
