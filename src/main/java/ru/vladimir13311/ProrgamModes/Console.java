package ru.vladimir13311.ProrgamModes;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Console {

    private static final Scanner scanner = new Scanner(System.in);
    private static final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    public static void inputEmptyEnter() throws IOException {
        reader.readLine();
    }

    public static String inputString() throws IOException {
        return reader.readLine();
    }

    public static int inputInt() {
        return scanner.nextInt();
    }

    public static void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
