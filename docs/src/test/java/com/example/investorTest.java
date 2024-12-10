package com.example;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
public class investorTest {
    @Test
    public void addstocks(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        john.addMoney(500.0);
        Stock stock = new Stock("hgf",7.0);
        Transaction transaction = new Transaction("BUY", stock, 10);
        john.executeTransaction(transaction);

        Assertions.assertEquals(10, john.getStockQuantity().getStocks().get(stock).intValue());
    }

    @Test
    public void removestocks(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        john.addMoney(500.0);
        Stock stock = new Stock("hgf",7.0);
        Transaction transaction = new Transaction("BUY", stock, 10);
        john.executeTransaction(transaction);

        Assertions.assertEquals(10, john.getStockQuantity().getStocks().get(stock).intValue());

        Transaction transaction1 = new Transaction("SELL", stock, 9);

        john.executeTransaction(transaction1);
        Assertions.assertEquals(1, john.getStockQuantity().getStocks().get(stock).intValue());

        Transaction transaction2 = new Transaction("SELL", stock, 1);
        john.executeTransaction(transaction2);
        Assertions.assertNull(john.getStockQuantity().getStocks().get(stock), "The method should return null.");

    }
    @Test
    public void addMoneyTest(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        john.addMoney(500.0);
        Assertions.assertEquals(500.0,john.getWallet().getBalance());

    }

    @Test
    public void removeMoneyTest(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        john.addMoney(500.0);
        Assertions.assertEquals(500.0,john.getWallet().getBalance());
        john.withdrawMoney(400);
        Assertions.assertEquals(100.0,john.getWallet().getBalance());



    }
    @Test
    public void invalidaddstocks(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        john.addMoney(500.0);
        Stock stock = new Stock("hgf",7.0);
        Transaction transaction = new Transaction("bUY", stock, 10);
        john.executeTransaction(transaction);

        Assertions.assertNull(john.getStockQuantity().getStocks().get(stock), "The method should return null.");
    }


}