package com.example.app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.app.domain.Stock;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StockDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "stock_transactions_db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "stock_transactions";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_STOCK_NAME = "stock_name";
    private static final String COLUMN_TRANSACTION_TYPE = "transaction_type";  // BUY or SELL
    private static final String COLUMN_QUANTITY = "quantity";
    private static final String COLUMN_PRICE = "price";
    private static final String COLUMN_TIMESTAMP = "timestamp";

    private final Context context;
    private final String databasePath;

    public StockDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        this.context = context;
        this.databasePath = context.getDatabasePath(DATABASE_NAME).getPath();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME + "(" +
                COLUMN_USERNAME + " TEXT, " +
                COLUMN_STOCK_NAME + " TEXT, " +
                COLUMN_TRANSACTION_TYPE + " TEXT, " +
                COLUMN_QUANTITY + " INTEGER, " +
                COLUMN_PRICE + " REAL, " +
                COLUMN_TIMESTAMP + " TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public void copyDatabaseFromAssets() {
        if (doesDatabaseExist()) {
            return;
        }

        try (InputStream inputStream = context.getAssets().open(DATABASE_NAME);
             OutputStream outputStream = new FileOutputStream(databasePath)) {

            File databaseDir = new File(databasePath).getParentFile();
            if (databaseDir != null && !databaseDir.exists()) {
                databaseDir.mkdirs();
            }

            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }
            outputStream.flush();

        } catch (Exception e) {
            throw new RuntimeException("Error copying database from assets", e);
        }
    }

    private boolean doesDatabaseExist() {
        File databaseFile = new File(databasePath);
        return databaseFile.exists();
    }

    public void addStockTransaction(String username, String stockName, String transactionType, int quantity, double price) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN_STOCK_NAME, stockName);
        values.put(COLUMN_TRANSACTION_TYPE, transactionType);
        values.put(COLUMN_QUANTITY, quantity);
        values.put(COLUMN_PRICE, price);

        db.insert(TABLE_NAME, null, values);
        db.close();
    }

    public Map<String, Integer> getUserStockHoldings(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Map<String, Integer> stockHoldings = new HashMap<>();

        String query = "SELECT " + COLUMN_STOCK_NAME + ", SUM(CASE " + COLUMN_TRANSACTION_TYPE +
                " WHEN 'BUY' THEN " + COLUMN_QUANTITY +
                " WHEN 'SELL' THEN -" + COLUMN_QUANTITY +
                " ELSE 0 END) AS total_quantity FROM " + TABLE_NAME +
                " WHERE " + COLUMN_USERNAME + "=? GROUP BY " + COLUMN_STOCK_NAME;

        Cursor cursor = db.rawQuery(query, new String[]{username});
        if (cursor.moveToFirst()) {
            do {
                String stockName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STOCK_NAME));
                int totalQuantity = cursor.getInt(cursor.getColumnIndexOrThrow("total_quantity"));
                if (totalQuantity > 0) {
                    stockHoldings.put(stockName, totalQuantity);
                }
            } while (cursor.moveToNext());
        }
        cursor.close();
        return stockHoldings;
    }

    public List<Stock> getAllStocks() {
        List<Stock> stockList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT DISTINCT " + COLUMN_STOCK_NAME + ", " + COLUMN_PRICE + " FROM " + TABLE_NAME;
        Cursor cursor = db.rawQuery(query, null);
        if (cursor.moveToFirst()) {
            do {
                String stockName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STOCK_NAME));
                double stockPrice = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRICE));
                stockList.add(new Stock(stockName, stockPrice));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return stockList;
    }
}
