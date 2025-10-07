import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alsert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class LoginRegistrationForm extends Application {
    private boolean isRegistered = false;
    private static final String USER_FILE = "users.txt";
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Login / Registration App");
        
        // Create UI elements
        Label usernameLabel = new Label("Username:");
        TextField usernameField = new TextField();
        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();
        
        Button loginButton = new Button("Login");
        Button registerButton = new Button("Register");
        
        // Login button action
        loginButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();
            
            if (isRegistered && validateLogin(username, password)) {
                showAlert("Login", "Login successful!");
                // Code to execute after successful login
                // ...
            } else {
                showAlert("Login", "Invalid username or password.");
            }
        });
        
        // Register button action
        registerButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();
            
            if (isRegistered) {
                showAlert("Registration", "You are already registered.");
            } else if (username.isEmpty() || password.isEmpty()) {
                showAlert("Registration", "Please enter both username and password.");
            } else {
                register(username, password);
            }
        });
        
        // Create the main layout
        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(10));
        gridPane.addRow(0, usernameLabel, usernameField);
        gridPane.addRow(1, passwordLabel, passwordField);
        
        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(loginButton, registerButton);
        
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(10));
        vbox.getChildren().addAll(gridPane, buttonBox);
        
        // Check if the person is already registered
        isRegistered = checkRegistrationStatus();
        
        if (!isRegistered) {
            showAlert("Registration", "You are not registered. Please complete the registration process.");
            primaryStage.setScene(new Scene(vbox, 300, 150));
        } else {
            showAlert("Registration", "You are already registered.");
            primaryStage.setScene(new Scene(new VBox(), 300, 150)); // Example: Empty scene
        }
        
        primaryStage.show();
    }
    
    public boolean checkRegistrationStatus() {
        // Check if the users.txt file exists
        File file = new File(USER_FILE);
        if (!file.exists()) {
            return false;
        }
        
        // Read the file and check if there are any registered users
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (!line.isEmpty()) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }