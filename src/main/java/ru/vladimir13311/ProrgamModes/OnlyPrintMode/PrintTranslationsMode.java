package ru.vladimir13311.ProrgamModes.OnlyPrintMode;

import ru.vladimir13311.Model.Word;
import ru.vladimir13311.ProrgamModes.BaseMode;

public class PrintTranslationsMode extends BaseMode {

    public final static String TITLE = "Print translation of words";

    @Override
    protected void printWord(Word word) {
        int countOfTranslation = word.getTranslationsOfAWord().length;

        if (countOfTranslation == 1) {
            System.out.println(word.getTranslationsOfAWord()[0]);
        } else {
            for (int i = 0; i < countOfTranslation; i++) {
                System.out.printf("%d. %s\n", i + 1, word.getTranslationsOfAWord()[i]);
            }
        }
    }
}
