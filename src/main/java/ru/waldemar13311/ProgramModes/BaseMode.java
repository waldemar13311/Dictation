package ru.waldemar13311.ProgramModes;

import ru.waldemar13311.Model.Word;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public abstract class BaseMode implements Mode {

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";

    private ArrayList<Word> words;
    private final Random random = new Random();

    @Override
    public void start(ArrayList<Word> words) throws IOException {
        this.words = words;

        while (!isWordsEmpty()) {

            Console.clear();
            Word currentWord = getRandomWord();

            printWord(currentWord);
            enterUsersInput(currentWord);

        }
        Console.clear();
        showEndedMessage();
        Console.inputEmptyEnter();
    }

    protected boolean isWordsEmpty() {
        return words.isEmpty();
    }

    protected Word getRandomWord() {
        int randomNumber = random.nextInt(words.size());
        return words.remove(randomNumber);
    }

    protected void enterUsersInput(Word word) throws IOException {
        Console.inputEmptyEnter();
    }

    protected abstract void printWord(Word word);

    protected void showEndedMessage() {
        System.out.println("The dictation is over");
    }
}
