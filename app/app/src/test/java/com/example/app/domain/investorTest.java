package com.example.app.domain;
import org.junit.Assert;
import org.junit.Test;
public class investorTest {
    @Test
    public void addstocks(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        john.addMoney(500.0);
        Stock stock = new Stock("hgf",7.0);
        Transaction transaction = new Transaction("BUY", stock, 10);
        john.executeTransaction(transaction);

        Assert.assertEquals(10, john.getStockQuantity().getStocks().get(stock).intValue());
    }

    @Test
    public void removestocks(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        john.addMoney(500.0);
        Stock stock = new Stock("hgf",7.0);
        Transaction transaction = new Transaction("BUY", stock, 10);
        john.executeTransaction(transaction);

        Assert.assertEquals(10, john.getStockQuantity().getStocks().get(stock).intValue());

        Transaction transaction1 = new Transaction("SELL", stock, 9);

        john.executeTransaction(transaction1);
        Assert.assertEquals(1, john.getStockQuantity().getStocks().get(stock).intValue());

        Transaction transaction2 = new Transaction("SELL", stock, 1);
        john.executeTransaction(transaction2);
        Assert.assertNull(john.getStockQuantity().getStocks().get(stock));

    }
    @Test
    public void addMoneyTest(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        john.addMoney(500.0);
        Assert.assertEquals(500.0,john.getWallet().getBalance(),0.001);

    }

    @Test
    public void removeMoneyTest(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        john.addMoney(500.0);
        Assert.assertEquals(500.0,john.getWallet().getBalance(),0.001);
        john.withdrawMoney(400);
        Assert.assertEquals(100.0,john.getWallet().getBalance(),0.001);



    }
    @Test
    public void invalidaddstocks(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        john.addMoney(500.0);
        Stock stock = new Stock("hgf",7.0);
        Transaction transaction = new Transaction("bUY", stock, 10);
        john.executeTransaction(transaction);

        Assert.assertNull(john.getStockQuantity().getStocks().get(stock));
    }


}