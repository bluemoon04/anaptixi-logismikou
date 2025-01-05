package com.example.app.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.app.domain.GeneralAccount;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "accounts.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_ACCOUNTS = "accounts";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_TYPE = "type";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_VERIFIED = "verified";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_ACCOUNTS_TABLE = "CREATE TABLE " + TABLE_ACCOUNTS + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY, "
                + COLUMN_USERNAME + " TEXT UNIQUE, "
                + COLUMN_PASSWORD + " TEXT, "
                + COLUMN_TYPE + " TEXT, "
                + COLUMN_EMAIL + " TEXT, "
                + COLUMN_VERIFIED + " INTEGER DEFAULT 0)";
        db.execSQL(CREATE_ACCOUNTS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ACCOUNTS);
        onCreate(db);
    }

    public boolean addAccount(GeneralAccount account) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, Integer.parseInt(account.getId()));
        values.put(COLUMN_USERNAME, account.getUsername());
        values.put(COLUMN_PASSWORD, account.getPassword());
        values.put(COLUMN_TYPE, account.getType());
        values.put(COLUMN_EMAIL, account.getMail());
        values.put(COLUMN_VERIFIED, account.isVerified() ? 1 : 0);

        long result = db.insert(TABLE_ACCOUNTS, null, values);
        db.close();

        return result != -1;
    }

    public GeneralAccount getAccount(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ACCOUNTS,
                null,
                COLUMN_USERNAME + "=?",
                new String[]{username},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
            String password = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PASSWORD));
            String type = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TYPE));
            String email = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL));
            boolean verified = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_VERIFIED)) == 1;

            GeneralAccount account = new GeneralAccount(username, password, type, id, email);
            if (verified) {
                account.verifiedAccount();
            }
            cursor.close();
            return account;
        }
        if (cursor != null) cursor.close();
        return null;
    }
}