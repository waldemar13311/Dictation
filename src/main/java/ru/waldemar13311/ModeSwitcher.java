package ru.waldemar13311;

import ru.waldemar13311.Model.Word;
import ru.waldemar13311.ProgramModes.Mode;

import java.io.IOException;
import java.util.ArrayList;

public class ModeSwitcher {

    private Mode selectedMode;

    public void startMode(ArrayList<Word> words) throws IOException {
        selectedMode.start((ArrayList<Word>) words.clone());
    }

    public void setProgramMode(Mode selectedNowMode) {
        selectedMode = selectedNowMode;
    }
}
