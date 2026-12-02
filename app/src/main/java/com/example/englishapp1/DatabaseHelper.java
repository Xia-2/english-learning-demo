package com.example.englishapp1;


import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "words.db";
    private static final String TABLE_NAME = "words";
    private static final String COLUMN_SERIAL_NUMBER = "serial_number";
    private static final String COLUMN_WORD = "word";
    private static final String COLUMN_MEANING = "meaning";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_SERIAL_NUMBER + " INTEGER PRIMARY KEY, " +
                COLUMN_WORD + " TEXT, " +
                COLUMN_MEANING + " TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public void insertWord(String serialNumber, String word, String meaning) {
        SQLiteDatabase db = this.getWritableDatabase();
        SQLiteStatement statement = db.compileStatement(
                "INSERT INTO " + TABLE_NAME + " (" + COLUMN_SERIAL_NUMBER + ", " + COLUMN_WORD + ", " + COLUMN_MEANING + ") VALUES (?, ?, ?)");
        statement.bindString(1, serialNumber);
        statement.bindString(2, word);
        statement.bindString(3, meaning);
        statement.execute();
        db.close();
    }

    public List<Word> getAllWords() {
        List<Word> words = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        // 查询表中所有列
        Cursor cursor = db.query(TABLE_NAME,
                new String[]{ COLUMN_SERIAL_NUMBER, COLUMN_WORD, COLUMN_MEANING},
                null,
                null,
                null,
                null,
                null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                // 获取列数据
                @SuppressLint("Range") int serial_number = cursor.getInt(cursor.getColumnIndex(COLUMN_SERIAL_NUMBER));
                @SuppressLint("Range") String word = cursor.getString(cursor.getColumnIndex(COLUMN_WORD));
                @SuppressLint("Range") String meaning = cursor.getString(cursor.getColumnIndex(COLUMN_MEANING));

                // 添加到列表
                words.add(new Word(serial_number, word, meaning));
                Log.d("Database", "Retrieved word: " + word + " meaning: " + meaning);
            }

            cursor.close();
        }
        Log.d("Database", "Total words: " + words.size());

        db.close();
        return words;
        // 实现查询所有单词的方法
    }

    public void deleteWord(String serialNumber) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE_NAME + " WHERE " + COLUMN_SERIAL_NUMBER + " = ?", new String[]{serialNumber});
        db.close();
    }

    public void clearAllWords() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE_NAME);
        db.close();
    }
}