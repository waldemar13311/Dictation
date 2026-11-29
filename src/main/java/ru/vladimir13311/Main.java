package ru.vladimir13311;


import org.json.simple.parser.ParseException;
import ru.vladimir13311.Model.DBDriver;
import ru.vladimir13311.Model.Implementations.FromJSONFileDBDriver;
import ru.vladimir13311.ProrgamModes.Console;
import ru.vladimir13311.ProrgamModes.InputMode.InputOriginalWord;
import ru.vladimir13311.ProrgamModes.InputMode.InputTranslationMode;
import ru.vladimir13311.ProrgamModes.OnlyPrintMode.PrintOriginalMode;
import ru.vladimir13311.ProrgamModes.OnlyPrintMode.PrintTranslationsMode;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        String pathToFile = args[0];

        DBDriver driver = null;
        try {
            driver = new FromJSONFileDBDriver(pathToFile);
        } catch (ParseException e) {
            System.out.println("You have an error in your json file");
            return;
        } catch (IOException e) {
            System.out.println("File is not found");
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
}
