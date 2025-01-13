package com.example.app;

import com.example.app.domain.*;

import com.example.app.WalletDatabaseHelper;

public class PortfolioPresenter {
    private final PortfolioView view;
    private final WalletDatabaseHelper walletDatabaseHelper;

    public PortfolioPresenter(PortfolioView view, WalletDatabaseHelper walletDatabaseHelper) {
        this.view = view;
        this.walletDatabaseHelper = walletDatabaseHelper;
    }

    public void loadAccountDetails(String username) {
        double balance = walletDatabaseHelper.getBalance(username);
        view.showBalance("Balance: $" + balance);


    }

    public void onWalletButtonClick(String username) {
        view.navigateToWallet(username);
    }

    public void onTransferMoneyButtonClick(String username) {
        view.navigateToMoneyTransfer(username);
    }

    public void onAutomaticTradingButtonClick(String username) {
        view.navigateToAutomaticTrading(username);
    }

    public void onStockListButtonClick(String username) {
        view.navigateToStockList(username);
    }

    public void onStockQuantityButtonClick(String username) {
        view.navigateToStockQuantity(username);
    }

    public void onLogoutButtonClick() {
        view.logout();
    }
}