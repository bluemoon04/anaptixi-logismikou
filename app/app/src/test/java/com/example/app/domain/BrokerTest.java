package com.example.app.domain;
import org.junit.Assert;
import org.junit.Test;

public class BrokerTest {
    @Test
    public void AddClientTest(){
        Broker broker = new Broker("Olympia","4444","Broker",6,"olympiakopanou@gmail.com",0.5,1000);
        investor client = new investor("Alex","45geiasas54","Investor",7,"alexvas@gmail.com");
        broker.addInvestor(client);
        Assert.assertTrue(broker.getManagedClients().contains(client));
    }
    @Test
    public void MoneyTransferTest(){
        Broker broker = new Broker("Olympia","4444","Broker",6,"olympiakopanou@gmail.com",0.5,1000);
        investor client = new investor("Alex","45geiasas54","Investor",7,"alexvas@gmail.com");
        broker.addMoney(6000);
        client.addMoney(100000);
        StockTransfer transfer = new StockTransfer(client,broker,4000);
        broker.processMoneyTransfer(transfer);

        double expectedBrokerBalance = 6000.0 - (4000.0 - (4000.0 * 0.5));
        double expectedInvestorBalance = 100000 + (4000.0-(4000.0 * 0.5)) ;
        Assert.assertEquals(expectedBrokerBalance, broker.getWallet().getBalance(), 0.001);
        Assert.assertEquals(expectedInvestorBalance, client.getWallet().getBalance(),0.001);

    }
    @Test
    public void BrokerwalletTest(){
        Broker broker = new Broker("Olympia","4444","Broker",6,"olympiakopanou@gmail.com",0.5,1000);
        broker.addMoney(6000);
        Assert.assertEquals(6000, broker.getWallet().getBalance(), 0.001);
        broker.withdrawMoney(4000);
        Assert.assertEquals(2000, broker.getWallet().getBalance(),0.001);

    }
    @Test
    public void invalidMoneyTransferTest(){
        Broker broker = new Broker("Olympia","4444","Broker",6,"olympiakopanou@gmail.com",0.05,1000);
        investor client = new investor("Alex","45geiasas54","Investor",7,"alexvas@gmail.com");
        broker.addMoney(6000);
        client.addMoney(100000);
        StockTransfer transfer = new StockTransfer(client,broker,8000);
        broker.processMoneyTransfer(transfer);

        Assert.assertEquals(6000, broker.getWallet().getBalance(), 0.001);
        Assert.assertEquals(100000, client.getWallet().getBalance(),0.001);

    }
    @Test
    public void removestocks(){
        Broker john = new Broker("Olympia","4444","Broker",6,"olympiakopanou@gmail.com",0.05,1000);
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
    public void addstocks(){
        Broker john = new Broker("Olympia","4444","Broker",6,"olympiakopanou@gmail.com",0.05,1000);
        john.addMoney(500.0);
        Stock stock = new Stock("hgf",7.0);
        Transaction transaction = new Transaction("BUY", stock, 10);
        john.executeTransaction(transaction);

        Assert.assertEquals(10, john.getStockQuantity().getStocks().get(stock).intValue());
    }

}