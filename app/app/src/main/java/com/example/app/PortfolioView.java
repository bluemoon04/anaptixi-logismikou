package com.example.app;

public interface PortfolioView {
    void showBalance(String balance);
    void showTransactions(String transactions);
    void showError(String message);
    void navigateToWallet(String username);
    void navigateToMoneyTransfer(String username);
    void navigateToAutomaticTrading(String username);
    void navigateToStockList(String username);
    void navigateToStockQuantity(String username);


    void logout();
}