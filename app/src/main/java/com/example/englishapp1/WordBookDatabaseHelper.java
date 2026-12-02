package com.example.englishapp1;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class WordBookDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "wordbook.db";
    private static final int DATABASE_VERSION = 1;

    // 单词表
    public static final String TABLE_NAME = "wordbook";
    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_WORD = "word";  // 单词
    public static final String COLUMN_TRANSLATION = "translation";  // 翻译结果
    public static final String COLUMN_LANGUAGE_FROM = "language_from";  // 源语言
    public static final String COLUMN_LANGUAGE_TO = "language_to";  // 目标语言

    public WordBookDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_WORD + " TEXT, " +
                COLUMN_TRANSLATION + " TEXT, " +
                COLUMN_LANGUAGE_FROM + " TEXT, " +
                COLUMN_LANGUAGE_TO + " TEXT)";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // 如果数据库升级，删除旧表并创建新表
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // 插入单词
    public void addWord(String word, String translation, String fromLanguage, String toLanguage) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_WORD, word);
        values.put(COLUMN_TRANSLATION, translation);
        values.put(COLUMN_LANGUAGE_FROM, fromLanguage);
        values.put(COLUMN_LANGUAGE_TO, toLanguage);

        db.insert(TABLE_NAME, null, values);
        db.close();
    }

    // 获取所有单词
    public Cursor getAllWords() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_NAME, null, null, null, null, null, null);
    }
}

