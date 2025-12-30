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

public class LoginController {
    @FXML private TextField mobileField;
    @FXML private PasswordField passwordField;

    @FXML
    private void handleLogin() {
        String mobile = mobileField.getText().trim();
        String password = passwordField.getText();

        if (mobile.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Please enter mobile number and password!");
            return;
        }

        // Validate mobile number length
        if (mobile.length() != 11) {
            showAlert(Alert.AlertType.ERROR, "Mobile number must be exactly 11 digits!");
            return;
        }

        // Validate password length
        if (password.length() < 6) {
            showAlert(Alert.AlertType.ERROR, "Password must be at least 6 characters!");
            return;
        }

        User user = DataStore.getInstance().login(mobile, password);
        if (user != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/mobilebanking/home.fxml"));
                Scene scene = new Scene(loader.load(), 600, 500);
                Stage stage = (Stage) mobileField.getScene().getWindow();
                stage.setScene(scene);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            showAlert(Alert.AlertType.ERROR, "Invalid mobile number or password!");
        }
    }

    @FXML
    private void handleGoToSignup() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/mobilebanking/signup.fxml"));
            Scene scene = new Scene(loader.load(), 400, 500);
            Stage stage = (Stage) mobileField.getScene().getWindow();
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
