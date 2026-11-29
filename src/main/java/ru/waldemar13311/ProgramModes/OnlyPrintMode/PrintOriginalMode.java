package ru.waldemar13311.ProgramModes.OnlyPrintMode;

import ru.waldemar13311.Model.Word;
import ru.waldemar13311.ProgramModes.BaseMode;

public class PrintOriginalMode extends BaseMode {

    public static final String TITLE = "Print original words";

    @Override
    protected void printWord(Word word) {
        printOriginalWord(word);
    }

    public static void printOriginalWord(Word word) {
        System.out.println(word.getOriginal());
    }
}
