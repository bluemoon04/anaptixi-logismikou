package com.example.app.domain;
import org.junit.Assert;
import org.junit.Test;
import java.time.LocalDate;
public class ClosingStockPriceTest {
    @Test
    public void closingstockpriceTest(){
        Stock stock = new Stock("rty",5.0);
        LocalDate date = LocalDate.of(2024,12,01);
        ClosingStockPrice price = new ClosingStockPrice(stock,date,5.13);
        Assert.assertEquals(5.13,price.getClosingPrice(), 0.001);
    }

    @Test
    public void invalidclosingstockpriceTest(){
        Stock stock = new Stock("rty",5.0);
        LocalDate date = LocalDate.of(2024,12,01);
        ClosingStockPrice price = new ClosingStockPrice(stock,date,5.13);
        Assert.assertEquals(5.13,price.getClosingPrice(), 0.001);
        price.setClosingPrice(-1.23);
        Assert.assertEquals(5.13,price.getClosingPrice(), 0.001);

    }
    @Test
    public void StockDateTest(){
        Stock stock = new Stock("rty",5.0);
        LocalDate date = LocalDate.of(2024,12,01);
        ClosingStockPrice price = new ClosingStockPrice(stock,date,5.13);
        Assert.assertEquals(date,price.getDate());
        Assert.assertEquals(stock,price.getStock());


    }
}