package com.example.mobilebanking.controller;

import com.example.mobilebanking.model.DataStore;
import com.example.mobilebanking.model.Transaction;
import com.example.mobilebanking.model.User;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.util.List;

public class TransactionHistoryController {
    @FXML private TableView<Transaction> transactionTable;
    @FXML private TableColumn<Transaction, String> dateTimeColumn;
    @FXML private TableColumn<Transaction, String> typeColumn;
    @FXML private TableColumn<Transaction, Double> amountColumn;
    @FXML private TableColumn<Transaction, String> descriptionColumn;

    @FXML
    public void initialize() {
        System.out.println("Transaction History Page Loaded");
        
        dateTimeColumn.setCellValueFactory(new PropertyValueFactory<>("dateTime"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        amountColumn.setCellValueFactory(new PropertyValueFactory<>("amount"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));

        loadTransactions();
    }

    private void loadTransactions() {
        User user = DataStore.getInstance().getCurrentUser();
        if (user != null) {
            System.out.println("Loading transactions for: " + user.getMobileNumber());
            List<Transaction> transactions = DataStore.getInstance().getTransactions(user.getMobileNumber());
            if (transactions != null && !transactions.isEmpty()) {
                System.out.println("Found " + transactions.size() + " transactions");
                ObservableList<Transaction> data = FXCollections.observableArrayList(transactions);
                transactionTable.setItems(data);
                transactionTable.refresh();
            } else {
                System.out.println("No transactions found");
            }
        } else {
            System.out.println("No current user found");
        }
    }

    @FXML
    private void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/mobilebanking/home.fxml"));
            Scene scene = new Scene(loader.load(), 600, 500);
            Stage stage = (Stage) transactionTable.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
