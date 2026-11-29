package ru.waldemar13311.ProgramModes.InputMode;

import ru.waldemar13311.Model.Word;
import ru.waldemar13311.ProgramModes.OnlyPrintMode.PrintOriginalMode;

public class InputTranslationMode extends InputMode {

    public static final String TITLE = "Input translation of a word";

    @Override
    protected String[] getCorrectVariants(Word word) {
        return word.getTranslationsOfAWord();
    }

    @Override
    protected void printWord(Word word) {
        PrintOriginalMode.printOriginalWord(word);
    }
}
