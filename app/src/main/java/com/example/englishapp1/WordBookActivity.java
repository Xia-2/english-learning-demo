package com.example.englishapp1;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class WordBookActivity extends AppCompatActivity {

    private ListView listView;
    private WordBookDatabaseHelper dbHelper;
    private ArrayList<String> wordsList;  // 存储所有生词的列表
    private ArrayAdapter<String> adapter; // 用于显示的适配器

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wordbook);

        listView = findViewById(R.id.listView);
        dbHelper = new WordBookDatabaseHelper(this);

        // 获取所有单词
        Cursor cursor = dbHelper.getAllWords();
        wordsList = new ArrayList<>();

        // 将数据从 Cursor 转换为列表
        if (cursor != null && cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") String word = cursor.getString(cursor.getColumnIndex(WordBookDatabaseHelper.COLUMN_WORD));
                @SuppressLint("Range") String translation = cursor.getString(cursor.getColumnIndex(WordBookDatabaseHelper.COLUMN_TRANSLATION));
                wordsList.add(word + " - " + translation);  // 添加到列表
            } while (cursor.moveToNext());
            cursor.close();
        }

        // 设置适配器
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, wordsList);
        listView.setAdapter(adapter);
    }
}
