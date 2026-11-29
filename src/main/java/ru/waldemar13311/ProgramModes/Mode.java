package ru.waldemar13311.ProgramModes;

import ru.waldemar13311.Model.Word;

import java.io.IOException;
import java.util.ArrayList;

public interface Mode {
    void start(ArrayList<Word> words) throws IOException;
}
