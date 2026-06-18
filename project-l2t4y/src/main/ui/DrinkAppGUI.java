package ui;

import model.Drink;
import model.DrinkCollection;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

// Represents the UI of PerfectMatcha! where you can add matcha drinks to a collection and view 
// the details of each drink
public class DrinkAppGUI extends JFrame {
    private static final String JSON_STORE = "./data/drinkcollection.json";
    private static final int IMAGE_PANEL_WIDTH = 400;
    private DrinkCollection drinkCollection;
    private JsonReader jsonReader;
    private JsonWriter jsonWriter;
    private DefaultListModel<String> drinkListModel;
    private JList<String> drinkList;
    private JTextArea drinkDetails;
    private JLabel imageLabel;

    // EFFECTS: create an instance of the DrinkApp GUI
    public DrinkAppGUI() {
        this.drinkCollection = new DrinkCollection();
        this.jsonReader = new JsonReader(JSON_STORE);
        this.jsonWriter = new JsonWriter(JSON_STORE);

        setTitle("PerfectMatcha!");
        setSize(1100, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setVisible(true);

        setupUI();

    }

    // EFFECTS: initialize visual models for the DrinkAppGui main window
    private void setupUI() {
        drinkListModel = new DefaultListModel<>();
        drinkList = new JList<>(drinkListModel);
        drinkList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane listScrollPane = new JScrollPane(drinkList);
        listScrollPane.setPreferredSize(new Dimension(300, 0));
        drinkList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            @Override
            // EFFECTS: check selection status of matcha drink
            public void valueChanged(javax.swing.event.ListSelectionEvent e) {
                handleDrinkSelection(e);
            }
        });

        add(listScrollPane, BorderLayout.WEST);
        setupDetailsPanel();
        setupImagePanel();
        setupButtonPanel();
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            // EFFECTS: load matcha drink image on window
            public void run() {
                loadAndDisplayImage("matcha.png", true);
            }
        });

    }

    // EFFECTS: check and display matcha drink details in JList
    private void handleDrinkSelection(javax.swing.event.ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) {
            String selectedName = drinkList.getSelectedValue();
            if (selectedName != null) {
                showDrinkDetails(selectedName);
            }
        }
    }

    // EFFECTS: initialize text details of the main window
    private void setupDetailsPanel() {
        drinkDetails = new JTextArea();
        drinkDetails.setEditable(false);
        drinkDetails.setLineWrap(true);
        drinkDetails.setWrapStyleWord(true);
        JScrollPane detailsScrollPane = new JScrollPane(drinkDetails);
        add(detailsScrollPane, BorderLayout.CENTER);
    }

    // EFFECTS: create the display window for matcha drink image
    private void setupImagePanel() {
        imageLabel = new JLabel("Add a new matcha drink!", SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(IMAGE_PANEL_WIDTH, 0));
        imageLabel.setBorder(new EmptyBorder(10, 10, 10, 10));
        imageLabel.setVerticalTextPosition(SwingConstants.BOTTOM);
        imageLabel.setHorizontalTextPosition(SwingConstants.CENTER);
        add(imageLabel, BorderLayout.EAST);
    }

    // EFFECTS: create DrinkAppGUI's interactive buttons:
    // add drink, remove drink, favorite drink, save drink, and load drink
    private void setupButtonPanel() {
        JPanel buttonPanel = createButtonPanel();
        setActionButtons(buttonPanel);
        setUpClassificationButton(buttonPanel);
        setRatingButton(buttonPanel);
        setPersistenceButtons(buttonPanel);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    // EFFECTS: create the base JPanel
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        buttonPanel.setLayout(new FlowLayout());
        return buttonPanel;
    }

    // EFFECTS: setup add drink, remove drink, and favorite buttons
    private void setActionButtons(JPanel buttonPanel) {
        JButton addButton = new JButton("Add Drink");
        addButton.addActionListener(new ActionListener() {
            @Override
            // EFFECTS: event handler for adding new matcha drink
            public void actionPerformed(ActionEvent e) {
                addNewDrinkInput();
            }
        });

        JButton removeButton = new JButton("Remove Drink");
        removeButton.addActionListener(new ActionListener() {
            @Override
            // EFFECTS: event handler for removing matcha drink
            public void actionPerformed(ActionEvent e) {
                removeSelectedDrink();
            }
        });

        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
    }

    // EFFECTS: setup favorite button
    private void setUpClassificationButton(JPanel buttonPanel) {
        JButton favoriteButton = new JButton("Show Favorites");
        favoriteButton.addActionListener(new ActionListener() {
            @Override
            // EFFECTS: event handler for showing favorite matcha drinks
            public void actionPerformed(ActionEvent e) {
                showFavoriteDrinks();
            }
        });

        buttonPanel.add(favoriteButton);
    }

    // EFFECTS: setup rate drink button
    private void setRatingButton(JPanel buttonPanel) {
        JButton rateButton = new JButton("Rate Drink");
        rateButton.addActionListener(new ActionListener() {
            @Override
            // EFFECTS: event handler for rating a matcha drink
            public void actionPerformed(ActionEvent e) {
                rateSelectedDrink();
            }
        });

        buttonPanel.add(rateButton);
    }

    // EFFECTS: setup save and load drinks method
    private void setPersistenceButtons(JPanel buttonPanel) {
        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(new ActionListener() {
            @Override
            // EFFECTS: event handler for saving matcha drink data
            public void actionPerformed(ActionEvent e) {
                saveDrinkCollection();
            }
        });

        JButton loadButton = new JButton("Load");
        loadButton.addActionListener(new ActionListener() {
            @Override
            // EFFECTS: event handler for loading matcha drink data
            public void actionPerformed(ActionEvent e) {
                loadDrinkCollection();
            }
        });

        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
    }

    // EFFECTS: processes the matcha drink image to display onto main window
    private void loadAndDisplayImage(String fileName, boolean isLoaded) {
        String path = "./data/images/" + fileName;
        try {
            java.net.URL imgURL = getClass().getClassLoader().getResource("data/images/" + fileName);
            ImageIcon originalIcon;

            if (imgURL != null) {
                originalIcon = new ImageIcon(imgURL);
            } else {
                originalIcon = new ImageIcon(path);
            }

            Image image = originalIcon.getImage();

            // Scaling logic
            int labelWidth = imageLabel.getWidth() > 0 ? imageLabel.getWidth() - 20 : IMAGE_PANEL_WIDTH - 20;
            int labelHeight = imageLabel.getHeight() > 0 ? imageLabel.getHeight() - 50 : 500;

            Image scaledImage = image.getScaledInstance(labelWidth, labelHeight, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);

            imageLabel.setIcon(scaledIcon);
            imageLabel.setText(isLoaded ? "Add a new matcha drink!" : "Your Perfect Matcha!");
        } catch (Exception e) {
            // pass
        }
    }

    // EFFECTS: create a new matcha drink and adding to the collection
    private void addNewDrinkInput() {
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField locationField = new JTextField();
        JTextField commentsField = new JTextField();
        JCheckBox favoriteBox = new JCheckBox("Favorite?");
        JTextField colorField = new JTextField();
        JTextField ceremonialField = new JTextField();
        JTextField sugarField = new JTextField();
        JTextField iceField = new JTextField();

        Object[] message = createDialogFields(nameField, priceField, locationField, commentsField, favoriteBox,
                colorField, ceremonialField, sugarField, iceField);

        int option = JOptionPane.showConfirmDialog(this, message, "Add New Matcha Drink", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            processDrinkDetails(nameField, priceField, locationField, commentsField, favoriteBox, colorField,
                    ceremonialField, sugarField, iceField);
        }
    }

    // EFFECTS: set fields of new matcha drink object
    private Object[] createDialogFields(JTextField nameField, JTextField priceField, JTextField locationField,
            JTextField commentsField, JCheckBox favoriteBox, JTextField colorField,
            JTextField ceremonialField, JTextField sugarField, JTextField iceField) {
        return new Object[] {
                "Name:", nameField,
                "Price:", priceField,
                "Location:", locationField,
                "Comments:", commentsField,
                favoriteBox,
                "Color:", colorField,
                "Ceremonial Grade:", ceremonialField,
                "Sugar Level:", sugarField,
                "Ice Level:", iceField
        };
    }

    // EFFECTS: collect information of the matcha drink details
    private void processDrinkDetails(JTextField nameField, JTextField priceField, JTextField locationField,
            JTextField commentsField, JCheckBox favoriteBox, JTextField colorField,
            JTextField ceremonialField, JTextField sugarField, JTextField iceField) {

        try {
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            String location = locationField.getText();
            String comments = commentsField.getText();
            boolean favorite = favoriteBox.isSelected();
            String color = colorField.getText();
            String ceremonial = ceremonialField.getText();
            String sugar = sugarField.getText();
            String ice = iceField.getText();

            Drink drink = new Drink(name, price, location, LocalDate.now(), comments,
                    favorite, 0, color, ceremonial, sugar, ice);

            if (drinkCollection.addDrink(drink)) {
                drinkListModel.addElement(drink.getName());
                JOptionPane.showMessageDialog(this, "Drink added successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Drink already exists in collection.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Price must be a valid number!");
        }
    }

    // EFFECTS: removing a matcha drink from the collection
    private void removeSelectedDrink() {
        String selected = drinkList.getSelectedValue();
        if (selected != null) {
            Drink drink = drinkCollection.getDrinkByName(selected);
            if (drink != null) {
                drinkCollection.removeDrink(drink);
                drinkListModel.removeElement(selected);
                drinkDetails.setText("");
                loadAndDisplayImage("matcha.png", true);
                JOptionPane.showMessageDialog(this, "Drink removed.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a drink to remove.");
        }
    }

    // EFFECTS: shows a matcha drink labeled as "favorite" in the collection
    private void showFavoriteDrinks() {
        List<Drink> favorites = drinkCollection.getFavoriteDrinks();
        if (favorites.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No favorite drinks yet!");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (Drink d : favorites) {
            sb.append(d.getName()).append(" ($").append(d.getPrice()).append(") from ").append(d.getLocation())
                    .append("\n");
        }

        JOptionPane.showMessageDialog(this, sb.toString(), "Favorite Drinks", JOptionPane.INFORMATION_MESSAGE);
    }

    // MODIFIES: this, Drink
    // EFFECTS: gets a rating input from user for the selected drink and updates the
    // drink's rating
    private void rateSelectedDrink() {
        String selected = drinkList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select a drink.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Drink drink = drinkCollection.getDrinkByName(selected);
        String input = JOptionPane.showInputDialog(this, "Enter rating (1-5):",
                "Rate Drink", JOptionPane.PLAIN_MESSAGE);

        if (input != null) {
            int rating = Integer.parseInt(input); // Assumes valid integer input
            if (rating >= 1 && rating <= 5) {
                drink.rateDrink(rating);
                showDrinkDetails(selected);
                JOptionPane.showMessageDialog(this, selected + " rated " + rating
                        + " stars!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Rating must be 1-5.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // EFFECTS: shows the details of the selected matcha drink
    private void showDrinkDetails(String name) {
        Drink drink = drinkCollection.getDrinkByName(name);
        if (drink != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Name: ").append(drink.getName()).append("\n")
                    .append("Price: $").append(drink.getPrice()).append("\n")
                    .append("Location: ").append(drink.getLocation()).append("\n")
                    .append("Date Added: ").append(drink.getDate()).append("\n")
                    .append("Favorite: ").append(drink.isFavorite()).append("\n")
                    .append("Rating: ").append(drink.getRating()).append("\n")
                    .append("Color: ").append(drink.getColor()).append("\n")
                    .append("Ceremonial Grade: ").append(drink.getCeremonialGrade()).append("\n")
                    .append("Sugar Level: ").append(drink.getSugarLevel()).append("\n")
                    .append("Ice Level: ").append(drink.getIceLevel()).append("\n")
                    .append("Comments: ").append(drink.getComments());
            drinkDetails.setText(sb.toString());

            loadAndDisplayImage("matcha.png", false);
        }
    }

    // EFFECTS: load the saved drink data from JSON files
    private void loadDrinkCollection() {
        try {
            drinkCollection = jsonReader.read();
            drinkListModel.clear();
            for (Drink d : drinkCollection.getAllDrinks()) {
                drinkListModel.addElement(d.getName());
            }
            JOptionPane.showMessageDialog(this, "Loaded drinks from file!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to load drinks from file.");
        }
    }

    // EFFECTS: save the drink data to the JSON files
    private void saveDrinkCollection() {
        try {
            jsonWriter.open();
            jsonWriter.write(drinkCollection);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "Saved drinks to file!");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Failed to save drinks to file.");
        }
    }

}