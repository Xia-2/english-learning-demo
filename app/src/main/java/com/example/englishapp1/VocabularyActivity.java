package com.example.englishapp1;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class VocabularyActivity extends AppCompatActivity {

    private String category;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vocabulay);

        // 获取分类参数
        category = getIntent().getStringExtra("category");

        // 在异步任务中导入 CSV 文件数据
        new ImportCSVAsyncTask().execute();
    }

    // 异步任务类，负责导入 CSV 文件
    private class ImportCSVAsyncTask extends AsyncTask<Void, Void, List<Word>> {
        @Override
        protected List<Word> doInBackground(Void... voids) {
            // 这里执行耗时的 CSV 导入操作
            importFromCSV(VocabularyActivity.this, category);
            // 导入完成后查询数据库并返回所有单词
            DatabaseHelper dbHelper = new DatabaseHelper(VocabularyActivity.this);
            return dbHelper.getAllWords();
        }

        @Override
        protected void onPostExecute(List<Word> words) {
            super.onPostExecute(words);

            // 导入完成后，设置 RecyclerView 显示数据
            setupRecyclerView(words);
        }
    }

    // 导入 CSV 文件中的单词到数据库
    public void importFromCSV(Context context, String category) {
        DatabaseHelper dbHelper = new DatabaseHelper(context);
        // 在导入之前删除所有旧数据
        dbHelper.clearAllWords();  // 清空表格，避免冲突
        try {
            // 根据分类打开不同的 CSV 文件
            InputStream is = context.getAssets().open(category + ".csv");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
            String line;

            // 跳过文件的标题行
            reader.readLine();

            // 逐行读取 CSV 文件
            while ((line = reader.readLine()) != null) {
                // 按制表符分割 CSV 每行数据
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] split = line.split(",");
                if (split.length == 3) {  // 确保每行有三列数据：序号、英文、中文

                    String serialNumber = split[0].trim();  // 序号
                    String word = split[1].trim();           // 英文单词
                    String meaning = split[2].trim();        // 中文释义
                    Log.d("CSV Import", "Inserting word: " + word + " with meaning: " + meaning);
                    // 将单词数据插入到数据库中
                    dbHelper.insertWord(serialNumber, word, meaning);
                } else {
                    Log.d("CSV Import", "Skipping invalid line: " + line);
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
            Log.e("CSV Import", "Error reading CSV file", e);
        }
    }

    // RecyclerView 设置显示
    private void setupRecyclerView(List<Word> words) {
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        if (words != null && !words.isEmpty()) {
            WordAdapter adapter = new WordAdapter(words);
            recyclerView.setAdapter(adapter);
        } else {
            Log.d("RecyclerView", "No words to display.");
        }
    }
}





