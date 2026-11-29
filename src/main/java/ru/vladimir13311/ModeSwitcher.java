package ru.vladimir13311;

import ru.vladimir13311.Model.Word;
import ru.vladimir13311.ProrgamModes.Mode;
import ru.vladimir13311.ProrgamModes.OnlyPrintMode.PrintOriginalMode;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ModeSwitcher {

    private Mode selectedMode;

    public void startMode(ArrayList<Word> words) throws IOException {
        selectedMode.start((ArrayList<Word>) words.clone());
    }

    public void setProgramMode(Mode selectedNowMode) {
        selectedMode = selectedNowMode;
    }
}
