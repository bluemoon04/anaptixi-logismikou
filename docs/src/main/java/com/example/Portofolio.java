package com.example;

import java.util.HashMap;
import java.util.Map;

public class Portofolio {
    private Map<Stock, Integer> stocks = new HashMap<>();
    private double totalValue;

    /**
     * Προσθήκη μετοχών στο χαρτοφυλάκιο μέσω συναλλαγής.
     *
     * @param transaction Το αντικείμενο συναλλαγής που περιέχει τη μετοχή και την ποσότητα.
     */
    public void addStock(Transaction transaction) {
        if (transaction.getTransactionType().equalsIgnoreCase("BUY")) {
            Stock stock = transaction.getStock();
            int quantity = transaction.getQuantity();
            stocks.put(stock, stocks.getOrDefault(stock, 0) + quantity);
            recalculateTotalValue();
            System.out.println("Added " + quantity + " shares of " + stock.getName() + ".");
        } else {
            System.out.println("Transaction type must be 'BUY' to add stock.");
        }
    }

    /**
     * Αφαίρεση μετοχών από το χαρτοφυλάκιο μέσω συναλλαγής.
     *
     * @param transaction Το αντικείμενο συναλλαγής που περιέχει τη μετοχή και την ποσότητα.
     */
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

    /**
     * Υπολογίζει ξανά τη συνολική αξία του χαρτοφυλακίου.
     */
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