package com.example.app.domain;
import org.junit.Assert;
import org.junit.Test;

public class AutomaticBuySellTest {

    @Test
    public void AutoBuyTest(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        Stock Stocka = new Stock("DOT", 6.89);
        john.addMoney(2000);
        AutomaticBuySell autoTrade = new AutomaticBuySell(6.0, 10, 100.0, 40.0, Stocka, john);
        Stocka.updatePrice(5.0);
        autoTrade.evaluateAndExecute();
        Assert.assertEquals(10, john.getStockQuantity().getStocks().get(Stocka).intValue());
        Assert.assertEquals(1950.0, john.getWallet().getBalance(), 0.001);
        Assert.assertTrue(john.getStockQuantity().getStocks().containsKey(Stocka));

    }
    @Test
    public void AutoSellTest(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        Stock Stocka = new Stock("DOT", 6.89);
        john.addMoney(2000);
        AutomaticBuySell autoTrade = new AutomaticBuySell(6.0, 10, 10.0, 2.0, Stocka, john);
        Stocka.updatePrice(5.0);
        autoTrade.evaluateAndExecute();
        Assert.assertEquals(10, john.getStockQuantity().getStocks().get(Stocka).intValue());
        Assert.assertEquals(1950.0, john.getWallet().getBalance(), 0.001);
        Stocka.updatePrice(20.0);
        autoTrade.evaluateAndExecute();
        Assert.assertEquals(2150.0, john.getWallet().getBalance(),0.001);

    }
    @Test
    public void AutoLossTest(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        Stock Stocka = new Stock("DOT", 6.89);
        john.addMoney(2000);
        AutomaticBuySell autoTrade = new AutomaticBuySell(6.0, 10, 10, 4, Stocka, john);
        Stocka.updatePrice(5.0);
        autoTrade.evaluateAndExecute();
        Assert.assertEquals(10, john.getStockQuantity().getStocks().get(Stocka).intValue());
        Assert.assertEquals(1950.0, john.getWallet().getBalance(), 0.001);
        Stocka.updatePrice(3.0);
        autoTrade.evaluateAndExecute();
        Assert.assertEquals(1980.0, john.getWallet().getBalance(),0.001);

    }

}