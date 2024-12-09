package com.example;

public class Transaction {
    private String transactionType; // Τύπος συναλλαγής: "BUY" ή "SELL"
    private Stock stock; // Μετοχή που αφορά η συναλλαγή
    private int quantity; // Ποσότητα μετοχών

    // Constructor
    public Transaction(String transactionType, Stock stock, int quantity) {
        if (!transactionType.equalsIgnoreCase("BUY") && !transactionType.equalsIgnoreCase("SELL")) {
            throw new IllegalArgumentException("Invalid transaction type. Must be 'BUY' or 'SELL'.");
        }
        this.transactionType = transactionType;
        this.stock = stock;
        this.quantity = quantity;
    }

    // Getters
    public String getTransactionType() {
        return transactionType;
    }

    public Stock getStock() {
        return stock;
    }

    public int getQuantity() {
        return quantity;
    }



    // Setters
    public void setTransactionType(String transactionType) {
        if (!transactionType.equalsIgnoreCase("BUY") && !transactionType.equalsIgnoreCase("SELL")) {
            throw new IllegalArgumentException("Invalid transaction type. Must be 'BUY' or 'SELL'.");
        }
        this.transactionType = transactionType;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionType='" + transactionType + '\'' +
                ", stock=" + stock.getName() +
                ", quantity=" + quantity +
                '}';
    }
}