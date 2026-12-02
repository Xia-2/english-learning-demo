package com.example.englishapp1;


import static com.example.englishapp1.WordBookDatabaseHelper.TABLE_NAME;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class EssayDatabaseHelper extends SQLiteOpenHelper {

    // 数据库名称
    private static final String DATABASE_NAME = "essays.db";
    // 数据库版本
    private static final int DATABASE_VERSION = 1;

    // 表名
    public static final String TABLE_ESSAYS = "essays";

    // 表字段
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_ESSAY = "essay";

    // SQL 创建表语句
    private static final String TABLE_CREATE =
            "CREATE TABLE " + TABLE_ESSAYS + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_ESSAY + " TEXT NOT NULL);";

    // 构造函数
    public EssayDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // 当数据库首次创建时调用
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(TABLE_CREATE);
    }
    public void deleteEssay(int essayId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, COLUMN_ID + " = ?", new String[]{String.valueOf(essayId)});
        db.close();
    }

    // 当数据库需要更新时调用
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ESSAYS);
        onCreate(db);
    }
}
