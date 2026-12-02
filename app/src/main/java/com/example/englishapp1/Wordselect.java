package com.example.englishapp1;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;

public class Wordselect extends AppCompatActivity {

    private Button btnCET4, btnCET6, btnPostgraduate;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.select);

        btnCET4 = findViewById(R.id.btnCET4);
        btnCET6 = findViewById(R.id.btnCET6);
        btnPostgraduate = findViewById(R.id.btnPostgraduate);

        btnCET4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Wordselect.this, VocabularyActivity.class);
                intent.putExtra("category", "cet4");
                startActivity(intent);
            }
        });

        btnCET6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Wordselect.this, VocabularyActivity.class);
                intent.putExtra("category", "cet6");
                startActivity(intent);
            }
        });

        btnPostgraduate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Wordselect.this, VocabularyActivity.class);
                intent.putExtra("category", "postgraduate");
                startActivity(intent);
            }
        });
    }
}