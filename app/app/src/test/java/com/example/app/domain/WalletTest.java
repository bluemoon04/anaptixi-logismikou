package com.example.app.domain;

import org.junit.Assert;
import org.junit.Test;



public class WalletTest {
    @Test
    public void deposit(){
        Wallet wallet1 = new Wallet();
        wallet1.deposit(50);
        Assert.assertEquals(50,wallet1.getBalance(),0.001);
    }
    @Test
    public void deposit_negative(){
        Wallet wallet1 = new Wallet();
        wallet1.deposit(-10);
        Assert.assertEquals(0,wallet1.getBalance(),0.001);
    }
    @Test
    public void withdraw(){
        Wallet wallet2 = new Wallet();
        wallet2.deposit(50);
        wallet2.withdraw(30);
        Assert.assertEquals(20,wallet2.getBalance(),0.001);
    }
    @Test
    public void withdraw_negative(){
        Wallet wallet2 = new Wallet();
        wallet2.deposit(50);
        wallet2.withdraw(-10);
        Assert.assertEquals(50,wallet2.getBalance(),0.001);
    }
    @Test
    public void withdraw_biggerAmount(){
        Wallet wallet2 = new Wallet();
        wallet2.deposit(50);
        wallet2.withdraw(60);
        Assert.assertEquals(50,wallet2.getBalance(),0.001);
    }
    @Test
    public void addTranasaction(){
        Wallet wallet2 = new Wallet();
        Transaction transaction1 = new Transaction("BUY", new Stock("DOT", 6.78), 3);
        wallet2.addtransaction(transaction1);
        Assert.assertEquals(1,wallet2.getTransaction().size());
    }
}
