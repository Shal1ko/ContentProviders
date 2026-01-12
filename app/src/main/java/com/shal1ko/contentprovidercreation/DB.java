package com.shal1ko.contentprovidercreation;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DB extends SQLiteOpenHelper {

    public final String table = "someTable", column1 = "id", column2 = "name";

    public DB(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS " + table + "(" + column1 + " INTEGER PRIMARY KEY AUTOINCREMENT, " + column2 + " TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + table);
        db.execSQL("CREATE TABLE IF NOT EXISTS  " + table + "(" + column1 + " INTEGER PRIMARY KEY AUTOINCREMENT, " + column2 + " TEXT)");
    }

    public void insert(String name) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues content = new ContentValues();
        content.put(name,column2);
        db.insert(table,null,content);
        db.close();
    }
}
