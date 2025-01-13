package com.example.app.domain;

import com.example.app.DatabaseHelper;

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
    public investor getClientByUsername(String clientUsername) {
        for (investor client : investments.keySet()) {
            if (client.getUsername().equals(clientUsername)) {
                return client;
            }
        }
        return null; // Return null if the client is not found
    }



    public void loadInvestments(DatabaseHelper dbHelper) {
        this.investments = dbHelper.getInvestments(getUsername());
        this.managedClients = new ArrayList<>(investments.keySet());
    }

    public void addInvestor(investor investor, double amount, DatabaseHelper dbHelper) {
        dbHelper.addInvestment(this.getUsername(), investor.getUsername(), amount);
        loadInvestments(dbHelper); // Refresh investments from the database
    }
    public void executeTransaction(BrokerTransaction transaction) {
        String type = transaction.getTransactionType();
        Stock stock = transaction.getStock();
        int quantity = transaction.getQuantity();

        if (type.equalsIgnoreCase("BUY")) {
            if (stock.getPrice()*quantity <= wallet.getBalance()){
                wallet.withdraw(stock.getPrice()*quantity);
                stockQuantity.addStock(transaction);
                System.out.println("Bought " + quantity + " shares of " + stock.getName() + ".");}
        } else if (type.equalsIgnoreCase("SELL")) {
            if(stockQuantity.removeStock(transaction)) {
                wallet.deposit(stock.getPrice()*quantity);
                System.out.println("Sold " + quantity + " shares of " + stock.getName() + ".");}
        } else {
            System.out.println("Invalid transaction type. Must be 'BUY' or 'SELL'.");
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
