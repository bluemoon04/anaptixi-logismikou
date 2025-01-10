package com.example.app.domain;

import java.io.Serializable;

public class investor extends GeneralAccount implements Serializable {
    private static final long serialVersionUID = 1L;

    private Wallet wallet;
    private StockQuantity StockQuantity;

    public investor(String username, String password, String type, int id, String mail) {
        super(username, password, type, id, mail);
        this.StockQuantity = new StockQuantity();
        this.wallet = new Wallet();
    }

    public StockQuantity getStockQuantity() {
        return StockQuantity;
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
    public void processMoneyTransfer(MoneyTransfer stockTransfer) {
        double transactionFee = stockTransfer.getMoney();
        if(stockTransfer.getReceiver().getMinimumAmount()>transactionFee){
            System.out.println("Invalid transaction");
        }else {
            stockTransfer.executeTransfer();
        }
    }

    public void addMoney(double amount) {
        wallet.deposit(amount);
    }


    public void withdrawMoney(double amount) {
        wallet.withdraw(amount);
    }

    public Wallet getWallet() {
        return wallet;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}