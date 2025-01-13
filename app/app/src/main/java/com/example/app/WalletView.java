package com.example.app;

public interface WalletView {
    void showBalance(String balance);
    void showError(String message);
    void showSuccess(String message);
    void navigateToPortfolio(String username, boolean isBroker);
}