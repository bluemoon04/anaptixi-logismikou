package com.example;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.time.LocalDate;
public class ClosingStockPriceTest {
    @Test
    public void closingstockpriceTest(){
        Stock stock = new Stock("rty",5.0);
        LocalDate date = LocalDate.of(2024,12,01);
        ClosingStockPrice price = new ClosingStockPrice(stock,date,5.13);
        Assertions.assertEquals(5.13,price.getClosingPrice());
    }

    @Test
    public void invalidclosingstockpriceTest(){
        Stock stock = new Stock("rty",5.0);
        LocalDate date = LocalDate.of(2024,12,01);
        ClosingStockPrice price = new ClosingStockPrice(stock,date,5.13);
        Assertions.assertEquals(5.13,price.getClosingPrice());
        price.setClosingPrice(-1.23);
        Assertions.assertEquals(5.13,price.getClosingPrice());

    }
    @Test
    public void StockDateTest(){
        Stock stock = new Stock("rty",5.0);
        LocalDate date = LocalDate.of(2024,12,01);
        ClosingStockPrice price = new ClosingStockPrice(stock,date,5.13);
        Assertions.assertEquals(date,price.getDate());
        Assertions.assertEquals(stock,price.getStock());


    }
}