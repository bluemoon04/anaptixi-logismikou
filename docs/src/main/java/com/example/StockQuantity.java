package com.example;

import java.util.HashMap;
import java.util.Map;

public class StockQuantity {
    private Map<Stock, Integer> stocks = new HashMap<>();
    private double totalValue;

    StockQuantity(){
        this.totalValue = 0.0;
        this.stocks = new HashMap<>();
    }

    public void addStock(Transaction transaction) {
        if (transaction.getTransactionType().equals("BUY")) {
            Stock stock = transaction.getStock();
            int quantity = transaction.getQuantity();
            int quantityy;
            if (stocks.containsKey(stock)) {
                quantityy = stocks.get(stock);
            } else {
                quantityy = 0;
            }
            stocks.put(stock, quantityy + quantity);
            recalculateTotalValue();
            System.out.println("Added " + quantity + " shares of " + stock.getName() + ".");
        } else {
            System.out.println("Transaction type must be 'BUY' to add stock.");
        }
    }

    public void removeStock(Transaction transaction) {
        if (transaction.getTransactionType().equalsIgnoreCase("SELL")) {
            Stock stock = transaction.getStock();
            int quantity = transaction.getQuantity();

            if (stocks.containsKey(stock)) {
                int currentQuantity = stocks.get(stock);
                if (currentQuantity > quantity) {
                    stocks.put(stock, currentQuantity - quantity);
                    System.out.println("Removed " + quantity + " shares of " + stock.getName() + ".");
                } else if (currentQuantity == quantity) {
                    stocks.remove(stock);
                    System.out.println("Removed all shares of " + stock.getName() + ".");
                } else {
                    System.out.println("Not enough shares to sell.");
                }
                recalculateTotalValue();
            } else {
                System.out.println("Stock not found in portfolio.");
            }
        } else {
            System.out.println("Transaction type must be 'SELL' to remove stock.");
        }
    }

    private void recalculateTotalValue() {
        totalValue = 0;
        for (Map.Entry<Stock, Integer> entry : stocks.entrySet()) {
            totalValue += entry.getKey().getPrice() * entry.getValue();
        }
    }

    public double getTotalValue() {
        return totalValue;
    }

    public Map<Stock, Integer> getStocks() {
        return stocks;
    }
}