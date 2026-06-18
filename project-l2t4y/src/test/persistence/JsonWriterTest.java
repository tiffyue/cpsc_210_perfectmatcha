package persistence;

import static org.junit.Assert.assertEquals;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Drink;
import model.DrinkCollection;
import java.time.LocalDate;
import java.util.List;

@ExcludeFromJacocoGeneratedReport
public class JsonWriterTest extends JsonTest {
    LocalDate date = LocalDate.parse("2025-10-20");

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyDrinkCollection() {
        try {
            DrinkCollection dc = new DrinkCollection();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyDrinkCollection.json");
            writer.open();
            writer.write(dc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyDrinkCollection.json");
            dc = reader.read();
            assertEquals(0, dc.getAllDrinks().size());

        } catch (IOException e) {
            System.out.println("The exception was not suppoed to be thrown.");
        }
    }

    @Test
    void testWriterGeneralDrinkCollection() {
        try {
            DrinkCollection dc = new DrinkCollection();
            Drink drink1 = new Drink("Lavender Matcha Latte", 6.7, "Blenz Coffee", date, "Smooth and sweet.", true, 5,
                    "Light Green and Purple", "Premium", "30%", "Regular");
            Drink drink2 = new Drink("Matcha Latte", 4.5, "Blue Chip", date, "Smooth and thick.", false, 3,
                    "Dark Green", "Normal", "50%", "Less Ice");
            dc.addDrink(drink1);
            dc.addDrink(drink2);
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralDrinkCollection.json");
            writer.open();
            writer.write(dc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralDrinkCollection.json");
            dc = reader.read();
            List<Drink> drinks = dc.getAllDrinks();
            assertEquals(2, drinks.size());
            checkDrink("Lavender Matcha Latte", 6.7, "Blenz Coffee", "2025-10-20", "Smooth and sweet.", true, 5,
                    "Light Green and Purple", "Premium", "30%", "Regular", drink1);
            checkDrink("Matcha Latte", 4.5, "Blue Chip", "2025-10-20", "Smooth and thick.", false, 3,
                    "Dark Green", "Normal", "50%", "Less Ice", drink2);

        } catch (IOException e) {
            System.out.println("The exception was not suppoed to be thrown.");
        }
    }

}
