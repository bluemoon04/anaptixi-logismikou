package com.example;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;


public class StockTest {
    @Test
    public void updatePrice(){
        Stock Stocka = new Stock("DOT", 6.89);
        Stocka.updatePrice(7.01);
        Assertions.assertEquals(7.01,Stocka. getPrice());
    }
    @Test
    public void updatePrice_listTest(){
        Stock Stocka = new Stock("DOT", 6.89);
        Assertions.assertEquals(1,Stocka. getLatestPrices().size());
        Stocka.updatePrice(7.01);
        Assertions.assertEquals(2,Stocka. getLatestPrices().size());
    }
}
