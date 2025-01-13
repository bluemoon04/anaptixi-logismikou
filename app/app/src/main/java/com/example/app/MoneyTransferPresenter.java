package com.example.app;

import com.example.app.domain.*;

import java.util.*;
public class MoneyTransferPresenter {
    private final MoneyTransferView view;
    private final WalletDatabaseHelper walletDatabaseHelper;
    private final DatabaseHelper databaseHelper;
    private final GeneralAccount currentAccount;

    public MoneyTransferPresenter(MoneyTransferView view, WalletDatabaseHelper walletDatabaseHelper, DatabaseHelper databaseHelper, GeneralAccount currentAccount) {
        this.view = view;
        this.walletDatabaseHelper = walletDatabaseHelper;
        this.databaseHelper = databaseHelper;
        this.currentAccount = currentAccount;
    }

    public void loadBalance() {
        double balance = walletDatabaseHelper.getBalance(currentAccount.getUsername());
        currentAccount.getWallet().setBalance(balance);
        view.showBalance("Balance: $" + balance);
    }

    public void loadAccounts() {
        List<String> accounts = new ArrayList<>();

        if (currentAccount instanceof Broker) {
            Broker broker = (Broker) currentAccount;
            broker.loadInvestments(databaseHelper);

            for (Map.Entry<investor, Double> entry : broker.getInvestments().entrySet()) {
                accounts.add(entry.getKey().getUsername());
            }

            List<String> brokers = databaseHelper.getBrokers();
            for (String brokerUsername : brokers) {
                if (!brokerUsername.equals(currentAccount.getUsername())) {
                    accounts.add(brokerUsername);
                }
            }
        } else if (currentAccount instanceof investor) {
            accounts = databaseHelper.getBrokers();
        }

        if (accounts.isEmpty()) {
            view.showError("No accounts available for transactions.");
        } else {
            view.showAccounts(accounts);
        }
    }

    public void handleTransfer(String selectedAccountUsername, double amountToTransfer) {
        if (amountToTransfer <= 0) {
            view.showError("Amount must be greater than zero.");
            return;
        }

        GeneralAccount selectedAccount = databaseHelper.getAccount(selectedAccountUsername);
        if (selectedAccount == null) {
            view.showError("Selected account not found.");
            return;
        }

        double currentBalance = walletDatabaseHelper.getBalance(currentAccount.getUsername());
        if (currentBalance < amountToTransfer) {
            view.showError("Insufficient funds.");
            return;
        }

        if (currentAccount instanceof investor && selectedAccount instanceof Broker) {

            MoneyTransfer moneyTransfer = new MoneyTransfer((investor) currentAccount, (Broker) selectedAccount, amountToTransfer);
            if (moneyTransfer.executeTransfer(databaseHelper)) {
                finalizeTransfer(selectedAccountUsername, amountToTransfer);
                view.showSuccess("Transfer successful to Broker: " + selectedAccountUsername);
            } else {
                view.showError("Transfer failed. Check funds or account conditions."+currentAccount.getWallet().getBalance());
            }
        } else if (currentAccount instanceof Broker && selectedAccount instanceof investor) {
            double investmentAmount = ((Broker) currentAccount).getInvestments().getOrDefault(selectedAccount, 0.0);
            if (investmentAmount >= amountToTransfer) {
                MoneyTransfer moneyTransfer = new MoneyTransfer((investor) selectedAccount, (Broker) currentAccount, amountToTransfer);
                moneyTransfer.executeTransferbroker(databaseHelper);
                double oldMoney = ((Broker) currentAccount).getInvestments().get(selectedAccount);
                ((Broker) currentAccount).getInvestments().put((investor) selectedAccount, oldMoney - amountToTransfer);
                finalizeTransfer(selectedAccountUsername, amountToTransfer);
                view.showSuccess("Transfer successful to Investor: " + selectedAccountUsername);
            } else {
                view.showError("Investor's insufficient funds.");
            }
        } else {
            view.showError("Unsupported transfer type.");
        }
    }

    private void finalizeTransfer(String selectedAccountUsername, double amountToTransfer) {
        walletDatabaseHelper.withdraw(currentAccount.getUsername(), amountToTransfer);
        walletDatabaseHelper.deposit(selectedAccountUsername, amountToTransfer);
        loadBalance();
        view.showSuccess("Transfer successful to " + selectedAccountUsername + ".");
    }
}