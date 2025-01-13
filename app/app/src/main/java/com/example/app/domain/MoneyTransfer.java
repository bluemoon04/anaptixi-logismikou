package com.example.app.domain;

import com.example.app.DatabaseHelper;

public class MoneyTransfer {
    private investor sender;
    private Broker receiver;
    private double money;
    private double minimumAmount;

    public MoneyTransfer(investor sender, Broker receiver, double money) {
        this.sender = sender;
        this.receiver = receiver;
        this.money = money;
    }

    public boolean executeTransfer(DatabaseHelper dbHelper) {
        if (sender.getWallet().getBalance() >= this.money && this.money >= receiver.getMinimumAmount()) {
            sender.withdrawMoney(money);
            receiver.addMoney(money);
            receiver.addInvestor(sender,money,dbHelper);
            return true;
        } else {
            System.out.println("Insufficient funds in sender's wallet.");
            return false;
        }
    }
    public void executeTransferbroker(DatabaseHelper dbHelper) {
        if (receiver.getWallet().getBalance() >= this.money) {
            receiver.withdrawMoney(money); // Deduct money from broker
            sender.addMoney(money); // Add money to investor

            // Update broker's investment for the investor
            double currentInvestment = receiver.getInvestments().get(sender);
            double newInvestment = currentInvestment - money;

            if (newInvestment > 0) {
                receiver.getInvestments().put(sender, newInvestment);
                dbHelper.updateInvestment(receiver.getUsername(), sender.getUsername(), newInvestment);
            } else {
                receiver.getInvestments().remove(sender);
                dbHelper.deleteInvestment(receiver.getUsername(), sender.getUsername());
            }
        } else {
            System.out.println("Insufficient funds in broker's wallet.");
        }
    }

    public investor getSender() {
        return sender;
    }

    public void setSender(investor sender) {
        this.sender = sender;
    }

    public Broker getReceiver() {
        return receiver;
    }

    public void setReceiver(Broker receiver) {
        this.receiver = receiver;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    @Override
    public String toString() {
        return "StockTransfer Sender: " + sender + ", Receiver: " + receiver + ", Money: " + money;
    }
}