package com.example.app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.app.domain.Broker;
import com.example.app.domain.GeneralAccount;
import com.example.app.domain.investor;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 2;
    private static final String DATABASE_NAME = "accounts.db";


    private static final String TABLE_ACCOUNTS = "accounts";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_TYPE = "type";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_VERIFIED = "verified";
    private static final String COLUMN_COMMISSION_RATE = "commission_rate";
    private static final String COLUMN_MINIMUM_AMOUNT ="Minimum_Amount" ;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_ACCOUNTS_TABLE = "CREATE TABLE " + TABLE_ACCOUNTS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY, " +
                COLUMN_USERNAME + " TEXT UNIQUE, " +
                COLUMN_PASSWORD + " TEXT, " +
                COLUMN_TYPE + " TEXT, " +
                COLUMN_EMAIL + " TEXT, " +
                COLUMN_VERIFIED + " INTEGER DEFAULT 0, " +
                COLUMN_COMMISSION_RATE + " REAL DEFAULT 0.05, " + // Default commission rate
                COLUMN_MINIMUM_AMOUNT + " REAL DEFAULT 100.0)";   // Default minimum amount
        db.execSQL(CREATE_ACCOUNTS_TABLE);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            // Add missing columns for brokers
            db.execSQL("ALTER TABLE " + TABLE_ACCOUNTS + " ADD COLUMN " + COLUMN_COMMISSION_RATE + " REAL DEFAULT 0.05");
            db.execSQL("ALTER TABLE " + TABLE_ACCOUNTS + " ADD COLUMN " + COLUMN_MINIMUM_AMOUNT + " REAL DEFAULT 100.0");
        }
    }

    public boolean addInvestor(investor account) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, account.getId());
        values.put(COLUMN_USERNAME, account.getUsername());
        values.put(COLUMN_PASSWORD, account.getPassword());
        values.put(COLUMN_TYPE, "Investor"); // Explicitly set type as Investor
        values.put(COLUMN_EMAIL, account.getMail());
        values.put(COLUMN_VERIFIED, account.isVerified() ? 1 : 0);

        long result = db.insert(TABLE_ACCOUNTS, null, values);
        db.close();

        return result != -1; // Return true if insert was successful
    }

    // Add a broker to the database
    public boolean addBroker(Broker account) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, account.getId());
        values.put(COLUMN_USERNAME, account.getUsername());
        values.put(COLUMN_PASSWORD, account.getPassword());
        values.put(COLUMN_TYPE, "Broker"); // Explicitly set type as Broker
        values.put(COLUMN_EMAIL, account.getMail());
        values.put(COLUMN_VERIFIED, account.isVerified() ? 1 : 0);

        long result = db.insert(TABLE_ACCOUNTS, null, values);
        db.close();

        return result != -1; // Return true if insert was successful
    }

    public investor getInvestor(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ACCOUNTS, null,
                COLUMN_USERNAME + "=? AND " + COLUMN_TYPE + "=?",
                new String[]{username, "Investor"}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
            String password = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PASSWORD));
            String email = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL));
            boolean verified = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_VERIFIED)) == 1;

            investor account = new investor(username, password, "Investor", id, email);
            if (verified) {
                account.verifiedAccount();
            }
            cursor.close();
            return account;
        }

        if (cursor != null) cursor.close();
        return null;
    }
    public Broker getBroker(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ACCOUNTS, null,
                COLUMN_USERNAME + "=? AND " + COLUMN_TYPE + "=?",
                new String[]{username, "Broker"}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
            String password = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PASSWORD));
            String email = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL));
            boolean verified = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_VERIFIED)) == 1;

            Broker account = new Broker(username, password, "Broker", id, email, 0.05, 100.0); // Default values for commission and minimum amount
            if (verified) {
                account.verifiedAccount();
            }
            cursor.close();
            return account;
        }

        if (cursor != null) cursor.close();
        return null;
    }
    public GeneralAccount getAccount(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ACCOUNTS, null,
                COLUMN_USERNAME + "=?", new String[]{username}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
            String password = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PASSWORD));
            String type = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TYPE));
            String email = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL));
            boolean verified = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_VERIFIED)) == 1;

            if ("Investor".equalsIgnoreCase(type)) {
                // Create and return an investor object
                investor account = new investor(username, password, type, id, email);
                if (verified) {
                    account.verifiedAccount();
                }
                cursor.close();
                return account;

            } else if ("Broker".equalsIgnoreCase(type)) {
                // Retrieve broker-specific fields
                double commissionRate = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_COMMISSION_RATE));
                double minimumAmount = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_MINIMUM_AMOUNT));

                // Create and return a broker object
                Broker account = new Broker(username, password, type, id, email, commissionRate, minimumAmount);
                if (verified) {
                    account.verifiedAccount();
                }
                cursor.close();
                return account;

            } else {
                // Unknown account type
                cursor.close();
                return null;
            }
        }

        if (cursor != null) cursor.close();
        return null; // No account found
    }

    public List<String> getBrokers() {
        List<String> brokers = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ACCOUNTS, new String[]{COLUMN_USERNAME},
                COLUMN_TYPE + "=?", new String[]{"Broker"}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String brokerUsername = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME));
                brokers.add(brokerUsername);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return brokers;
    }
}