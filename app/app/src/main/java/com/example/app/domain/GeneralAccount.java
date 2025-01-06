package com.example.app.domain;

import android.content.Context;

import com.example.app.DatabaseHelper;

public class GeneralAccount {

    private String username;
    private String password;
    private String type;
    private int id;
    private boolean verified;
    private String mail;

    private Wallet wallet;
    private static DatabaseHelper dbHelper;

    public GeneralAccount(String username, String password, String type, int id, String mail) {
        this.username = username;
        this.password = password;
        this.type = type;
        this.id = id;
        this.mail = mail;
        this.verified = false;
        this.wallet = new Wallet();
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getType() {
        return type;
    }

    public String getId() {
        return String.valueOf(id);
    }

    public String getMail() {
        return mail;
    }

    public boolean isVerified() {
        return verified;
    }

    public void verifiedAccount() {
        this.verified = true;
    }

    public static void initializeDatabase(Context context) {
        if (dbHelper == null) {
            dbHelper = new DatabaseHelper(context);
        }
    }

    public static GeneralAccount getAccount(String username) {
        return dbHelper.getAccount(username);
    }



    public static boolean register(String username, String password, String type, int id, String mail) {

        if (dbHelper.getInvestor(username) != null) {
            System.out.println("Username already exists");
            return false;
        }
        if (dbHelper.getBroker(username) != null) {
            System.out.println("Username already exists");
            return false;
        }
        if(type == "Investor") {
            investor account = new investor(username, password, type, id, mail);
            dbHelper.addInvestor(account);
        }else {
            Broker account = new Broker(username, password, type, id, mail,0.1,2);
            dbHelper.addBroker(account);
        }
        return true;
    }

    public Wallet getWallet() {
        return this.wallet;
    }

    public static boolean signIn(String username, String password) {
        GeneralAccount account = dbHelper.getAccount(username);
        return account != null && account.getPassword().equals(password);
    }
}
