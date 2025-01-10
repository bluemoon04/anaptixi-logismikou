package com.example.app.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Broker extends GeneralAccount {
    private Wallet wallet;
    private double commissionRate;
    private double minimumAmount;
    private List<investor> managedClients;
    private Map<investor, Double> investments; // Χάρτης που συνδέει τους επενδυτές με το ποσό που έχουν επενδύσει
    private StockQuantity stockQuantity;

    public Broker(String username, String password, String type, int id, String mail, double commissionRate, double minimumAmount) {
        super(username, password, type, id, mail);
        this.commissionRate = commissionRate;
        this.minimumAmount = minimumAmount;
        this.managedClients = new ArrayList<>();
        this.investments = new HashMap<>();
        this.stockQuantity = new StockQuantity();
        this.wallet = new Wallet();
    }

    public void addinvestor(investor investor) {
        if (!managedClients.contains(investor)) {
            managedClients.add(investor);
            investments.put(investor, 0.0); // Αρχικοποίηση του ποσού επένδυσης για τον νέο επενδυτή
        }
    }

    public void addInvestment(investor investor, double amount) {
        if (investments.containsKey(investor)) {
            double currentInvestment = investments.get(investor);
            investments.put(investor, currentInvestment + amount);
            wallet.deposit(amount);
            System.out.println("Added investment of " + amount + " for investor " + investor.getUsername() + ".");
        } else {
            System.out.println("investor not found in managed clients.");
        }
    }

    public StockQuantity getStockQuantity() {
        return stockQuantity;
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

    public Map<investor, Double> getInvestments() {
        return investments;
    }

    public void addMoney(double amount) {
        wallet.deposit(amount);
    }

    public Wallet getWallet() {
        return wallet;
    }

    public void withdrawMoney(double amount) {
        wallet.withdraw(amount);
    }

    @Override
    public String toString() {
        return super.toString() + ", Commission Rate: " + commissionRate + ", Minimum Amount: " + minimumAmount;
    }
}
