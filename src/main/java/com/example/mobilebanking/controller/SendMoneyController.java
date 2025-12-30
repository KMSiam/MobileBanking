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

public class SendMoneyController {
    @FXML private TextField receiverMobileField;
    @FXML private TextField amountField;

    @FXML
    private void handleSendMoney() {
        try {
            String receiverMobile = receiverMobileField.getText().trim();
            double amount = Double.parseDouble(amountField.getText().trim());

            if (receiverMobile.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Please enter receiver mobile number!");
                return;
            }

            if (amount <= 0) {
                showAlert(Alert.AlertType.ERROR, "Amount must be greater than 0!");
                return;
            }

            User sender = DataStore.getInstance().getCurrentUser();
            User receiver = DataStore.getInstance().getUserByMobile(receiverMobile);

            if (receiver == null) {
                showAlert(Alert.AlertType.ERROR, "Receiver not found!");
                return;
            }

            if (sender.getMobileNumber().equals(receiverMobile)) {
                showAlert(Alert.AlertType.ERROR, "Cannot send money to yourself!");
                return;
            }

            if (sender.deductBalance(amount)) {
                receiver.addBalance(amount);
                
                Transaction senderTxn = new Transaction("Send Money", amount, "Sent to " + receiverMobile);
                DataStore.getInstance().addTransaction(sender.getMobileNumber(), senderTxn);
                
                Transaction receiverTxn = new Transaction("Receive Money", amount, "Received from " + sender.getMobileNumber());
                DataStore.getInstance().addTransaction(receiver.getMobileNumber(), receiverTxn);

                showAlert(Alert.AlertType.INFORMATION, "Money sent successfully!");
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
            Stage stage = (Stage) receiverMobileField.getScene().getWindow();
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
