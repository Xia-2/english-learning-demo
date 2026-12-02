package com.example.englishapp1;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class WordAdapter extends RecyclerView.Adapter<WordAdapter.WordViewHolder> {
    private List<Word> words;

    public WordAdapter(List<Word> words) {
        this.words = words;
    }

    @NonNull
    @Override
    public WordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.word_item, parent, false);
        return new WordViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WordViewHolder holder, @SuppressLint("RecyclerView") int position) {
        Word word = words.get(position);

        holder.tvSerial_number.setText(String.valueOf(word.getSerial_number()));
        holder.tvWord.setText(word.getWord());
        holder.tvMeaning.setText(word.getMeaning());

        holder.btnKnow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 删除单词
                DatabaseHelper dbHelper = new DatabaseHelper(v.getContext());
                dbHelper.deleteWord(String.valueOf(word.getSerial_number()));
                words.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, words.size());
            }
        });

        holder.btnDontKnow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 不做任何操作，下次继续背诵
            }
        });
    }

    @Override
    public int getItemCount() {
        return words.size();
    }

    static class WordViewHolder extends RecyclerView.ViewHolder {
        TextView tvSerial_number, tvWord, tvMeaning;
        Button btnKnow, btnDontKnow;

        public WordViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSerial_number = itemView.findViewById(R.id.tvSerial_number);
            tvWord = itemView.findViewById(R.id.tvWord);
            tvMeaning = itemView.findViewById(R.id.tvMeaning);
            btnKnow = itemView.findViewById(R.id.btnKnow);
            btnDontKnow = itemView.findViewById(R.id.btnDontKnow);
        }
    }

}

