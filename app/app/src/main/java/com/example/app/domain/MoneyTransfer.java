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
        if (sender.getWallet().getBalance() >= this.money && receiver.getMinimumAmount()<this.money) {
            sender.withdrawMoney(money);
            receiver.addMoney(money);
            receiver.addInvestor(sender,money,dbHelper);
            return true;
        } else {
            System.out.println("Insufficient funds in sender's wallet.");
            return false;
        }
    }
    public void executeTransferbroker() {
        if (receiver.getWallet().getBalance() >= this.money) {
            receiver.withdrawMoney(money);
            sender.addMoney(money);
        } else {
            System.out.println("Insufficient funds in receiver's wallet.");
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