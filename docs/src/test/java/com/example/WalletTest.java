

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import app.ui.Wallet;


public class WalletTest {
    @Test
    public void deposit(){
        wallet1 = new wallet();
        wallet1.deposit(50);
        Assertions.assertEquals(50,wallet1.balance);
    }
    @Test
    public void deposit_negative(){
        wallet1 = new wallet();
        wallet1.deposit(-10);
        Assertions.assertEquals(0,wallet1.balance);
    }
    @Test
    public void withdraw(){
        wallet2 = new wallet();
        wallet2.deposit(50);
        wallet2.withdraw(30);
        Assertions.assertEquals(20,wallet2.balance);
    }
    @Test
    public void withdraw_negative(){
        wallet2 = new wallet();
        wallet2.deposit(50);
        wallet2.withdraw(-10);
        Assertions.assertEquals(50,wallet2.balance);
    }
    @Test
    public void withdraw_biggerAmount(){
        wallet2 = new wallet();
        wallet2.deposit(50);
        wallet2.withdraw(60);
        Assertions.assertEquals(50,wallet2.balance);
    }
    @Test
    public void addTranasaction(){
        wallet2 = new wallet();
        tranasaction1 = new transaction(30);
        Assertions.assertEquals(1,wallet2.transaction.size());
    }
}
