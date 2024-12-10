package com.example;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class BrokerTransactionTest {

    @Test
    public void ConstructorTest(){
        Stock stock = new Stock("ASD",5.9);
        BrokerTransaction Transaction = new BrokerTransaction("BUY",stock,4,34);
        Assertions.assertEquals(5.9,Transaction.getStock().getPrice());
        Assertions.assertEquals(4,Transaction.getQuantity());
        Assertions.assertEquals("BUY",Transaction.getTransactionType());
        Assertions.assertEquals(34,Transaction.getId());
    }
    @Test
    public void setTransactionTypeTest(){
        Stock stock = new Stock("ASD",5.9);
        BrokerTransaction Transaction = new BrokerTransaction("BUY",stock,4,34);
        Transaction.setTransactionType("SELL");
        Assertions.assertEquals("SELL",Transaction.getTransactionType());


    }
    @Test
    public void invalidsetTransactionTypeTest(){
        Stock stock = new Stock("ASD",5.9);
        BrokerTransaction Transaction = new BrokerTransaction("BUY",stock,4,34);
        Transaction.setTransactionType("sell");
        Assertions.assertEquals("BUY",Transaction.getTransactionType());


    }
    @Test
    public void invalidQuantityTest(){
        Stock stock = new Stock("ASD",5.9);
        BrokerTransaction Transaction = new BrokerTransaction("BUY",stock,4,34);
        Transaction.setQuantity(-1);
        Assertions.assertEquals(4,Transaction.getQuantity());
    }



}