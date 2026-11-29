package ru.waldemar13311.ProgramModes.OnlyPrintMode;

import ru.waldemar13311.Model.Word;
import ru.waldemar13311.ProgramModes.BaseMode;

public class PrintOriginalMode extends BaseMode {

    public final static String TITLE = "Print original words";

    @Override
    public void printWord(Word word) {
        System.out.println(word.getOriginal());
    }
}
