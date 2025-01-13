package com.example.app;

public interface StockQuantityView {
    void showStocks(String stocks);
    void showError(String message);
    void showSuccess(String message);
    void showBalance(String balance);
    void showTotalValue(String totalValue);
    void navigateToPortfolio(String username);
    void showAvailableStocksToRemove(String[] stockNames);
}
