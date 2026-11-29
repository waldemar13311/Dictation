package ru.vladimir13311.ProrgamModes.OnlyPrintMode;

import ru.vladimir13311.Model.Word;
import ru.vladimir13311.ProrgamModes.BaseMode;
import ru.vladimir13311.ProrgamModes.Mode;

import java.io.IOException;
import java.util.ArrayList;

public class PrintOriginalMode extends BaseMode {

    public final static String TITLE = "Print original words";

    @Override
    public void printWord(Word word) {
        System.out.println(word.getOriginal());
    }
}
