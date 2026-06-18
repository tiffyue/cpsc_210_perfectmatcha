package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represents a Matcha Drink collection that has a collection of drinks which
// can be edited and retrieved by specification.  
public class DrinkCollection implements Writable {
    private List<Drink> drinks;

    // EFFECTS: Construct an empty list of matcha drinks
    public DrinkCollection() {
        this.drinks = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds a new matcha drink to the collection of drinks;
    // if drink newly added, returns true. returns false otherwise
    public boolean addDrink(Drink drink) {
        if (!drinks.contains(drink)) {
            drinks.add(drink);
            return true;
        }
        return false;
    }

    // MODIFIES: this
    // EFFECTS: removes a matcha drink from the collection of drinks;
    // if drink was present and removed, returns true. returns false otherwise
    // return false
    public boolean removeDrink(Drink drink) {
        if (drinks.contains(drink)) {
            drinks.remove(drink);
            return true;
        }
        return false;
    }

    // EFFECTS: returns list of all drinks in the drink collection;
    // returns an empty list if no drinks found in collection
    public List<Drink> getAllDrinks() {
        return drinks;
    }

    // REQUIRES: name is case sensitive
    // EFFECTS: gets a matcha drink in the drink collection by given name;
    // if drink does not exist, return null
    public Drink getDrinkByName(String name) {
        for (Drink d : drinks) {
            if (d.getName().equals(name)) {
                return d;
            }
        }
        return null;
    }

    // EFFECTS: return matcha drinks in the drink collection that are marked as
    // 'favorite';
    // return an empty list if no favorite drinks are in drink collection
    public List<Drink> getFavoriteDrinks() {
        List<Drink> favoriteDrinks = new ArrayList<>();
        for (Drink d : drinks) {
            if (d.isFavorite()) {
                favoriteDrinks.add(d);
            }

        }
        return favoriteDrinks;
    }

    @Override
    // EFFECTS: returns this DrinkCollection as a JSON array
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("drinks", drinksToJson());

        return json;
    }

    // EFFECTS: returns drinks in this matcha drink collection as a JSON array
    private JSONArray drinksToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Drink d : drinks) {
            jsonArray.put(d.toJson());
        }

        return jsonArray;
    }

}
