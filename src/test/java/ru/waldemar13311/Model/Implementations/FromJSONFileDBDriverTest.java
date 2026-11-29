package ru.waldemar13311.Model.Implementations;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.waldemar13311.Model.Word;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FromJSONFileDBDriverTest {

    @TempDir
    Path tempDir;

    @Test
    void readsWordsFromJsonFile() throws IOException {
        Path file = createFile(
                "[{\"Original\": \"be\", \"Translations\": [\"быть\", \"казаться\"]}, " +
                "{\"Original\": \"iPhone\", \"Translations\": [\"айфон\"]}]");

        List<Word> words = new FromJSONFileDBDriver(file.toString()).getWords();

        assertEquals(2, words.size());
        assertEquals("be", words.get(0).getOriginal());
        assertArrayEquals(new String[]{"быть", "казаться"}, words.get(0).getTranslationsOfAWord());
        assertEquals("iPhone", words.get(1).getOriginal());
    }

    @Test
    void getWordsReturnsDefensiveCopy() throws IOException {
        Path file = createFile("[{\"Original\": \"ten\", \"Translations\": [\"десять\"]}]");

        FromJSONFileDBDriver driver = new FromJSONFileDBDriver(file.toString());
        driver.getWords().clear();

        assertEquals(1, driver.getWords().size());
    }

    @Test
    void wordWithoutTranslationsIsRejected() throws IOException {
        Path file = createFile("[{\"Original\": \"be\"}]");

        assertThrows(IllegalArgumentException.class, () -> new FromJSONFileDBDriver(file.toString()));
    }

    @Test
    void malformedJsonIsRejected() throws IOException {
        Path file = createFile("[{\"Original\": ]");

        assertThrows(JsonProcessingException.class, () -> new FromJSONFileDBDriver(file.toString()));
    }

    @Test
    void missingFileIsReportedAsIoError() {
        assertThrows(IOException.class,
                () -> new FromJSONFileDBDriver(tempDir.resolve("no-such-file.json").toString()));
    }

    private Path createFile(String content) throws IOException {
        Path file = tempDir.resolve("words.json");
        Files.writeString(file, content);
        return file;
    }
}
