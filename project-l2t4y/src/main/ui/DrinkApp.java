package ui;

import model.Drink;
import model.DrinkCollection;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

// A matcha drink application that allows you to update and view their matcha drink collection
@ExcludeFromJacocoGeneratedReport
public class DrinkApp {
    private static final String JSON_STORE = "./data/drinkcollection.json";
    private DrinkCollection drinkCollection;
    private Scanner scanner;
    private boolean isProgramRunning;
    private JsonReader jsonReader;
    private JsonWriter jsonWriter;

    // EFFECTS: create an instance of the DrinkApp console UI application
    public DrinkApp() throws FileNotFoundException {
        init();

        printDivider();
        System.out.println("PerfectMatcha! Track your matcha drink experience.");
        printDivider();

        while (this.isProgramRunning) {
            handleMenu();
        }
    }

    // MODIFIES: this
    // EFFECTS: initializes the app with default values of DrinksCollection
    public void init() {
        this.drinkCollection = new DrinkCollection();
        this.scanner = new Scanner(System.in);
        this.isProgramRunning = true;
        jsonReader = new JsonReader(JSON_STORE);
        jsonWriter = new JsonWriter(JSON_STORE);

    }

    // EFFECTS: displays the process inputs for the main menu
    public void handleMenu() {
        displayMenu();
        String input = this.scanner.nextLine();
        processCommands(input);
    }

    // EFFECTS: displays list of commands that can be used in the main menu
    public void displayMenu() {
        System.out.println("What would you like to do?\n");
        System.out.println("a: Add a new Matcha Drink");
        System.out.println("r: Remove a Matcha Drink");
        System.out.println("v: View all Matcha Drinks");
        System.out.println("d: View details Matcha Drink");
        System.out.println("f: View favorite Drinks");
        System.out.println("s: Rate Matcha Drink");
        System.out.println("t: Save Matcha Drink from file");
        System.out.println("l: Load Matcha Drink from file");
        System.out.println("x: Exit PerfectMatcha!");
    }

    // EFFECTS: processes the user's input in the main menu
    public void processCommands(String input) {
        printDivider();
        switch (input) {
            case "a":
            case "r":
            case "s":
                handleCreationCommands(input);
                break;
            case "v":
            case "d":
            case "f":
                handleViewingCommands(input);
                break;
            case "l":
            case "t":
                handlePersistenceCommands(input);
                break;
            case "x":
                quitApp();
                break;
            default:
                System.out.println("Input not recognized. Please try again.");
        }
    }

    // EFFECTS: handles commands related to creating/removing/rating matcha drinks
    private void handleCreationCommands(String input) {
        switch (input) {
            case "a":
                addNewDrink();
                break;
            case "r":
                removeDrink();
                break;
            case "s":
                rateDrink();
                break;
        }
    }

    // EFFECTS: handles commands related to viewing matcha drinks
    private void handleViewingCommands(String input) {
        switch (input) {
            case "v":
                viewAllDrinks();
                break;
            case "d":
                viewDrinkDetails();
                break;
            case "f":
                viewFavoriteDrinks();
                break;

        }
    }

    // EFFECTS: handles commands related to viewing matcha drinks
    private void handlePersistenceCommands(String input) {
        switch (input) {
            case "l":
                loadDrinkCollection();
                break;
            case "t":
                saveDrinkCollection();
                break;

        }
    }

    // EFFECTS: initialize matcha drink details and returns a new Drink object
    // with given information
    public Drink drinkCollectionValues() {
        System.out.println("Enter the matcha drink's name:");
        String name = this.scanner.nextLine();

        System.out.println("\nEnter the matcha drink's price:");
        double price = this.scanner.nextDouble();
        this.scanner.nextLine();

        System.out.println("\nEnter the store/location:");
        String location = this.scanner.nextLine();

        System.out.println("\nEnter a review of the matcha drink:");
        String comments = this.scanner.nextLine();

        System.out.println("\nIs this a favorite matcha drink? (yes/no):");
        String favInput = this.scanner.nextLine();
        boolean favorite = favInput.equals("yes");

        System.out.println("\nEnter the color of the matcha drink:");
        String color = this.scanner.nextLine();

        System.out.println("\nEnter the ceremonial grade of the matcha drink:");
        String ceremonialGrade = this.scanner.nextLine();

        System.out.println("\nEnter the sugar level of the matcha drink:");
        String sugarLevel = this.scanner.nextLine();

        System.out.println("\nEnter the ice level of the matcha drink:");
        String iceLevel = this.scanner.nextLine();

        return new Drink(name, price, location, LocalDate.now(), comments, favorite,
                0, color, ceremonialGrade, sugarLevel, iceLevel);

    }

    // MODIFIES: this
    // EFFECTS: adds a drink in the list of matcha drink collection
    public void addNewDrink() {
        Drink drink = drinkCollectionValues();

        if (drinkCollection.addDrink(drink)) {
            System.out.println("New Matcha drink successfully added!");
        } else {
            System.out.println("Invalid input! Matcha drink already exists in Collection.");
        }

    }

    // MODIFIES: this
    // EFFECTS: removes a drink in the list of matcha drink collection
    public void removeDrink() {
        System.out.println("Enter the name of the matcha drink you want to remove:");
        String name = this.scanner.nextLine();

        Drink drink = drinkCollection.getDrinkByName(name);

        if (drink != null) {
            drinkCollection.removeDrink(drink);
            System.out.println("Matcha drink is successfully removed from collection.");
        } else {
            System.out.println("Matcha drink not found in the collection.");
        }

    }

    // EFFECTS: views all matcha drinks in the collection; short description
    public void viewAllDrinks() {
        List<Drink> drinks = drinkCollection.getAllDrinks();

        if (drinks.isEmpty()) {
            System.out.println("No matcha drinks found in the collection!");
            return;
        }

        for (Drink d : drinks) {
            System.out.println("- " + d.getName() + " ($" + d.getPrice() + ") from " + d.getLocation());
        }

    }

    // EFFECTS: displays favorite matcha drinks; short description
    public void viewFavoriteDrinks() {
        List<Drink> favoriteDrinks = drinkCollection.getFavoriteDrinks();

        if (favoriteDrinks.isEmpty()) {
            System.out.println("Favorite collection has no matcha drinks yet!");
            return;
        }

        for (Drink f : favoriteDrinks) {
            System.out.println("- " + f.getName() + " ($" + f.getPrice() + ") from " + f.getLocation());
        }

    }

    // MODIFIES: this
    // EFFECTS: allow users to rate matcha drink by name
    public void rateDrink() {
        System.out.println("Enter the name of the matcha drink to rate:");
        String name = scanner.nextLine();
        Drink toRate = drinkCollection.getDrinkByName(name);

        if (toRate == null) {
            System.out.println("No matcha drinks found in the collection!");
            return;
        }

        System.out.println("Enter the rating on a scale of 1-5 stars:");
        int rating = scanner.nextInt();
        scanner.nextLine();

        toRate.rateDrink(rating);

        if (rating < 1 || rating > 5) {
            System.out.println("Error! Invalid rating input (must be 1-5 stars).");
        } else {
            System.out.println(toRate.getName() + " received " + rating + " stars!");
        }

    }

    // EFFECTS: displays selected matcha drink by name and view information in
    // detail
    public void viewDrinkDetails() {
        System.out.println("Enter the name of the matcha drink you want to view:");
        String name = scanner.nextLine();
        Drink drink = drinkCollection.getDrinkByName(name);

        if (drink == null) {
            System.out.println("Matcha drink not found in the collection.");
            return;
        }

        printDivider();
        System.out.println("Matcha Drink: " + drink.getName());
        System.out.println("Price: $" + drink.getPrice());
        System.out.println("Store/Location: " + drink.getLocation());
        System.out.println("Date added: " + drink.getDate());
        System.out.println("Favorite: " + drink.isFavorite());
        System.out.println("Rating: " + drink.getRating());
        System.out.println("Color: " + drink.getColor());
        System.out.println("Ceremonial Grade: " + drink.getCeremonialGrade());
        System.out.println("Sugar Level: " + drink.getSugarLevel());
        System.out.println("Ice Level: " + drink.getIceLevel());
        System.out.println("Comments: " + drink.getComments());

    }

    // MODIFIES: this
    // EFFECTS: quits the program
    public void quitApp() {
        System.out.println("Thank you for using PerfectMatcha! :D");
        System.out.println("See you soon!");
        this.isProgramRunning = false;
    }

    // EFFECTS: prints a line divider
    public void printDivider() {
        System.out.println("------------------------------------");
    }

    // MODIFIES: this
    // EFFECTS: loads DrinkCollection from file
    private void loadDrinkCollection() {
        try {
            drinkCollection = jsonReader.read();
            System.out.println("Loaded matcha drinks from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("PerfectMatcha! is unable to read from file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // Effects: saves DrinkCollection from file
    private void saveDrinkCollection() {
        try {
            jsonWriter.open();
            jsonWriter.write(drinkCollection);
            jsonWriter.close();
            System.out.println("Saved matcha drinks to " + JSON_STORE);

        } catch (FileNotFoundException e) {
            System.out.println("Failed to write matcha drinks to file: " + JSON_STORE);
        }
    }

}
