package com.example.app.domain;

import java.util.*;
import java.time.*;

public class GeneralAccount {
    private String username;
    private String password;
    private String Type;
    private int id;
    private LocalDateTime time;
    private boolean verified;
    private String mail;

    public static Map<String,GeneralAccount> registerlist = new HashMap<>();

    GeneralAccount(String username, String password, String Type, int id, String mail) {
        this.username = username;
        this.password = password;
        this.Type = Type;
        this.id = id;
        this.mail = mail;
        this.verified = false;
    }



    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getType() {
        return Type;
    }

    public String getId() {
        return String.valueOf(id);
    }

    public String toString() {
        return "username:" + username + "\n" + "password:" + password + "\n" + "Type:" + Type + "\n" + "Id:" + id;
    }

    public void verifiedAccount() {
        this.verified = true;
    }


    public static boolean register(String username,String password,String Tyrpe,int id,String mail){
        if(registerlist.containsKey(username)){
            System.out.println("Username already exist");
            return false;
        }

        GeneralAccount newAccount = new GeneralAccount(username,password,Tyrpe,id,mail);
        registerlist.put(username,newAccount);
        System.out.println("Register");
        return true;

    }

    public boolean sighin(String username,String password){
        GeneralAccount account = registerlist.get(username);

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