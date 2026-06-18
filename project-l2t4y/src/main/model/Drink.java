package model;

import java.time.LocalDate;
import org.json.JSONObject;

import persistence.Writable;

// Represents a matcha drink having a name, price, location, date, comments,
// favorite status, rating, color, ceremonial grade, and sugar + ice level. 
public class Drink implements Writable {
    private String name;
    private double price;
    private String location;
    private LocalDate date;
    private String comments;
    private boolean favorite;
    private int rating;
    private String color;
    private String ceremonialGrade;
    private String sugarLevel;
    private String iceLevel;

    // REQUIRES:: name has a non-zero length
    // EFFECTS: Constructs a new matcha drink with the name, price, location, and
    // date.
    // defaults to zero (stars), no comments, and not marked as favorite.
    public Drink(String name, double price, String location, LocalDate date, String comments, boolean favorite,
            int rating, String color, String ceremonialGrade, String sugarLevel, String iceLevel) {
        this.name = name;
        this.price = price;
        this.location = location;
        this.date = date;
        this.comments = comments;
        this.favorite = favorite;
        this.rating = rating;
        this.color = color;
        this.ceremonialGrade = ceremonialGrade;
        this.sugarLevel = sugarLevel;
        this.iceLevel = iceLevel;
    }

    // MODIFIES: this
    // REQUIRES: marks matcha drink as a favorite
    public void markFavorite() {
        this.favorite = true;
    }

    // MODIFIES: this
    // REQUIRES: unmark matcha drink as a favorite
    public void unmarkFavorite() {
        this.favorite = false;
    }

    // REQUIRES: rating >= 1 && rating <= 5
    // MODIFIES: this
    // EFFECTS: sets rating of matcha drink based on given value from a scale of 1 -
    // 5 stars.
    // If given value is outside this range, rating will not change
    public void rateDrink(int rating) {
        if (rating >= 1 && rating <= 5) {
            this.rating = rating;
        }

    }

    // EFFECTS: returns true if drink has been given a rating > 0
    public boolean hasRating() {
        return rating > 0;
    }

    // EFFECTS: returns true if comments are non-empty
    public boolean hasComments() {
        return (!comments.isEmpty());
    }

    // getters

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getLocation() {
        return location;
    }

    public LocalDate getDate() {
        return date;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public int getRating() {
        return rating;
    }

    public String getComments() {
        return comments;
    }

    public String getColor() {
        return color;
    }

    public String getCeremonialGrade() {
        return ceremonialGrade;
    }

    public String getSugarLevel() {
        return sugarLevel;
    }

    public String getIceLevel() {
        return iceLevel;
    }

    // setters

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setCeremonialGrade(String ceremonialGrade) {
        this.ceremonialGrade = ceremonialGrade;
    }

    public void setSugarLevel(String sugarLevel) {
        this.sugarLevel = sugarLevel;
    }

    public void setIceLevel(String iceLevel) {
        this.iceLevel = iceLevel;
    }

    @Override
    // EFFECTS: returns matcha drink as JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("price", price);
        json.put("location", location);
        json.put("date", date.toString());
        json.put("comments", comments);
        json.put("favorite", favorite);
        json.put("rating", rating);
        json.put("color", color);
        json.put("ceremonialGrade", ceremonialGrade);
        json.put("sugarLevel", sugarLevel);
        json.put("iceLevel", iceLevel);

        return json;
    }

}
