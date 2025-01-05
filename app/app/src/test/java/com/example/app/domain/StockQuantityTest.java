package com.example.app.domain;
import org.junit.Assert;
import org.junit.Test;
import  com.example.app.domain.StockQuantity;
import  com.example.app.domain.Stock;
import  com.example.app.domain.Transaction;
public class StockQuantityTest {
    @Test
    public void addStock(){
        StockQuantity NewStockQuantity = new StockQuantity();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,3);
        NewStockQuantity.addStock(tras);
        Assert.assertEquals(6.78 *3,NewStockQuantity.getTotalValue(),0.001);
    }
    @Test
    public void addStock_Stocks_size(){
        StockQuantity NewStockQuantity = new StockQuantity();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,3);
        NewStockQuantity.addStock(tras);
        Assert.assertEquals(1,NewStockQuantity.getStocks().size());
    }
    @Test
    public void recalculateTotalvalue(){
        StockQuantity NewStockQuantity = new StockQuantity();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,3);
        NewStockQuantity.addStock(tras);
        Assert.assertEquals(6.78 *3,NewStockQuantity.getTotalValue(),0.001);
        NewStockQuantity.addStock(tras);
        Assert.assertEquals(6.78 *6,NewStockQuantity.getTotalValue(),0.001);

    }
    @Test
    public void removeStock(){
        StockQuantity NewStockQuantity = new StockQuantity();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,3);
        NewStockQuantity.addStock(tras);
        Transaction tras1 = new Transaction("SELL",NewStock,3);
        boolean flag= NewStockQuantity.removeStock(tras1);
        Assert.assertEquals(0,NewStockQuantity.getStocks().size());
        Assert.assertEquals(0,NewStockQuantity.getTotalValue(),0.001);
    }
    @Test
    public void removequantity(){
        StockQuantity NewStockQuantity = new StockQuantity();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,6);
        NewStockQuantity.addStock(tras);
        Assert.assertEquals(6.78 *6,NewStockQuantity.getTotalValue(),0.001);
        Transaction tras1 = new Transaction("SELL",NewStock,3);
        boolean flag = NewStockQuantity.removeStock(tras1);
        Assert.assertEquals(6.78 *3,NewStockQuantity.getTotalValue(),0.001);
        Assert.assertEquals(1,NewStockQuantity.getStocks().size());

    }
}