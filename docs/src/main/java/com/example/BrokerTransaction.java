package com.example;
public class BrokerTransaction extends Transaction {
    private String transactionType;
    private Stock stock;
    private int quantity;
    private int id;

    BrokerTransaction(String transactionType, Stock stock, int quantity,int id){
        super(transactionType,stock,quantity);
        this.id=id;
    }
    public int getId() {
        return id;
    }

    public String getTransactionType() {
        return super.getTransactionType();
    }

    public Stock getStock() {
        return super.getStock();
    }

    public int getQuantity() {
        return super.getQuantity();
    }


    
    public void setTransactionType(String transactionType) {
        if (transactionType.equals("BUY") || transactionType.equals("SELL")) {
            System.out.println("Invalid transaction type. Must be 'BUY' or 'SELL'.");
            super.setTransactionType(transactionType);
            
        }
        else{
        System.out.println("Invalid transaction type. Must be 'BUY' or 'SELL'.");
        }


    }

    public void setStock(Stock stock) {
        super.setStock(stock);}

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            System.out.println("Quantity cannot be negative.");
        }
        super.setQuantity(quantity);
    }
    public String toString(){
        return super.toString()+" id:"+id;
    }
}