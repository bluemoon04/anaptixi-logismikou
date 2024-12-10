package com.example;

public class AutomaticBuySell {
    private double buyLimit;
    private int LimitAmount;
    private double takeProfit;
    private double stopLoss;
    private Stock stock;
    private investor Investor;

    // Constructor
    public AutomaticBuySell(double buyLimit, int LimitAmount, double takeProfit, double stopLoss, Stock stock, investor Investor) {
        this.buyLimit = buyLimit;
        this.LimitAmount = LimitAmount;
        this.takeProfit = takeProfit;
        this.stopLoss = stopLoss;
        this.stock = stock;
        this.Investor = Investor;
    }

    // Evaluate the current stock price and execute transactions if conditions are met
    public void evaluateAndExecute() {
        double currentPrice = stock.getPrice();
        if (Investor.getStockQuantity().getStocks().containsKey(stock)){
            if (currentPrice >= takeProfit) {
                executeSell();
            } else if (currentPrice <= stopLoss) {
                executeSell();
            }
        }else{
            if (currentPrice <= buyLimit) {
                executeBuy();
            }
        }
    }

    // Execute a buy transaction
    private void executeBuy() {
        Transaction transaction = new Transaction("BUY", stock, LimitAmount);
        Investor.executeTransaction(transaction);
    }

    // Execute a sell transaction
    private void executeSell() {
        Transaction transaction = new Transaction("SELL", stock, LimitAmount);
        Investor.executeTransaction(transaction);
    }

    // Getters and Setters
    public double getBuyLimit() {
        return buyLimit;
    }

    public void setBuyLimit(double buyLimit) {
        this.buyLimit = buyLimit;
    }

    public int getLimitAmount() {
        return LimitAmount;
    }

    public void setLimitAmount(int LimitAmount) {
        this.LimitAmount = LimitAmount;
    }

    public double getTakeProfit() {
        return takeProfit;
    }

    public void setTakeProfit(double takeProfit) {
        this.takeProfit = takeProfit;
    }

    public double getStopLoss() {
        return stopLoss;
    }

    public void setStopLoss(double stopLoss) {
        this.stopLoss = stopLoss;
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public investor getInvestor() {
        return Investor;
    }

    public void setInvestor(investor Investor) {
        this.Investor = Investor;
    }

    @Override
    public String toString() {
        return "AutomaticBuySell{" + "buyLimit=" + buyLimit + ", LimitAmount=" + LimitAmount + ", takeProfit=" + takeProfit + ", stopLoss=" + stopLoss + ", stock=" + stock.getName() + ", Investor=" + Investor + '}';
    }
}