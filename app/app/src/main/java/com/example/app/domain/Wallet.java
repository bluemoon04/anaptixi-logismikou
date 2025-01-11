package com.example.app.domain;
import java.util.ArrayList;
import java.util.List;

public class Wallet{
    private double balance;
    private List<Transaction> transaction;

    public Wallet(){
        this.balance=0.0;
        this.transaction=new ArrayList<>();
        }
    public double getBalance(){
        return this.balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount<=0){
            System.out.println("you gave an negative amount");
        }
        else{
            this.balance+=amount;
        }
    }
    public void withdraw(double amount){
        if(amount<=0){
            System.out.println("you gave an negative amount");
        }
        else if(this.balance-amount<0){
            System.out.println("you dont have this amount to withdraw");
        }
        else{
            this.balance-=amount;
        }
        }
    public void addtransaction(Transaction a){
        this.transaction.add(a);
    }

    public List<Transaction> getTransaction(){
        return transaction;
    }
}
    

