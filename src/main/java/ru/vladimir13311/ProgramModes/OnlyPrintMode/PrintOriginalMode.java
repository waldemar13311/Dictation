package ru.vladimir13311.ProgramModes.OnlyPrintMode;

import ru.vladimir13311.Model.Word;
import ru.vladimir13311.ProgramModes.BaseMode;

public class PrintOriginalMode extends BaseMode {

    public final static String TITLE = "Print original words";

    @Override
    public void printWord(Word word) {
        System.out.println(word.getOriginal());
    }
}
