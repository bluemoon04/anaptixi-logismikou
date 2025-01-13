package com.example.app;


import com.example.app.domain.*;
public class WalletPresenter {
    private final WalletView view;
    private final WalletDatabaseHelper walletDatabaseHelper;
    private final GeneralAccount currentAccount;

    public WalletPresenter(WalletView view, WalletDatabaseHelper walletDatabaseHelper, GeneralAccount currentAccount) {
        this.view = view;
        this.walletDatabaseHelper = walletDatabaseHelper;
        this.currentAccount = currentAccount;
    }

    public void loadBalance() {
        double balance = walletDatabaseHelper.getBalance(currentAccount.getUsername());
        view.showBalance("Balance: $" + balance);
    }

    public void handleDeposit(double amount) {
        if (amount <= 0) {
            view.showError("Please enter a positive amount.");
            return;
        }

        walletDatabaseHelper.deposit(currentAccount.getUsername(), amount);

        if (currentAccount instanceof investor) {
            ((investor) currentAccount).addMoney(amount);
        } else if (currentAccount instanceof Broker) {
            ((Broker) currentAccount).addMoney(amount);
        }

        loadBalance();
        view.showSuccess("Deposited $" + amount);
    }

    public void handleWithdraw(double amount) {
        if (amount <= 0) {
            view.showError("Please enter a positive amount.");
            return;
        }

        double currentBalance = walletDatabaseHelper.getBalance(currentAccount.getUsername());
        if (amount > currentBalance) {
            view.showError("Insufficient balance.");
            return;
        }

        walletDatabaseHelper.withdraw(currentAccount.getUsername(), amount);

        if (currentAccount instanceof investor) {
            ((investor) currentAccount).withdrawMoney(amount);
        } else if (currentAccount instanceof Broker) {
            ((Broker) currentAccount).withdrawMoney(amount);
        }

        loadBalance();
        view.showSuccess("Withdrew $" + amount);
    }

    public void navigateToPortfolio() {
        view.navigateToPortfolio(currentAccount.getUsername(), currentAccount instanceof Broker);
    }
}