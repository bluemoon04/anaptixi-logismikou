package com.example.app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.app.domain.Transaction;
import java.util.*;

public class WalletDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "wallet_db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "wallet";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_BALANCE = "balance";

    public WalletDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME + "("
                + COLUMN_USERNAME + " TEXT PRIMARY KEY, "
                + COLUMN_BALANCE + " REAL DEFAULT 0.0)";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Deposit amount for a specific user
    public void deposit(String username, double amount) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN_BALANCE, amount);

        // Check if the user exists
        Cursor cursor = db.query(TABLE_NAME, new String[]{COLUMN_BALANCE},
                COLUMN_USERNAME + "=?", new String[]{username}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            double currentBalance = cursor.getDouble(cursor.getColumnIndex(COLUMN_BALANCE));
            values.put(COLUMN_BALANCE, currentBalance + amount);
            db.update(TABLE_NAME, values, COLUMN_USERNAME + "=?", new String[]{username});
        } else {
            values.put(COLUMN_BALANCE, amount);
            db.insert(TABLE_NAME, null, values);
        }
        cursor.close();
    }

    // Withdraw amount for a specific user
    public void withdraw(String username, double amount) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);

        // Check if the user exists
        Cursor cursor = db.query(TABLE_NAME, new String[]{COLUMN_BALANCE},
                COLUMN_USERNAME + "=?", new String[]{username}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            double currentBalance = cursor.getDouble(cursor.getColumnIndex(COLUMN_BALANCE));
            if (currentBalance >= amount) {
                values.put(COLUMN_BALANCE, currentBalance - amount);
                db.update(TABLE_NAME, values, COLUMN_USERNAME + "=?", new String[]{username});
            } else {
                // Insufficient balance, show message or handle it
                cursor.close();
                return;
            }
        } else {
            // User not found, handle it
            cursor.close();
            return;
        }
        cursor.close();
    }

    // Get the balance of a specific user
    public double getBalance(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_NAME, new String[]{COLUMN_BALANCE},
                COLUMN_USERNAME + "=?", new String[]{username}, null, null, null);

        double balance = 0.0;
        if (cursor != null && cursor.moveToFirst()) {
            balance = cursor.getDouble(cursor.getColumnIndex(COLUMN_BALANCE));
        }
        cursor.close();
        return balance;
    }

}