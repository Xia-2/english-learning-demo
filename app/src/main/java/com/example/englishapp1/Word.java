package com.example.englishapp1;

public class Word {
    private int serial_number;
    private String word;
    private String meaning;

    public Word(int serial_number, String word, String meaning) {
        this.serial_number = serial_number;
        this.word = word;
        this.meaning = meaning;
    }

    public int getSerial_number() {
        return serial_number;
    }

    public String getWord() {
        return word;
    }

    public String getMeaning() {
        return meaning;
    }
}
