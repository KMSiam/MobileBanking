package com.example.mobilebanking.controller;

import com.example.mobilebanking.model.DataStore;
import com.example.mobilebanking.model.Transaction;
import com.example.mobilebanking.model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class PaymentController {
    @FXML private TextField merchantField;
    @FXML private TextField amountField;

    @FXML
    private void handlePayment() {
        try {
            String merchantId = merchantField.getText().trim();
            double amount = Double.parseDouble(amountField.getText().trim());

            if (merchantId.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Please enter merchant ID!");
                return;
            }

            if (amount <= 0) {
                showAlert(Alert.AlertType.ERROR, "Amount must be greater than 0!");
                return;
            }

            User user = DataStore.getInstance().getCurrentUser();
            if (user.deductBalance(amount)) {
                Transaction transaction = new Transaction("Payment", amount, "Payment to Merchant ID: " + merchantId);
                DataStore.getInstance().addTransaction(user.getMobileNumber(), transaction);
                showAlert(Alert.AlertType.INFORMATION, "Payment successful!");
                handleBack();
            } else {
                showAlert(Alert.AlertType.ERROR, "Insufficient balance!");
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Please enter a valid amount!");
        }
    }

    @FXML
    private void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/mobilebanking/home.fxml"));
            Scene scene = new Scene(loader.load(), 600, 500);
            Stage stage = (Stage) merchantField.getScene().getWindow();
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
