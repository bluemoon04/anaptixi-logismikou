package com.example;
import java.util.*;
public class Signin_register {
    private Map<String,GeneralAccount> register;

    public Signin_register(){
        this.register=new HashMap<>();
    }

    public boolean register(String username,String password,String Tyrpe,int id,String mail){
        if(register.containsKey(username)){
            System.out.println("Username already exist");
            return false;
        }

        GeneralAccount newAccount = new GeneralAccount(username,password,Tyrpe,id,mail);
        this.register.put(username,newAccount);
        System.out.println("Register");
        return true;

    }

    public boolean sighin(String username,String password){
        GeneralAccount account = register.get(username);

        if(account!=null && account.getPassword().equals(password)){
            System.out.println("Sign in successfull");
            return true;
        }
        else{
            System.out.println("Invalid username or password");
            return false;
        }

    }

    
}
