package ru.waldemar13311;

import ru.waldemar13311.Model.Word;
import ru.waldemar13311.ProgramModes.Mode;

import java.io.IOException;
import java.util.List;

public class ModeSwitcher {

    private Mode selectedMode;

    public void startMode(List<Word> words) throws IOException {
        selectedMode.start(words);
    }

    public void setProgramMode(Mode selectedNowMode) {
        selectedMode = selectedNowMode;
    }
}
