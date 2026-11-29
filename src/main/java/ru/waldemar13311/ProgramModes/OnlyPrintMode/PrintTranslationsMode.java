package ru.waldemar13311.ProgramModes.OnlyPrintMode;

import ru.waldemar13311.Model.Word;
import ru.waldemar13311.ProgramModes.BaseMode;

public class PrintTranslationsMode extends BaseMode {

    public static final String TITLE = "Print translation of words";

    @Override
    protected void printWord(Word word) {
        printTranslations(word);
    }

    public static void printTranslations(Word word) {
        String[] translations = word.getTranslationsOfAWord();

        if (translations.length == 1) {
            System.out.println(translations[0]);
        } else {
            for (int i = 0; i < translations.length; i++) {
                System.out.printf("%d. %s\n", i + 1, translations[i]);
            }
        }
    }
}
