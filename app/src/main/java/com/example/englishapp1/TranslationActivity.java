package com.example.englishapp1;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TranslationActivity extends AppCompatActivity {

    private RadioGroup direction;
    private EditText input;
    private Button clearButton;
    private TextView samples;
    private TextView status;
    private View resultPanel;
    private TextView resultText;
    private WordBookDatabaseHelper wordBook;
    private String currentTranslation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_translation);

        direction = findViewById(R.id.translation_direction);
        input = findViewById(R.id.translation_input);
        clearButton = findViewById(R.id.translation_clear);
        samples = findViewById(R.id.translation_samples);
        status = findViewById(R.id.translation_status);
        resultPanel = findViewById(R.id.translation_result_panel);
        resultText = findViewById(R.id.translation_result);
        wordBook = new WordBookDatabaseHelper(this);

        findViewById(R.id.translation_submit).setOnClickListener(view -> translate());
        findViewById(R.id.translation_copy).setOnClickListener(view -> copyTranslation());
        findViewById(R.id.translation_save).setOnClickListener(view -> saveTranslation());
        findViewById(R.id.translation_wordbook).setOnClickListener(
                view -> startActivity(new Intent(this, WordBookActivity.class)));
        clearButton.setOnClickListener(view -> input.setText(""));
        direction.setOnCheckedChangeListener((group, checkedId) -> showInputState());

        input.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence value, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence value, int start, int before, int count) {
                showInputState();
            }

            @Override
            public void afterTextChanged(Editable value) {}
        });
        showInputState();
    }

    private boolean isEnglishToChinese() {
        return direction.getCheckedRadioButtonId() == R.id.translate_to_chinese;
    }

    private void showInputState() {
        samples.setText(isEnglishToChinese()
                ? "示例  apple · good morning · see you tomorrow"
                : "示例  苹果 · 早上好 · 明天见");
        clearButton.setEnabled(input.length() > 0);
        currentTranslation = null;
        resultText.setText("");
        resultPanel.setVisibility(View.GONE);
        status.setText("");
        status.setVisibility(View.GONE);
    }

    private void translate() {
        showInputState();
        String query = input.getText().toString().trim();
        if (query.isEmpty()) {
            showStatus("请输入要查询的英语或中文。");
            return;
        }

        currentTranslation = OfflinePhrasebook.lookup(query, isEnglishToChinese());
        if (currentTranslation == null) {
            showStatus("演示词库中没有这条内容。可以试试上方示例。");
            return;
        }
        resultText.setText(currentTranslation);
        resultPanel.setVisibility(View.VISIBLE);
    }

    private void showStatus(String message) {
        status.setText(message);
        status.setVisibility(View.VISIBLE);
    }

    private void copyTranslation() {
        if (currentTranslation == null) {
            return;
        }
        ClipboardManager clipboard = getSystemService(ClipboardManager.class);
        if (clipboard != null) {
            clipboard.setPrimaryClip(ClipData.newPlainText("翻译结果", currentTranslation));
            Toast.makeText(this, "已复制", Toast.LENGTH_SHORT).show();
        }
    }

    private void saveTranslation() {
        if (currentTranslation == null) {
            return;
        }
        boolean englishToChinese = isEnglishToChinese();
        wordBook.addWord(
                input.getText().toString().trim(), currentTranslation,
                englishToChinese ? "英语" : "中文", englishToChinese ? "中文" : "英语");
        Toast.makeText(this, "已添加到生词本", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        wordBook.close();
        super.onDestroy();
    }
}
