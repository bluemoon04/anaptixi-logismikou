package com.example.app;

import java.util.*;

import com.example.app.domain.*;

import com.example.app.*;

public class AutomaticBuySellPresenter {
    private final AutomaticBuySellView view;
    private final StockDatabaseHelper stockDatabaseHelper;
    private final investor currentInvestor;

    public AutomaticBuySellPresenter(AutomaticBuySellView view, StockDatabaseHelper stockDatabaseHelper, investor currentInvestor) {
        this.view = view;
        this.stockDatabaseHelper = stockDatabaseHelper;
        this.currentInvestor = currentInvestor;
    }

    public void loadStockData() {
        stockDatabaseHelper.copyDatabaseFromAssets();
        List<Stock> stocks = stockDatabaseHelper.getAllStocks();

        if (stocks.isEmpty()) {
            view.showError("No stocks available.");
        } else {
            view.showStockData(stocks);
        }
    }

    public void startAutomaticTrading(double buyLimit, int limitAmount, double takeProfit, double stopLoss, Stock selectedStock) {
        try {
            if (selectedStock == null) {
                view.showError("Please select a stock.");
                return;
            }

            AutomaticBuySell autoTrader = new AutomaticBuySell(buyLimit, limitAmount, takeProfit, stopLoss, selectedStock, currentInvestor);
            autoTrader.evaluateAndExecute();

            view.showSuccess("Automatic trading started for: " + selectedStock.getName());
        } catch (NumberFormatException e) {
            view.showError("Please fill all fields correctly.");
        } catch (Exception e) {
            view.showError("An error occurred: " + e.getMessage());
        }
    }
}