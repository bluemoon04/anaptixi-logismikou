package com.example;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PortofolioTest {
    @Test
    public void addStock(){
        Portofolio Newportofolio = new Portofolio();
        Stock NewStock = new Stock("DOT", 6.78);
        Newportofolio.addStock(NewStock,3);
        Assertions.assertEquals(6.78 *3,Newportofolio.totalvalue);
    }
    @Test
    public void addStock_Stocks_size(){
        Portofolio Newportofolio = new Portofolio();
        Stock NewStock = new Stock("DOT", 6.78);
        Newportofolio.addStock(NewStock,3);
        Assertions.assertEquals(1,Newportofolio.Stocks.size());
    }
    @Test
    public void recalculateTotalvalue(){
        Portofolio Newportofolio = new Portofolio();
        Stock NewStock = new Stock("DOT", 6.78);
        Newportofolio.addStock(NewStock,3);
        Assertions.assertEquals(6.78 *3,Newportofolio.totalvalue);
        Newportofolio.addStock(NewStock,3);
        Assertions.assertEquals(6.78 *6,Newportofolio.totalvalue);

    }
    @Test
    public void removeStock(){
        Portofolio Newportofolio = new Portofolio();
        Stock NewStock = new Stock("DOT", 6.78);
        Newportofolio.addStock(NewStock,3);
        Newportofolio.removeStock(NewStock,3);
        Assertions.assertEquals(0,Newportofolio.Stocks.size());
        Assertions.assertEquals(0,Newportofolio.totalvalue);
    }
    @Test
    public void removequantity(){
        Portofolio Newportofolio = new Portofolio();
        Stock NewStock = new Stock("DOT", 6.78);
        Newportofolio.addStock(NewStock,6);
        Assertions.assertEquals(6.78 *6,Newportofolio.totalvalue);
        Newportofolio.removeStock(NewStock,3);
        Assertions.assertEquals(6.78 *3,Newportofolio.totalvalue);
        Assertions.assertEquals(1,Newportofolio.Stocks.size());

    }
}