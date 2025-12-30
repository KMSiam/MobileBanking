package com.example.mobilebanking.controller;

import com.example.mobilebanking.model.DataStore;
import com.example.mobilebanking.model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class SignupController {
    @FXML private TextField nameField;
    @FXML private TextField mobileField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;

    @FXML
    private void handleSignup() {
        String name = nameField.getText().trim();
        String mobile = mobileField.getText().trim();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        if (name.isEmpty() || mobile.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "All fields are required!");
            return;
        }

        if (mobile.length() != 11) {
            showAlert(Alert.AlertType.ERROR, "Mobile number must be exactly 11 digits!");
            return;
        }

        if (!mobile.matches("\\d{11}")) {
            showAlert(Alert.AlertType.ERROR, "Mobile number must contain only digits!");
            return;
        }

        if (password.length() < 6) {
            showAlert(Alert.AlertType.ERROR, "Password must be at least 6 characters!");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showAlert(Alert.AlertType.ERROR, "Passwords do not match!");
            return;
        }

        User newUser = new User(name, mobile, password);
        if (DataStore.getInstance().registerUser(newUser)) {
            showAlert(Alert.AlertType.INFORMATION, "Signup successful! Please login.");
            handleGoToLogin();
        } else {
            showAlert(Alert.AlertType.ERROR, "Mobile number already registered!");
        }
    }

    @FXML
    private void handleGoToLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/mobilebanking/login.fxml"));
            Scene scene = new Scene(loader.load(), 400, 500);
            Stage stage = (Stage) nameField.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
