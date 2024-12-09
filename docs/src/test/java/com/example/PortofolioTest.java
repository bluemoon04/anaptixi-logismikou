package com.example;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import  com.example.Portofolio;
import  com.example.Stock;
import  com.example.Transaction;
public class PortofolioTest {
    @Test
    public void addStock(){
        Portofolio Newportofolio = new Portofolio();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,3);
        Newportofolio.addStock(tras);
        Assertions.assertEquals(6.78 *3,Newportofolio.getTotalValue());
    }
    @Test
    public void addStock_Stocks_size(){
        Portofolio Newportofolio = new Portofolio();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,3);
        Newportofolio.addStock(tras);
        Assertions.assertEquals(1,Newportofolio.getStocks().size());
    }
    @Test
    public void recalculateTotalvalue(){
        Portofolio Newportofolio = new Portofolio();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,3);
        Newportofolio.addStock(tras);
        Assertions.assertEquals(6.78 *3,Newportofolio.getTotalValue());
        Newportofolio.addStock(tras);
        Assertions.assertEquals(6.78 *6,Newportofolio.getTotalValue());

    }
    @Test
    public void removeStock(){
        Portofolio Newportofolio = new Portofolio();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,3);
        Newportofolio.addStock(tras);
        Transaction tras1 = new Transaction("SELL",NewStock,3);
        Newportofolio.removeStock(tras1);
        Assertions.assertEquals(0,Newportofolio.getStocks().size());
        Assertions.assertEquals(0,Newportofolio.getTotalValue());
    }
    @Test
    public void removequantity(){
        Portofolio Newportofolio = new Portofolio();
        Stock NewStock = new Stock("DOT", 6.78);
        Transaction tras = new Transaction("BUY",NewStock,6);
        Newportofolio.addStock(tras);
        Assertions.assertEquals(6.78 *6,Newportofolio.getTotalValue());
        Transaction tras1 = new Transaction("SELL",NewStock,3);
        Newportofolio.removeStock(tras1);
        Assertions.assertEquals(6.78 *3,Newportofolio.getTotalValue());
        Assertions.assertEquals(1,Newportofolio.getStocks().size());

    }
}