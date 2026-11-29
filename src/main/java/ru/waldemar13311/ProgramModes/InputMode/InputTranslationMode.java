package ru.waldemar13311.ProgramModes.InputMode;

import io.vavr.Tuple2;
import org.apache.commons.text.WordUtils;
import ru.waldemar13311.Model.Word;
import ru.waldemar13311.ProgramModes.Console;
import ru.waldemar13311.ProgramModes.OnlyPrintMode.PrintOriginalMode;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class InputTranslationMode extends PrintOriginalMode {

    public static final String TITLE = "Input translation of a word";
    private ArrayList<Tuple2<Word, String>> badInputWords = new ArrayList<>();

    @Override
    protected void showEndedMessage() {
        if (badInputWords.size() == 0) {
            System.out.println("Excellent! You made not mistakes");
        } else {
            System.out.printf("You made %d mistakes:\n\n", badInputWords.size());

            for (Tuple2<Word, String> badInputWord : badInputWords) {
                printWord(badInputWord._1);
                System.out.printf("Correct   : %s%s%s\n",  ANSI_GREEN, Arrays.toString(badInputWord._1.getTranslationsOfAWord()), ANSI_RESET);
                System.out.printf("You input : %s%s%s\n\n",  ANSI_RED, badInputWord._2, ANSI_RESET);
            }
        }
    }

    @Override
    protected void enterUsersInput(Word word) throws IOException {
        System.out.print("\nEnter your variant: ");
        String usersInput = Console.inputString();

        String[] correctVariants = word.getTranslationsOfAWord();

        for (String correctVariant : correctVariants) {
            if (correctVariant.equals(WordUtils.capitalizeFully(usersInput))) {
                return;
            }
        }

        badInputWords.add(new Tuple2<>(word, usersInput));
    }
}
