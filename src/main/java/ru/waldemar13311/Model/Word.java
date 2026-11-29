package ru.waldemar13311.Model;


import java.util.Arrays;

public class Word {
    private final String original;
    private final String[] translationsOfAWord;

    public Word(String original, String[] translationsOfAWord) {
        this.original = original;
        this.translationsOfAWord = translationsOfAWord.clone();
    }

    public String getOriginal() {
        return original;
    }

    public String[] getTranslationsOfAWord() {
        return translationsOfAWord.clone();
    }

    @Override
    public String toString() {
        return String.format("{ %s, %s } " , original, Arrays.toString(translationsOfAWord));
    }
}
