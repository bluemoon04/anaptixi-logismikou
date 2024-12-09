

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import app.ui.Wallet;


public class WalletTest {
    @Test
    public void deposit(){
        Wallet wallet1 = new Wallet();
        wallet1.deposit(50);
        Assertions.assertEquals(50,wallet1.balance);
    }
    @Test
    public void deposit_negative(){
        Wallet wallet1 = new Wallet();
        wallet1.deposit(-10);
        Assertions.assertEquals(0,wallet1.balance);
    }
    @Test
    public void withdraw(){
        Wallet wallet2 = new Wallet();
        wallet2.deposit(50);
        wallet2.withdraw(30);
        Assertions.assertEquals(20,wallet2.balance);
    }
    @Test
    public void withdraw_negative(){
        Wallet wallet2 = new Wallet();
        wallet2.deposit(50);
        wallet2.withdraw(-10);
        Assertions.assertEquals(50,wallet2.balance);
    }
    @Test
    public void withdraw_biggerAmount(){
        Wallet wallet2 = new Wallet();
        wallet2.deposit(50);
        wallet2.withdraw(60);
        Assertions.assertEquals(50,wallet2.balance);
    }
    @Test
    public void addTranasaction(){
        Wallet wallet2 = new Wallet();
        tranasaction1 = new transaction(30);
        Assertions.assertEquals(1,wallet2.transaction.size());
    }
}
