package com.example.app.domain;

import java.util.ArrayList;
import java.util.List;

public class Broker extends GeneralAccount {
    private Wallet wallet;
    private double commissionRate;
    private double minimumAmount;
    private List<investor> managedClients;
    private StockQuantity StockQuantity;

    public Broker(String username, String password, String type, int id, String mail, double commissionRate, double minimumAmount) {
        super(username, password, type, id, mail);
        this.commissionRate = commissionRate;
        this.minimumAmount = minimumAmount;
        this.managedClients = new ArrayList<>();
        this.StockQuantity = new StockQuantity();
        this.wallet = new Wallet();
    }

    public StockQuantity getStockQuantity() {
        return StockQuantity;
    }
    public void addInvestor(investor investor) {
        if (!managedClients.contains(investor)) {
            managedClients.add(investor);
        }
    }

    public void processMoneyTransfer(StockTransfer stockTransfer) {
        double transactionFee = stockTransfer.getMoney()-stockTransfer.getMoney() * commissionRate;
        stockTransfer.setMoney(transactionFee);
        stockTransfer.executeTransferbroker();
    }

    public void executeTransaction(Transaction transaction) {
        String type = transaction.getTransactionType();
        Stock stock = transaction.getStock();
        int quantity = transaction.getQuantity();

        if (type.equalsIgnoreCase("BUY")) {
            if (stock.getPrice()*quantity <= wallet.getBalance()){
                wallet.withdraw(stock.getPrice()*quantity);
                StockQuantity.addStock(transaction);
                System.out.println("Bought " + quantity + " shares of " + stock.getName() + ".");}
        } else if (type.equalsIgnoreCase("SELL")) {
            if(StockQuantity.removeStock(transaction)) {
                wallet.deposit(stock.getPrice()*quantity);
                System.out.println("Sold " + quantity + " shares of " + stock.getName() + ".");}
        } else {
            System.out.println("Invalid transaction type. Must be 'BUY' or 'SELL'.");
        }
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

    public Wallet getWallet() {
        return wallet;
    }

    public void withdrawMoney(double amount) {
        wallet.withdraw(amount);
    }

   
    public String toString() {
        return super.toString() + ", Commission Rate: " + commissionRate + ", Minimum Amount: " + minimumAmount;
    }
}