package com.example;

public class StockTransfer {
    private investor sender;
    private Broker receiver;
    private double money;
    private double minimumAmount;

    public StockTransfer(investor sender, Broker receiver, double money) {
        this.sender = sender;
        this.receiver = receiver;
        this.money = money;
    }

    public void executeTransfer() {
        sender.withdrawMoney(money);
        receiver.addMoney(money);
    }
    public void executeTransferbroker() {
        receiver.withdrawMoney(money);
        sender.addMoney(money);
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
        return "StockTransfer [Sender: " + sender + ", Receiver: " + receiver + ", Money: " + money + "]";
    }
}