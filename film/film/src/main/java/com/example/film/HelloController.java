package com.example.film;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;

public class HelloController {
    @FXML private TextField nameField, lastNameField, emailField, loginEmail, filmTitle, filmGenre, filmRating, filmInfo;
    @FXML private TextArea filmDescription;
    @FXML private PasswordField passwordField, repeatPasswordField, loginPassword;
    @FXML private Label statusLabel, welcomeLabel;
    @FXML private ListView<String> filmListView;

    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    private boolean isValidPassword(String pass) {
        return pass.length() >= 6 && pass.matches(".*[A-Z].*") && pass.matches(".*[0-9].*");
    }

    public void initialize() {
        if (filmListView != null) {
            filmListView.setCellFactory(param -> new ListCell<String>() {
                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                        setGraphic(null);
                        setStyle("-fx-background-color: transparent;");
                    } else {
                        VBox card = new VBox(8);
                        boolean isSelected = getListView().getSelectionModel().getSelectedItems().contains(item);

                        if (isSelected) {
                            card.setStyle("-fx-background-color: rgba(99, 102, 241, 0.3); -fx-background-radius: 15; -fx-padding: 20; -fx-border-color: #6366F1; -fx-border-width: 2;");
                        } else {
                            card.setStyle("-fx-background-color: rgba(255, 255, 255, 0.07); -fx-background-radius: 15; -fx-padding: 20; -fx-border-color: rgba(255, 255, 255, 0.1); -fx-border-width: 1;");
                        }

                        HBox header = new HBox();
                        Label titleLbl = new Label(item.split(" - ")[0]);
                        titleLbl.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");
                        Region spacer = new Region();
                        HBox.setHgrow(spacer, Priority.ALWAYS);
                        Label rateLbl = new Label("★ " + (item.contains("Rating:") ? item.split("Rating:")[1].trim().split(" ")[0] : "N/A"));
                        rateLbl.setStyle("-fx-text-fill: #FBBF24; -fx-font-weight: bold;");
                        header.getChildren().addAll(titleLbl, spacer, rateLbl);

                        Label statusText = new Label(isSelected ? "SELECTED FOR ACTION" : "Movie Entry");
                        statusText.setStyle("-fx-text-fill: " + (isSelected ? "#A5B4FC" : "#64748B") + "; -fx-font-size: 11px; -fx-font-weight: bold;");

                        card.getChildren().addAll(header, statusText);
                        setStyle("-fx-background-color: transparent; -fx-padding: 5;");
                        setGraphic(card);
                    }
                }
            });

            filmListView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
                filmListView.refresh();
            });
        }
    }

    public void onSignUpSubmit(ActionEvent event) throws IOException {
        String email = emailField.getText();
        String pass = passwordField.getText();

        if (!isValidEmail(email)) {
            showError("Invalid Email! Must contain @");
            return;
        }
        if (!isValidPassword(pass)) {
            showError("Password too weak! (6+ chars, 1 Big, 1 Num)");
            return;
        }
        if (!pass.equals(repeatPasswordField.getText())) {
            showError("Passwords do not match!");
            return;
        }

        User newUser = new User(nameField.getText(), lastNameField.getText(), email, pass, "user");
        DataStore.users.add(newUser);
        loadPage(event, "user-page.fxml", 1000, 1000, newUser.getFirstName());
    }

    public void onSignInSubmit(ActionEvent event) throws IOException {
        String email = loginEmail.getText();
        String pass = loginPassword.getText();

        for (User u : DataStore.users) {
            if (u.getEmail().equals(email) && u.getPassword().equals(pass)) {
                loadPage(event, "user-page.fxml", 1000, 1000, u.getFirstName());
                return;
            }
        }
        showError("User not found or wrong credentials!");
    }

    // --- ADMIN LOGIN (ნებისმიერი მონაცემით, ოღონდ სწორი ფორმატით) ---
    public void onAdminLogin(ActionEvent event) throws IOException {
        String email = loginEmail.getText();
        String pass = loginPassword.getText();

        if (isValidEmail(email) && isValidPassword(pass)) {
            loadPage(event, "admin-page.fxml", 1000, 1000, "Admin");
        } else {
            showError("Admin format error! Check @ and Password rules.");
        }
    }

    // --- ADMIN: ფილმის დამატება ---
    public void onAddFilm() {
        if (filmTitle.getText().isEmpty() || filmRating.getText().isEmpty()) {
            showError("Title and Rating are required!");
            return;
        }
        try {
            double rating = Double.parseDouble(filmRating.getText());
            Film newFilm = new Film(filmTitle.getText(), filmDescription.getText(), rating, filmGenre.getText(), filmInfo.getText());
            DataStore.films.add(newFilm);

            // ველების გასუფთავება
            filmTitle.clear();
            filmGenre.clear();
            filmRating.clear();
            filmDescription.clear();
            filmInfo.clear();

            // სიის მყისიერი განახლება ადმინის ეკრანზე
            refreshFilmList();
            showSuccess("Film added successfully!");
        } catch (NumberFormatException e) {
            showError("Rating must be a decimal number (e.g., 8.5)");
        }
    }

    // --- ADMIN: ფილმის წაშლა ---
    public void onDeleteFilm() {
        int selectedIndex = filmListView.getSelectionModel().getSelectedIndex();
        if (selectedIndex >= 0) {
            DataStore.films.remove(selectedIndex);
            refreshFilmList();
            showSuccess("Film removed.");
        } else {
            showError("Select a film to delete!");
        }
    }

    private void refreshFilmList() {
        if (filmListView != null) {
            filmListView.getItems().clear();
            for (Film f : DataStore.films) filmListView.getItems().add(f.toString());
        }
    }

    // --- დამხმარე მეთოდები სტილისთვის ---
    private void showError(String msg) {
        statusLabel.setText(msg);
        statusLabel.setStyle("-fx-text-fill: #EF4444; -fx-font-weight: bold; -fx-background-color: #FEE2E2; -fx-padding: 5;");
    }

    private void showSuccess(String msg) {
        statusLabel.setText(msg);
        statusLabel.setStyle("-fx-text-fill: #10B981; -fx-font-weight: bold; -fx-background-color: #D1FAE5; -fx-padding: 5;");
    }

    private void loadPage(ActionEvent event, String fxml, int w, int h, String name) throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(fxml));
        Scene scene = new Scene(loader.load(), w, h);
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.centerOnScreen();

        HelloController controller = loader.getController();
        if (name != null) controller.setupDashboard(name);
    }

    public void setupDashboard(String name) {
        if (welcomeLabel != null) welcomeLabel.setText("Active: " + name);
        refreshFilmList();
    }

    public void switchToLogin(ActionEvent event) throws IOException { loadPage(event, "login.fxml", 2000, 1000, null); }
    public void switchToSignup(ActionEvent event) throws IOException { loadPage(event, "signup.fxml", 2000, 1000, null); }
    public void switchToMainMenu(ActionEvent event) throws IOException { loadPage(event, "hello-view.fxml", 1000, 1000, null); }
}