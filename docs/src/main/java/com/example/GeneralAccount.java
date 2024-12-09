package com.example;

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
}