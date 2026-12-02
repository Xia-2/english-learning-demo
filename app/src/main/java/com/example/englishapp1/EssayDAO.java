package com.example.englishapp1;


import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

public class EssayDAO {
    private SQLiteDatabase database;
    private EssayDatabaseHelper dbHelper;

    public EssayDAO(Context context) {
        dbHelper = new EssayDatabaseHelper(context);
    }

    // 打开数据库连接
    public void open() throws SQLException {
        database = dbHelper.getWritableDatabase();
    }

    // 关闭数据库连接
    public void close() {
        dbHelper.close();
    }

    // 插入一篇新的作文
    public void insertEssay(String essay) {
        ContentValues values = new ContentValues();
        values.put(EssayDatabaseHelper.COLUMN_ESSAY, essay);
        database.insert(EssayDatabaseHelper.TABLE_ESSAYS, null, values);
    }
    // 更新作文
    public void updateEssay(int id, String newEssay) {
        ContentValues values = new ContentValues();
        values.put(EssayDatabaseHelper.COLUMN_ESSAY, newEssay);

        // 更新数据库中的作文
        database.update(EssayDatabaseHelper.TABLE_ESSAYS, values,
                EssayDatabaseHelper.COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)});
    }
    // 删除作文
    public void deleteEssay(int essayId) {
        Log.d("EssayDAO", "Deleting essay with ID: " + essayId);  // 打印日志，确保 ID 正确传递
        SQLiteDatabase db = this.database; // 使用已经打开的数据库连接
        db.delete(EssayDatabaseHelper.TABLE_ESSAYS,
                EssayDatabaseHelper.COLUMN_ID + " = ?",
                new String[]{String.valueOf(essayId)});

    }

    // 获取所有作文
    public List<String> getAllEssays() {
        List<String> essays = new ArrayList<>();
        Cursor cursor = database.query(EssayDatabaseHelper.TABLE_ESSAYS, null, null, null, null, null, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                @SuppressLint("Range") String essay = cursor.getString(cursor.getColumnIndex(EssayDatabaseHelper.COLUMN_ESSAY));
                essays.add(essay);
                cursor.moveToNext();
            }
            cursor.close();
        }
        return essays;
    }
}

