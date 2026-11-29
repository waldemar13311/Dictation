package ru.waldemar13311.ProgramModes.InputMode;

import io.vavr.Tuple2;
import org.apache.commons.text.WordUtils;
import ru.waldemar13311.Model.Word;
import ru.waldemar13311.ProgramModes.Console;
import ru.waldemar13311.ProgramModes.OnlyPrintMode.PrintTranslationsMode;

import java.io.IOException;
import java.util.ArrayList;

public class InputOriginalWord extends PrintTranslationsMode {

    public static final String TITLE = "Input original word";
    private ArrayList<Tuple2<Word, String>> badInputWords = new ArrayList<>();

    @Override
    protected void showEndedMessage() {
        if (badInputWords.size() == 0) {
            System.out.println("Excellent! You made not mistakes");
        } else {
            System.out.printf("You made %d mistakes:\n\n", badInputWords.size());

            for (Tuple2<Word, String> badInputWord : badInputWords) {
                printWord(badInputWord._1);
                System.out.printf("Correct   : %s%s%s\n", ANSI_GREEN, badInputWord._1.getOriginal(), ANSI_RESET);
                System.out.printf("You input : %s%s%s\n\n", ANSI_RED, badInputWord._2, ANSI_RESET);
            }
         }
    }

    @Override
    protected void enterUsersInput(Word word) throws IOException {
        System.out.print("\nEnter your variant: ");
        String usersInput = Console.inputString();

        String correctVariant = word.getOriginal();

        if (!correctVariant.equals(WordUtils.capitalizeFully(usersInput))) {
            badInputWords.add(new Tuple2<>(word, usersInput));
        }
    }
}
