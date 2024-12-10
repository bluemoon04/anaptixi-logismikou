package com.example;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import  com.example.StockQuantity;
import  com.example.Stock;
import  com.example.Transaction;
public class StockQuantityTest {
    @Test
    public void addStock(){
        StockQuantity NewStockQuantity = new StockQuantity();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,3);
        NewStockQuantity.addStock(tras);
        Assertions.assertEquals(6.78 *3,NewStockQuantity.getTotalValue());
    }
    @Test
    public void addStock_Stocks_size(){
        StockQuantity NewStockQuantity = new StockQuantity();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,3);
        NewStockQuantity.addStock(tras);
        Assertions.assertEquals(1,NewStockQuantity.getStocks().size());
    }
    @Test
    public void recalculateTotalvalue(){
        StockQuantity NewStockQuantity = new StockQuantity();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,3);
        NewStockQuantity.addStock(tras);
        Assertions.assertEquals(6.78 *3,NewStockQuantity.getTotalValue());
        NewStockQuantity.addStock(tras);
        Assertions.assertEquals(6.78 *6,NewStockQuantity.getTotalValue());

    }
    @Test
    public void removeStock(){
        StockQuantity NewStockQuantity = new StockQuantity();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,3);
        NewStockQuantity.addStock(tras);
        Transaction tras1 = new Transaction("SELL",NewStock,3);
        boolean flag= NewStockQuantity.removeStock(tras1);
        Assertions.assertEquals(0,NewStockQuantity.getStocks().size());
        Assertions.assertEquals(0,NewStockQuantity.getTotalValue());
    }
    @Test
    public void removequantity(){
        StockQuantity NewStockQuantity = new StockQuantity();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,6);
        NewStockQuantity.addStock(tras);
        Assertions.assertEquals(6.78 *6,NewStockQuantity.getTotalValue());
        Transaction tras1 = new Transaction("SELL",NewStock,3);
        boolean flag = NewStockQuantity.removeStock(tras1);
        Assertions.assertEquals(6.78 *3,NewStockQuantity.getTotalValue());
        Assertions.assertEquals(1,NewStockQuantity.getStocks().size());

    }
}