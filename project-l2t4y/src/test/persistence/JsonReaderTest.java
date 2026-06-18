package persistence;

import model.DrinkCollection;
import model.Drink;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
public class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            DrinkCollection dc = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyDrinkCollection() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyDrinkCollection.json");
        try {
            DrinkCollection dc = reader.read();
            assertEquals(0, dc.getAllDrinks().size());

        } catch (IOException e) {
            fail("Unable to read from file");
        }

    }

    @Test
    void testReaderGeneralDrinkCollection() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralDrinkCollection.json");
        try {
            DrinkCollection dc = reader.read();
            assertEquals(2, dc.getAllDrinks().size());
            Drink d1 = dc.getAllDrinks().get(0);
            Drink d2 = dc.getAllDrinks().get(1);

            checkDrink("Iced Matcha Latte", 7.0, "Starbucks", "2025-10-19", "Smooth and creamy.", true, 4, "Dark Green",
                    "Premium", "50%", "Regular", d1);
            checkDrink("Matcha Lemonade", 5.5, "JJ Bean", "2025-10-17", "Tangy and refreshing.", false, 3,
                    "Yellowish Green", "Normal", "75%", "Less Ice", d2);
        } catch (IOException e) {
            fail("Unable to read from file");
        }
    }

}
