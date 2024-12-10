package com.example;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class AutomaticBuySellTest {

    @Test
    public void AutoBuyTest(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        Stock Stocka = new Stock("DOT", 6.89);
        john.addMoney(2000);
        AutomaticBuySell autoTrade = new AutomaticBuySell(6.0, 10, 100.0, 40.0, Stocka, john);
        Stocka.updatePrice(5.0);
        autoTrade.evaluateAndExecute();
        Assertions.assertEquals(10, john.getStockQuantity().getStocks().get(Stocka).intValue());
        Assertions.assertEquals(1950.0, john.getWallet().getBalance());
        Assertions.assertTrue(john.getStockQuantity().getStocks().containsKey(Stocka));

    }
    @Test
    public void AutoSellTest(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        Stock Stocka = new Stock("DOT", 6.89);
        john.addMoney(2000);
        AutomaticBuySell autoTrade = new AutomaticBuySell(6.0, 10, 10.0, 2.0, Stocka, john);
        Stocka.updatePrice(5.0);
        autoTrade.evaluateAndExecute();
        Assertions.assertEquals(10, john.getStockQuantity().getStocks().get(Stocka).intValue());
        Assertions.assertEquals(1950.0, john.getWallet().getBalance());
        Stocka.updatePrice(20.0);
        autoTrade.evaluateAndExecute();
        Assertions.assertEquals(2150.0, john.getWallet().getBalance());

    }
    @Test
    public void AutoLossTest(){
        investor john = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        Stock Stocka = new Stock("DOT", 6.89);
        john.addMoney(2000);
        AutomaticBuySell autoTrade = new AutomaticBuySell(6.0, 10, 10, 4, Stocka, john);
        Stocka.updatePrice(5.0);
        autoTrade.evaluateAndExecute();
        Assertions.assertEquals(10, john.getStockQuantity().getStocks().get(Stocka).intValue());
        Assertions.assertEquals(1950.0, john.getWallet().getBalance());
        Stocka.updatePrice(3.0);
        autoTrade.evaluateAndExecute();
        Assertions.assertEquals(1980.0, john.getWallet().getBalance());

    }

}