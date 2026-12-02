package com.example.englishapp1;

import android.util.Log;

import java.util.HashSet;
import java.util.Set;

public class EssayEvaluator {

    // 用于评估作文的逻辑
    public String evaluateEssay(String essay) {
        // 获取作文中的词汇
        Set<String> wordSet = getUniqueWords(essay);
        int uniqueWordsCount = wordSet.size();
        Log.d("EssayEvaluator", "不同的词汇数量: " + uniqueWordsCount);
        // 进行简单的词汇评估
        String vocabularyFeedback = evaluateVocabulary(uniqueWordsCount);

        // 根据作文字数和词汇多样性进行评估
        if (essay.length() < 50) {
            Log.d("EssayEvaluator", "作文字数太少");
            return "作文字数太少，请多写一些内容。";
        } else if (essay.length() > 50 && essay.length() < 150) {
            Log.d("EssayEvaluator", "作文字数适中");
            return "不错的作文！继续努力，增加一些细节和例子。" + vocabularyFeedback;
        } else {
            Log.d("EssayEvaluator", "作文字数较多");
            return "非常好！你的作文写得很完整。" + vocabularyFeedback;
        }
    }

    // 获取作文中不同单词的集合
    private Set<String> getUniqueWords(String essay) {
        Set<String> wordSet = new HashSet<>();
        String[] words = essay.split("\\s+"); // 按空格分割单词
        for (String word : words) {
            wordSet.add(word.toLowerCase()); // 将单词加入集合并转换为小写
        }
        return wordSet;
    }

    // 基于词汇的多样性进行评估
    private String evaluateVocabulary(int uniqueWordsCount) {
        if (uniqueWordsCount < 10) {
            return "你的词汇使用较为简单，可以尝试使用更多不同的词汇。";
        } else if (uniqueWordsCount < 20) {
            return "不错！你已经使用了一些不同的词汇，继续加油。";
        } else {
            return "优秀！你的词汇非常丰富，使用了很多不同的词汇。";
        }
    }
}


