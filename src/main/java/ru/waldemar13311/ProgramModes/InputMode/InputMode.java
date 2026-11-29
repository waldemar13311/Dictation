package ru.waldemar13311.ProgramModes.InputMode;

import ru.waldemar13311.Model.Mistake;
import ru.waldemar13311.Model.Word;
import ru.waldemar13311.ProgramModes.BaseMode;
import ru.waldemar13311.ProgramModes.Console;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public abstract class InputMode extends BaseMode {

    private final List<Mistake> mistakes = new ArrayList<>();

    protected abstract String[] getCorrectVariants(Word word);

    @Override
    protected void enterUsersInput(Word word) throws IOException {
        System.out.print("\nEnter your variant: ");
        String usersInput = Console.inputString();

        if (usersInput == null) {
            return;
        }
        usersInput = usersInput.trim();

        String[] correctVariants = getCorrectVariants(word);
        for (String correctVariant : correctVariants) {
            if (correctVariant.equalsIgnoreCase(usersInput)) {
                return;
            }
        }

        mistakes.add(new Mistake(word, usersInput));
        System.out.printf("\n%sWrong!%s Correct: %s%s%s\n", ANSI_RED, ANSI_RESET, ANSI_GREEN, String.join(", ", correctVariants), ANSI_RESET);
        Console.inputEmptyEnter();
    }

    @Override
    protected void showEndedMessage() {
        if (mistakes.isEmpty()) {
            System.out.println("Excellent! You made no mistakes");
        } else {
            System.out.printf("You made %d mistakes:\n\n", mistakes.size());

            for (Mistake mistake : mistakes) {
                printWord(mistake.getWord());
                String correctVariants = String.join(", ", getCorrectVariants(mistake.getWord()));
                System.out.printf("Correct   : %s%s%s\n", ANSI_GREEN, correctVariants, ANSI_RESET);
                System.out.printf("You input : %s%s%s\n\n", ANSI_RED, mistake.getUserInput(), ANSI_RESET);
            }
        }
    }
}
