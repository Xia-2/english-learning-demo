package com.example.englishapp1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class Second extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.daohan);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        ImageButton imageButton = findViewById(R.id.Vocabulary);
        ImageButton imageButton1 = findViewById(R.id.Write);
        ImageButton imageButton2 = findViewById(R.id.News);
        ImageButton imageButton3 = findViewById(R.id.Translation);
        ImageButton imageButton4 = findViewById(R.id.Listening);

        bottomNavigationView.setSelectedItemId(R.id.nav_home); // 设置默认选中的项
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            boolean isCurrentFragment = false;

            // 检查是否点击的是当前已选中的项
            if (item.getItemId() == bottomNavigationView.getSelectedItemId()) {
                // 如果是，则执行返回操作
                if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
                    getSupportFragmentManager().popBackStack();
                    return true;
                }
            }

            // 根据点击的项设置选中的 Fragment
            if (item.getItemId() == R.id.nav_home) {
                selectedFragment = new HomeFragment();
                isCurrentFragment = bottomNavigationView.getSelectedItemId() == R.id.nav_home;
            } else if (item.getItemId() == R.id.nav_profile) {
                selectedFragment = new ProfileFragment();
                isCurrentFragment = bottomNavigationView.getSelectedItemId() == R.id.nav_profile;
            } else if (item.getItemId() == R.id.nav_settings) {
                selectedFragment = new SettingsFragment();
                isCurrentFragment = bottomNavigationView.getSelectedItemId() == R.id.nav_settings;
            }

            // 如果selectedFragment不为null且不是当前选中的Fragment，则替换Fragment
            if (selectedFragment != null && !isCurrentFragment) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .addToBackStack(null) // 添加到返回栈以便可以返回
                        .commit();
            }

            return true;
        });

        imageButton.setOnClickListener(v -> {
            Toast.makeText(Second.this, "单词学习", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Second.this, Wordselect.class);
            startActivity(intent);
        });

        imageButton1.setOnClickListener(v -> {
            Toast.makeText(Second.this, "作文练习", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Second.this, EssayActivity.class);
            startActivity(intent);
        });

        imageButton2.setOnClickListener(v -> {
            Toast.makeText(Second.this, "英语书籍阅读", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Second.this, NewsActivity.class);
            startActivity(intent);
        });

        imageButton3.setOnClickListener(v -> {
            Toast.makeText(Second.this, "翻译功能", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Second.this, TranslationActivity.class);
            startActivity(intent);
        });

        imageButton4.setOnClickListener(v -> {
            Toast.makeText(Second.this, "音频示例", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Second.this, ListeningActivity.class);
            startActivity(intent);
        });
    }
}
