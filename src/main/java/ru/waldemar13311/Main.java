package ru.waldemar13311;

import com.fasterxml.jackson.core.JsonProcessingException;
import ru.waldemar13311.Model.DBDriver;
import ru.waldemar13311.Model.Implementations.FromJSONFileDBDriver;
import ru.waldemar13311.ProgramModes.Console;
import ru.waldemar13311.ProgramModes.InputMode.InputOriginalWord;
import ru.waldemar13311.ProgramModes.InputMode.InputTranslationMode;
import ru.waldemar13311.ProgramModes.OnlyPrintMode.PrintOriginalMode;
import ru.waldemar13311.ProgramModes.OnlyPrintMode.PrintTranslationsMode;

import java.io.IOException;
import java.io.InputStream;

public class Main {

    public static void main(String[] args) throws IOException {
        DBDriver driver = createDriver(args);
        if (driver == null) {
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

            modeSwitcher.startMode(driver.getWords());
        }
    }

    private static DBDriver createDriver(String[] args) {
        try {
            if (args.length > 0) {
                return new FromJSONFileDBDriver(args[0]);
            }

            InputStream bundledDictionary = Main.class.getResourceAsStream("/words.json");
            if (bundledDictionary == null) {
                System.out.println("Dictionary file is not found. Pass a path to a json file: java -jar Dictation.jar words.json");
                return null;
            }
            return new FromJSONFileDBDriver(bundledDictionary);
        } catch (JsonProcessingException e) {
            System.out.println("You have an error in your json file");
        } catch (IOException e) {
            System.out.println("File is not found");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}
