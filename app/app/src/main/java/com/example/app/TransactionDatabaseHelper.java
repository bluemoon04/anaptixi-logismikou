package com.example.app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class TransactionDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "transactions_db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "transactions";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_STOCK_NAME = "stock_name";
    private static final String COLUMN_TRANSACTION_TYPE = "transaction_type";  // BUY or SELL
    private static final String COLUMN_QUANTITY = "quantity";

    public TransactionDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME + "("
                + COLUMN_USERNAME + " TEXT, "
                + COLUMN_STOCK_NAME + " TEXT, "
                + COLUMN_TRANSACTION_TYPE + " TEXT, "
                + COLUMN_QUANTITY + " INTEGER)";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Add a transaction to the database
    public void addTransaction(String username, String stockName, String transactionType, int quantity) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN_STOCK_NAME, stockName);
        values.put(COLUMN_TRANSACTION_TYPE, transactionType);
        values.put(COLUMN_QUANTITY, quantity);

        db.insert(TABLE_NAME, null, values);
        db.close();
    }

    // Retrieve stocks for a specific user
    public Cursor getUserStocks(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_NAME,
                new String[]{COLUMN_STOCK_NAME, COLUMN_TRANSACTION_TYPE, COLUMN_QUANTITY},
                COLUMN_USERNAME + "=?",
                new String[]{username}, null, null, null);
    }
}
