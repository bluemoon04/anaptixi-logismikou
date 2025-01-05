package com.example.app.domain;
import org.junit.Assert;
import org.junit.Test;
public class BrokerTransactionTest {

    @Test
    public void ConstructorTest(){
        Stock stock = new Stock("ASD",5.9);
        BrokerTransaction Transaction = new BrokerTransaction("BUY",stock,4,34);
        Assert.assertEquals(5.9,Transaction.getStock().getPrice(), 0.001);
        Assert.assertEquals(4,Transaction.getQuantity());
        Assert.assertEquals("BUY",Transaction.getTransactionType());
        Assert.assertEquals(34,Transaction.getId());
    }
    @Test
    public void setTransactionTypeTest(){
        Stock stock = new Stock("ASD",5.9);
        BrokerTransaction Transaction = new BrokerTransaction("BUY",stock,4,34);
        Transaction.setTransactionType("SELL");
        Assert.assertEquals("SELL",Transaction.getTransactionType());


    }
    @Test
    public void invalidsetTransactionTypeTest(){
        Stock stock = new Stock("ASD",5.9);
        BrokerTransaction Transaction = new BrokerTransaction("BUY",stock,4,34);
        Transaction.setTransactionType("sell");
        Assert.assertEquals("BUY",Transaction.getTransactionType());


    }
    @Test
    public void invalidQuantityTest(){
        Stock stock = new Stock("ASD",5.9);
        BrokerTransaction Transaction = new BrokerTransaction("BUY",stock,4,34);
        Transaction.setQuantity(-1);
        Assert.assertEquals(4,Transaction.getQuantity());
    }



}