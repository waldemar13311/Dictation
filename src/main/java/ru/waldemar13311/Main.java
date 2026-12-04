package ru.waldemar13311;

import com.fasterxml.jackson.core.JsonProcessingException;
import ru.waldemar13311.Model.Word;
import ru.waldemar13311.Model.Implementations.FromJSONFileDBDriver;
import ru.waldemar13311.ProgramModes.Console;
import ru.waldemar13311.ProgramModes.InputMode.InputOriginalWord;
import ru.waldemar13311.ProgramModes.InputMode.InputTranslationMode;
import ru.waldemar13311.ProgramModes.OnlyPrintMode.PrintOriginalMode;
import ru.waldemar13311.ProgramModes.OnlyPrintMode.PrintTranslationsMode;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws IOException {
        List<Word> words = loadWords(args);
        if (words == null) {
            return;
        }

        ModeSwitcher modeSwitcher = new ModeSwitcher();

        while (true) {
            Console.clear();

            System.out.printf("1. %s\n", PrintOriginalMode.TITLE);
            System.out.printf("2. %s\n", PrintTranslationsMode.TITLE);
            System.out.printf("3. %s\n", InputOriginalWord.TITLE);
            System.out.printf("4. %s\n", InputTranslationMode.TITLE);
            System.out.println("5. Exit");

            System.out.print("\nEnter a program mode: ");

            int menuNumber = Console.inputInt();

            switch (menuNumber) {
                case 1:
                    modeSwitcher.setProgramMode(new PrintOriginalMode());
                    break;

                case 2:
                    modeSwitcher.setProgramMode(new PrintTranslationsMode());
                    break;

                case 3:
                    modeSwitcher.setProgramMode(new InputOriginalWord());
                    break;

                case 4:
                    modeSwitcher.setProgramMode(new InputTranslationMode());
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Enter a correct number");
                    Console.inputEmptyEnter();
                    continue;
            }

            modeSwitcher.startMode(words);
        }
    }

    private static List<Word> loadWords(String[] args) {
        List<Word> words = new ArrayList<>();

        if (args.length == 0) {
            if (!addBundledWords(words)) {
                return null;
            }
        }
        for (String path : args) {
            if (!addWordsFromFile(words, path)) {
                return null;
            }
        }

        words = withoutDuplicates(words);
        if (words.isEmpty()) {
            System.out.println("The dictionary is empty");
            return null;
        }
        return words;
    }

    private static boolean addBundledWords(List<Word> words) {
        try (InputStream dictionary = Main.class.getResourceAsStream("/words.json")) {
            if (dictionary == null) {
                System.out.println("Dictionary file is not found. Pass a path to a json file: java -jar Dictation.jar words.json");
                return false;
            }
            words.addAll(new FromJSONFileDBDriver(dictionary).getWords());
            return true;
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Failed to read the bundled dictionary: " + e.getMessage());
            return false;
        }
    }

    private static boolean addWordsFromFile(List<Word> words, String path) {
        try {
            words.addAll(new FromJSONFileDBDriver(path).getWords());
            return true;
        } catch (JsonProcessingException e) {
            System.out.println("You have an error in your json file: " + path);
            return false;
        } catch (IOException e) {
            System.out.println("File is not found: " + path);
            return false;
        } catch (IllegalArgumentException e) {
            System.out.println(path + ": " + e.getMessage());
            return false;
        }
    }

    private static List<Word> withoutDuplicates(List<Word> words) {
        Set<String> seenOriginals = new HashSet<>();
        List<Word> uniqueWords = new ArrayList<>();

        for (Word word : words) {
            if (seenOriginals.add(word.getOriginal().toLowerCase(Locale.ROOT))) {
                uniqueWords.add(word);
            }
        }
        return uniqueWords;
    }
}
