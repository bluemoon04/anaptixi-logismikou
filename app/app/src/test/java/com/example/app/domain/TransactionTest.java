package com.example.app.domain;

import org.junit.Assert;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
public class TransactionTest {
    @Test
    public void validTransactionCreation() {
        Stock stock = new Stock("DOT", 6.78);
        Transaction transaction = new Transaction("BUY", stock, 3);
        Assert.assertEquals("BUY", transaction.getTransactionType());
        Assert.assertEquals(stock, transaction.getStock());
        Assert.assertEquals(3, transaction.getQuantity());
    }

    @Test
    public void setQuantity_negative() {
        Stock stock = new Stock("DOT", 6.78);
        Transaction transaction = new Transaction("BUY", stock, 3);

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        transaction.setQuantity(-2);
        Assert.assertTrue(outContent.toString().contains("Quantity cannot be negative."));

        System.setOut(System.out); // Επαναφορά της εξόδου στην κονσόλα
    }

    @Test
    public void setType_trasaction(){
        Stock stock = new Stock("DOT", 6.78);
        Transaction transaction = new Transaction("BUY", stock, 3);
        transaction.setTransactionType("SELL");
        Assert.assertEquals("SELL",transaction.getTransactionType());
    }

}