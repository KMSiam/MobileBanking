package com.example.mobilebanking.controller;

import com.example.mobilebanking.model.DataStore;
import com.example.mobilebanking.model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class HomeController {
    @FXML private Label nameLabel;
    @FXML private Label mobileLabel;
    @FXML private Label balanceLabel;

    @FXML
    public void initialize() {
        User user = DataStore.getInstance().getCurrentUser();
        if (user != null) {
            nameLabel.setText(user.getName());
            mobileLabel.setText(user.getMobileNumber());
            balanceLabel.setText(String.format("৳ %.2f", user.getBalance()));
        }
    }

    @FXML
    private void handleAddMoney() {
        loadScene("/com/example/mobilebanking/add-money.fxml", 400, 300);
    }

    @FXML
    private void handleCashOut() {
        loadScene("/com/example/mobilebanking/cash-out.fxml", 400, 300);
    }

    @FXML
    private void handleSendMoney() {
        loadScene("/com/example/mobilebanking/send-money.fxml", 400, 350);
    }

    @FXML
    private void handlePayment() {
        loadScene("/com/example/mobilebanking/payment.fxml", 400, 350);
    }

    @FXML
    private void handleTransactionHistory() {
        loadScene("/com/example/mobilebanking/transaction-history.fxml", 750, 550);
    }

    @FXML
    private void handleLogout() {
        DataStore.getInstance().logout();
        loadScene("/com/example/mobilebanking/login.fxml", 400, 500);
    }

    private void loadScene(String fxmlPath, int width, int height) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Scene scene = new Scene(loader.load(), width, height);
            Stage stage = (Stage) nameLabel.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
