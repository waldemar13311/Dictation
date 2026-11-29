package ru.waldemar13311.ProgramModes.InputMode;

import ru.waldemar13311.Model.Word;
import ru.waldemar13311.ProgramModes.OnlyPrintMode.PrintTranslationsMode;

public class InputOriginalWord extends InputMode {

    public static final String TITLE = "Input original word";

    @Override
    protected String[] getCorrectVariants(Word word) {
        return new String[]{word.getOriginal()};
    }

    @Override
    protected void printWord(Word word) {
        PrintTranslationsMode.printTranslations(word);
    }
}
