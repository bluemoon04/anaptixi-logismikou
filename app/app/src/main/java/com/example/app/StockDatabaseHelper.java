package com.example.app;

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
import java.util.List;

public class StockDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "stocks.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_STOCKS = "stocks";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_PRICE = "price";

    private final Context context;
    private final String databasePath;

    public StockDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        this.context = context;
        this.databasePath = context.getDatabasePath(DATABASE_NAME).getPath();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // This method is called if the database is not already present.
        String createTable = "CREATE TABLE " + TABLE_STOCKS + " (" +
                COLUMN_NAME + " TEXT PRIMARY KEY, " +
                COLUMN_PRICE + " REAL)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Handle database upgrade
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_STOCKS);
        onCreate(db);
    }

    public List<Stock> getAllStocks() {
        List<Stock> stocks = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_STOCKS, null, null, null, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRICE));
                stocks.add(new Stock(name, price));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return stocks;
    }

    public void copyDatabaseFromAssets() {
        // Check if the database file already exists
        if (doesDatabaseExist()) {
            return; // Database already exists; no need to copy
        }

        try (InputStream inputStream = context.getAssets().open(DATABASE_NAME);
             OutputStream outputStream = new FileOutputStream(databasePath)) {

            // Ensure the directory exists
            File databaseDir = new File(databasePath).getParentFile();
            if (databaseDir != null && !databaseDir.exists()) {
                databaseDir.mkdirs();
            }

            // Copy the database file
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
}
