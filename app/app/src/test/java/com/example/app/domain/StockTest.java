package com.example.app.domain;
import org.junit.Assert;
import org.junit.Test;


public class StockTest {
    @Test
    public void updatePrice(){
        Stock Stocka = new Stock("DOT", 6.89);
        Stocka.updatePrice(7.01);
        Assert.assertEquals(7.01,Stocka. getPrice(), 0.001);
    }
    @Test
    public void updatePrice_listTest(){
        Stock Stocka = new Stock("DOT", 6.89);
        Assert.assertEquals(1,Stocka. getLatestPrices().size());
        Stocka.updatePrice(7.01);
        Assert.assertEquals(2,Stocka. getLatestPrices().size());
    }
}
