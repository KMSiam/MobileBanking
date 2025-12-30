package com.example.mobilebanking.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStore {
    private static DataStore instance;
    private HashMap<String, User> users;
    private HashMap<String, List<Transaction>> transactions;
    private User currentUser;
    private static final String DATA_FILE = "banking_data.json";
    private Gson gson;

    private DataStore() {
        users = new HashMap<>();
        transactions = new HashMap<>();
        gson = new GsonBuilder().setPrettyPrinting().create();
        loadData();
    }

    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    public boolean registerUser(User user) {
        if (users.containsKey(user.getMobileNumber())) {
            return false;
        }
        users.put(user.getMobileNumber(), user);
        transactions.put(user.getMobileNumber(), new ArrayList<>());
        saveData();
        return true;
    }

    public User login(String mobileNumber, String password) {
        User user = users.get(mobileNumber);
        if (user != null && user.getPassword().equals(password)) {
            currentUser = user;
            return user;
        }
        return null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    public User getUserByMobile(String mobileNumber) {
        return users.get(mobileNumber);
    }

    public void addTransaction(String mobileNumber, Transaction transaction) {
        List<Transaction> userTransactions = transactions.get(mobileNumber);
        if (userTransactions != null) {
            userTransactions.add(transaction);
            saveData();
            System.out.println("Transaction added: " + transaction.getType() + " - " + transaction.getAmount());
        }
    }

    public List<Transaction> getTransactions(String mobileNumber) {
        List<Transaction> userTransactions = transactions.get(mobileNumber);
        System.out.println("Getting transactions for: " + mobileNumber + ", Count: " + (userTransactions != null ? userTransactions.size() : 0));
        return userTransactions;
    }

    public void logout() {
        currentUser = null;
    }

    public void updateUserBalance() {
        saveData();
    }

    private void saveData() {
        try (Writer writer = new FileWriter(DATA_FILE)) {
            Map<String, Object> data = new HashMap<>();
            data.put("users", users);
            data.put("transactions", transactions);
            gson.toJson(data, writer);
            System.out.println("Data saved successfully to " + DATA_FILE);
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }

    private void loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            System.out.println("No existing data file found. Starting fresh.");
            return;
        }

        try (Reader reader = new FileReader(DATA_FILE)) {
            Type type = new TypeToken<Map<String, Object>>(){}.getType();
            Map<String, Object> data = gson.fromJson(reader, type);
            
            if (data != null) {
                if (data.containsKey("users")) {
                    Type usersType = new TypeToken<HashMap<String, User>>(){}.getType();
                    users = gson.fromJson(gson.toJson(data.get("users")), usersType);
                }
                
                if (data.containsKey("transactions")) {
                    Type transactionsType = new TypeToken<HashMap<String, List<Transaction>>>(){}.getType();
                    transactions = gson.fromJson(gson.toJson(data.get("transactions")), transactionsType);
                }
                
                System.out.println("Data loaded successfully. Users: " + users.size());
            }
        } catch (IOException e) {
            System.err.println("Error loading data: " + e.getMessage());
        }
    }
}
