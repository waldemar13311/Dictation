package ru.waldemar13311.Model;

public class Mistake {
    private final Word word;
    private final String userInput;

    public Mistake(Word word, String userInput) {
        this.word = word;
        this.userInput = userInput;
    }

    public Word getWord() {
        return word;
    }

    public String getUserInput() {
        return userInput;
    }
}
