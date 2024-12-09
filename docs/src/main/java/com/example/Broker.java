package com.example;

import java.util.ArrayList;
import java.util.List;

public class Broker extends GeneralAccount {
    private Wallet wallet;
    private double commissionRate;
    private double minimumAmount;
    private List<investor> managedClients;

    public Broker(String username, String password, String type, int id, String mail, double commissionRate, double minimumAmount) {
        super(username, password, type, id, mail);
        this.commissionRate = commissionRate;
        this.minimumAmount = minimumAmount;
        this.managedClients = new ArrayList<>();
    }

    public void addInvestor(investor investor) {
        if (!managedClients.contains(investor)) {
            managedClients.add(investor);
        }
    }

    public void processMoneyTransfer(StockTransfer stockTransfer) {
        double transactionFee = stockTransfer.getMoney() * commissionRate;
        if (transactionFee < minimumAmount) {
            transactionFee = minimumAmount;
        }
        stockTransfer.getSender().withdrawMoney(transactionFee);
        stockTransfer.executeTransfer();
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(double commissionRate) {
        this.commissionRate = commissionRate;
    }

    public double getMinimumAmount() {
        return minimumAmount;
    }

    public void setMinimumAmount(double minimumAmount) {
        this.minimumAmount = minimumAmount;
    }

    public List<investor> getManagedClients() {
        return managedClients;
    }

    public void addMoney(double amount) {
        wallet.deposit(amount);
    }


    public void withdrawMoney(double amount) {
        wallet.withdraw(amount);
    }

    @Override
    public String toString() {
        return super.toString() + ", Commission Rate: " + commissionRate + ", Minimum Amount: " + minimumAmount;
    }
}