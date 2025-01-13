package com.example.app;

import  com.example.app.domain.*;

import java.util.*;
public class StockQuantityPresenter {
    private final StockQuantityView view;
    private final StockDatabaseHelper stockDatabaseHelper;
    private final WalletDatabaseHelper walletDatabaseHelper;

    public StockQuantityPresenter(StockQuantityView view, StockDatabaseHelper stockDatabaseHelper, WalletDatabaseHelper walletDatabaseHelper) {
        this.view = view;
        this.stockDatabaseHelper = stockDatabaseHelper;
        this.walletDatabaseHelper = walletDatabaseHelper;
    }

    public void loadStocks(String username) {
        Map<String, Integer> stockHoldings = stockDatabaseHelper.getUserStockHoldings(username);
        StringBuilder result = new StringBuilder("Current Stock Portfolio:\n");

        if (stockHoldings.isEmpty()) {
            result.append("No stocks available.");
        } else {
            for (Map.Entry<String, Integer> entry : stockHoldings.entrySet()) {
                result.append("Stock: ").append(entry.getKey())
                        .append(", Quantity: ").append(entry.getValue()).append("\n");
            }
        }
        view.showStocks(result.toString());
    }

    public void loadBalance(String username) {
        double balance = walletDatabaseHelper.getBalance(username);
        view.showBalance("Balance: $" + balance);
    }

    public void loadTotalValue(String username) {
        Map<String, Integer> stockHoldings = stockDatabaseHelper.getUserStockHoldings(username);
        double totalValue = 0.0;
        Map<String, Double> stockPrices = Map.of(
                "AAPL", 150.0,
                "GOOGL", 2800.0,
                "AMZN", 3400.0,
                "MSFT", 299.0
        );

        for (Map.Entry<String, Integer> entry : stockHoldings.entrySet()) {
            String stockName = entry.getKey();
            int quantity = entry.getValue();
            double price = stockPrices.getOrDefault(stockName, 0.0);
            totalValue += quantity * price;
        }

        view.showTotalValue("Total Portfolio Value: $" + totalValue);
    }

    public void handleBuyStock(String username, String stockName, int quantity, double price) {
        double currentBalance = walletDatabaseHelper.getBalance(username);
        double totalCost = price * quantity;

        if (currentBalance >= totalCost) {
            stockDatabaseHelper.addStockTransaction(username, stockName, "BUY", quantity, price);
            walletDatabaseHelper.withdraw(username, totalCost);
            view.showSuccess("Bought " + quantity + " shares of " + stockName);
            loadBalance(username);
            loadTotalValue(username);
        } else {
            view.showError("Insufficient balance to buy " + stockName);
        }
    }

    public void handleSellStock(String username, String stockName, int quantity, double price) {
        Map<String, Integer> stockHoldings = stockDatabaseHelper.getUserStockHoldings(username);

        if (stockHoldings.containsKey(stockName) && stockHoldings.get(stockName) >= quantity) {
            stockDatabaseHelper.addStockTransaction(username, stockName, "SELL", quantity, price);
            walletDatabaseHelper.deposit(username, price * quantity);
            view.showSuccess("Sold " + quantity + " shares of " + stockName);
            loadBalance(username);
            loadTotalValue(username);
        } else {
            view.showError("Insufficient shares to sell.");
        }
    }

    public void navigateToPortfolio(String username) {
        view.navigateToPortfolio(username);
    }

    public void loadAvailableStocksToRemove(String username) {
        Map<String, Integer> stockHoldings = stockDatabaseHelper.getUserStockHoldings(username);
        String[] stockNames = stockHoldings.keySet().toArray(new String[0]);
        view.showAvailableStocksToRemove(stockNames);
    }
}
