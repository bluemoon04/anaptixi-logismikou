package com.example.app;

import java.util.HashMap;
import java.util.Map;

public class WalletDAO {
    private final Map<String, Double> userBalances = new HashMap<>();

    public double getBalance(String username) {
        return userBalances.getOrDefault(username, 0.0);
    }

    public void deposit(String username, double amount) {
        userBalances.put(username, getBalance(username) + amount);
    }

    public void withdraw(String username, double amount) {
        userBalances.put(username, getBalance(username) - amount);
    }
}