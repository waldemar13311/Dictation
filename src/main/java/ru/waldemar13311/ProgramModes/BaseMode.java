package ru.waldemar13311.ProgramModes;

import ru.waldemar13311.Model.Word;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public abstract class BaseMode implements Mode {

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";

    private final Random random = new Random();

    @Override
    public void start(List<Word> words) throws IOException {
        List<Word> queue = new ArrayList<>(words);
        Collections.shuffle(queue, random);
        int total = queue.size();
        int processed = 1;

        while (!queue.isEmpty()) {
            Console.clear();
            Console.showProgress(processed, total);
            Word currentWord = queue.remove(queue.size() - 1);

            printWord(currentWord);
            enterUsersInput(currentWord);
            processed++;
        }
        Console.clear();
        showEndedMessage();
        Console.inputEmptyEnter();
    }

    protected void enterUsersInput(Word word) throws IOException {
        Console.inputEmptyEnter();
    }

    protected abstract void printWord(Word word);

    protected void showEndedMessage() {
        System.out.println("The dictation is over");
    }
}
