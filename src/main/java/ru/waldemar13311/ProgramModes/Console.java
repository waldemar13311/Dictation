package ru.waldemar13311.ProgramModes;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class Console {

    private static final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));

    private static final int DEFAULT_TERMINAL_WIDTH = 80;

    private static Integer terminalWidthCache;

    public static void inputEmptyEnter() throws IOException {
        reader.readLine();
    }

    public static String inputString() throws IOException {
        return reader.readLine();
    }

    public static int inputInt() throws IOException {
        while (true) {
            String line = reader.readLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a correct number: ");
            }
        }
    }

    public static void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void showProgress(int processed, int total) {
        String progress = String.format("Progress: %d / %d", processed, total);
        int column = Math.max(1, terminalWidth() - progress.length() + 1);
        // сохранить позицию курсора, вывести прогресс в правом верхнем углу, вернуть курсор
        System.out.printf("\u001B[s\u001B[1;%dH%s\u001B[u", column, progress);
        System.out.flush();
    }

    private static int terminalWidth() {
        if (terminalWidthCache == null) {
            terminalWidthCache = detectTerminalWidth();
        }
        return terminalWidthCache;
    }

    private static int detectTerminalWidth() {
        try {
            Process process = new ProcessBuilder("sh", "-c", "tput cols < /dev/tty")
                    .redirectErrorStream(true)
                    .start();
            String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8).trim();
            process.waitFor();
            return Integer.parseInt(output);
        } catch (IOException | InterruptedException | NumberFormatException e) {
            return DEFAULT_TERMINAL_WIDTH;
        }
    }
}
