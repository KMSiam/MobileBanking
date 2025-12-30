package com.example.mobilebanking.model;

public class User {
    private String name;
    private String mobileNumber;
    private String password;
    private double balance;

    public User(String name, String mobileNumber, String password) {
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.password = password;
        this.balance = 0.0;
    }

    public String getName() {
        return name;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getPassword() {
        return password;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void addBalance(double amount) {
        this.balance += amount;
        com.example.mobilebanking.model.DataStore.getInstance().updateUserBalance();
    }

    public boolean deductBalance(double amount) {
        if (this.balance >= amount) {
            this.balance -= amount;
            com.example.mobilebanking.model.DataStore.getInstance().updateUserBalance();
            return true;
        }
        return false;
    }
}
