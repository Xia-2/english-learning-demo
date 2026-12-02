package com.example.englishapp1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BookReaderActivity extends AppCompatActivity {
    private WebView webView;
    private SharedPreferences positions;
    private String bookFile;
    private boolean pageLoaded;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_reader);

        bookFile = getIntent().getStringExtra("bookHtmlUrl");
        if (bookFile == null || !bookFile.matches("[a-zA-Z0-9_-]+\\.html")) {
            Toast.makeText(this, "找不到阅读内容", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        String assetUrl = "file:///android_asset/" + bookFile;
        positions = getSharedPreferences("reader_positions", MODE_PRIVATE);
        findViewById(R.id.btnTranslate).setOnClickListener(view ->
                startActivity(new Intent(this, TranslationActivity.class)));

        webView = findViewById(R.id.webView);
        webView.getSettings().setBlockNetworkLoads(true);
        webView.getSettings().setAllowContentAccess(false);
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                if (!pageLoaded && assetUrl.equals(url)) {
                    pageLoaded = true;
                    int savedPosition = positions.getInt(bookFile, 0);
                    view.post(() -> view.scrollTo(0, savedPosition));
                }
            }
        });
        webView.loadUrl(assetUrl);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (pageLoaded) {
            positions.edit().putInt(bookFile, webView.getScrollY()).apply();
        }
    }
}
