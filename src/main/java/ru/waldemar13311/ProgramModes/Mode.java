package ru.waldemar13311.ProgramModes;

import ru.waldemar13311.Model.Word;

import java.io.IOException;
import java.util.List;

public interface Mode {
    void start(List<Word> words) throws IOException;
}
