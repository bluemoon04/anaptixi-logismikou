package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
public class TransactionTest {
    @Test
    public void validTransactionCreation() {
        Stock stock = new Stock("DOT", 6.78);
        Transaction transaction = new Transaction("BUY", stock, 3);
        Assertions.assertEquals("BUY", transaction.getTransactionType());
        Assertions.assertEquals(stock, transaction.getStock());
        Assertions.assertEquals(3, transaction.getQuantity());
    }

    @Test
    public void setQuantity_negative() {
        Stock stock = new Stock("DOT", 6.78);
        Transaction transaction = new Transaction("BUY", stock, 3);

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        transaction.setQuantity(-2);
        Assertions.assertTrue(outContent.toString().contains("Quantity cannot be negative."));

        System.setOut(System.out); // Επαναφορά της εξόδου στην κονσόλα
    }

    @Test
    public void setType_trasaction(){
        Stock stock = new Stock("DOT", 6.78);
        Transaction transaction = new Transaction("BUY", stock, 3);
        transaction.setTransactionType("SELL");
        Assertions.assertEquals("SELL",transaction.getTransactionType());
    }

}