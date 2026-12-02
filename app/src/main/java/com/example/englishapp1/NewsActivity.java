package com.example.englishapp1;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class NewsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private BookAdapter bookAdapter;
    private List<Book> books;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_news);

        // 初始化书籍数据，使用 drawable 资源 ID 作为封面
        books = new ArrayList<>();
        books.add(new Book("A Pocket Garden", "Demo reading", R.drawable.book1_cover, "book1.html"));
        books.add(new Book("The Blue Bench", "Demo reading", R.drawable.book2_cover, "book2.html"));
        books.add(new Book("A Cloud Notebook", "Demo reading", R.drawable.book3_cover, "book3.html"));
        books.add(new Book("One More Stop", "Demo reading", R.drawable.book4_cover, "book4.html"));
        books.add(new Book("The Quiet Shelf", "Demo reading", R.drawable.book5_cover, "book5.html"));
        books.add(new Book("Evening Signals", "Demo reading", R.drawable.book6_cover, "book6.html"));


        // 设置 RecyclerView
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        bookAdapter = new BookAdapter(books, book -> {
            // 点击书籍后跳转到阅读页面，传递当前书籍的 HTML 文件路径
            Intent intent = new Intent(NewsActivity.this, BookReaderActivity.class);
            intent.putExtra("bookHtmlUrl", book.getHtmlFile());  // 使用点击书籍的 HTML 文件路径
            startActivity(intent);
        });

        recyclerView.setAdapter(bookAdapter);
    }
}
