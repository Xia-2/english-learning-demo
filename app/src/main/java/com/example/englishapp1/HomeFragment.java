package com.example.englishapp1;


import androidx.fragment.app.Fragment;


import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


public class HomeFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.home, container, false);

        // 翻译和生词按钮点击事件
        androidx.cardview.widget.CardView btnTranslation = root.findViewById(R.id.btnTranslation);
        btnTranslation.setOnClickListener(v -> {
            // 跳转到 TranslationActivity
            Intent intent = new Intent(getContext(), TranslationActivity.class);
            startActivity(intent);
        });

        // 写作按钮点击事件
        androidx.cardview.widget.CardView btnWriting = root.findViewById(R.id.btnWriting);
        btnWriting.setOnClickListener(v -> {
            // 跳转到 WritingActivity
            Intent intent = new Intent(getContext(), EssayActivity.class);
            startActivity(intent);
        });

        // 单词背诵按钮点击事件
        androidx.cardview.widget.CardView btnVocabulary = root.findViewById(R.id.btnVocabulary);
        btnVocabulary.setOnClickListener(v -> {
            // 跳转到 VocabularyActivity
            Intent intent = new Intent(getContext(), Wordselect.class);
            startActivity(intent);
        });

        // 书籍按钮点击事件
        androidx.cardview.widget.CardView btnBooks = root.findViewById(R.id.btnBooks);
        btnBooks.setOnClickListener(v -> {
            // 跳转到 BooksActivity
            Intent intent = new Intent(getContext(), NewsActivity.class);
            startActivity(intent);
        });

        // 音乐按钮点击事件
        androidx.cardview.widget.CardView btnMusic = root.findViewById(R.id.btnMusic);
        btnMusic.setOnClickListener(v -> {
            // 跳转到 MusicActivity
            Intent intent = new Intent(getContext(), ListeningActivity.class);
            startActivity(intent);
        });

        return root;
    }
}




