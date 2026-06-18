// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.Drink;
import model.DrinkCollection;

// Represents a reader that reads DrinkCollection from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads DrinkCollection from file and returns it;
    // throws IOException if an error occurs reading data from file
    public DrinkCollection read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseWorkRoom(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses DrinkCollection from JSON object and returns it
    private DrinkCollection parseWorkRoom(JSONObject jsonObject) {
        DrinkCollection dc = new DrinkCollection();
        addDrinks(dc, jsonObject);
        return dc;
    }

    // MODIFIES: dc
    // EFFECTS: parses drinks from JSON object and adds them to workroom
    private void addDrinks(DrinkCollection dc, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("drinks");
        for (Object json : jsonArray) {
            JSONObject nextDrink = (JSONObject) json;
            addDrink(dc, nextDrink);
        }
    }

    // MODIFIES: dc
    // EFFECTS: parses thingy from JSON object and adds it to workroom
    private void addDrink(DrinkCollection dc, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        double price = jsonObject.getDouble("price");
        String location = jsonObject.getString("location");
        LocalDate date = LocalDate.parse(jsonObject.getString("date"));
        String comments = jsonObject.getString("comments");
        boolean favorite = jsonObject.getBoolean("favorite");
        int rating = jsonObject.getInt("rating");
        String color = jsonObject.getString("color");
        String ceremonialGrade = jsonObject.getString("ceremonialGrade");
        String sugarLevel = jsonObject.getString("sugarLevel");
        String iceLevel = jsonObject.getString("iceLevel");

        Drink drink = new Drink(name, price, location, date, comments, favorite, rating,
                color, ceremonialGrade, sugarLevel, iceLevel);
        dc.addDrink(drink);
    }

}
