package com.example;

public class investor extends GeneralAccount {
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
            StockQuantity.addStock(transaction); // Χρήση της μεθόδου addStock που διαχειρίζεται συναλλαγές τύπου BUY
            System.out.println("Bought " + quantity + " shares of " + stock.getName() + ".");
        } else if (type.equalsIgnoreCase("SELL")) {
            StockQuantity.removeStock(transaction); // Χρήση της μεθόδου removeStock που διαχειρίζεται συναλλαγές τύπου SELL
            System.out.println("Sold " + quantity + " shares of " + stock.getName() + ".");
        } else {
            System.out.println("Invalid transaction type. Must be 'BUY' or 'SELL'.");
        }
    }
    public void processMoneyTransfer(StockTransfer stockTransfer) {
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


    @Override
    public String toString() {
        return super.toString();
    }
}s