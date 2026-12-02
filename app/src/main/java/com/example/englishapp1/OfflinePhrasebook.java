package com.example.englishapp1;

import java.text.Normalizer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

final class OfflinePhrasebook {

    private static final String[][] ENTRIES = {
            {"apple", "苹果"},
            {"book", "书"},
            {"bridge", "桥"},
            {"flower", "花"},
            {"forest", "森林"},
            {"garden", "花园"},
            {"hello", "你好"},
            {"library", "图书馆"},
            {"listen", "听"},
            {"moon", "月亮"},
            {"morning", "早晨"},
            {"read", "阅读"},
            {"river", "河流"},
            {"school", "学校"},
            {"study", "学习"},
            {"walk", "散步"},
            {"water", "水"},
            {"window", "窗户"},
            {"good morning", "早上好"},
            {"how are you", "你好吗"},
            {"see you tomorrow", "明天见"},
            {"thank you", "谢谢"},
            {"you are welcome", "不客气"},
    };

    private static final Map<String, String> ENGLISH_TO_CHINESE = new HashMap<>();
    private static final Map<String, String> CHINESE_TO_ENGLISH = new HashMap<>();

    static {
        for (String[] entry : ENTRIES) {
            ENGLISH_TO_CHINESE.put(normalize(entry[0]), entry[1]);
            CHINESE_TO_ENGLISH.put(normalize(entry[1]), entry[0]);
        }
    }

    private OfflinePhrasebook() {}

    static String lookup(String input, boolean englishToChinese) {
        Map<String, String> dictionary = englishToChinese
                ? ENGLISH_TO_CHINESE : CHINESE_TO_ENGLISH;
        return dictionary.get(normalize(input));
    }

    private static String normalize(String input) {
        return Normalizer.normalize(input, Normalizer.Form.NFKC)
                .replaceAll("[\\s\\p{Z}]+", " ")
                .trim()
                .replaceFirst("[.!?。！？]+$", "")
                .trim()
                .toLowerCase(Locale.ROOT);
    }
}
