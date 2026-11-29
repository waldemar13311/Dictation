package ru.waldemar13311.Model.Implementations;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.annotation.JsonProperty;
import ru.waldemar13311.Model.DBDriver;
import ru.waldemar13311.Model.Word;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FromJSONFileDBDriver implements DBDriver {

    private final List<Word> words = new ArrayList<>();

    public FromJSONFileDBDriver(String path) throws IOException {
        try (Reader reader = Files.newBufferedReader(Path.of(path), StandardCharsets.UTF_8)) {
            readWords(reader);
        }
    }

    public FromJSONFileDBDriver(InputStream inputStream) throws IOException {
        try (Reader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
            readWords(reader);
        }
    }

    private void readWords(Reader reader) throws IOException {
        List<JsonWord> jsonWords = new ObjectMapper().readValue(reader, new TypeReference<List<JsonWord>>() {});

        for (JsonWord jsonWord : jsonWords) {
            if (jsonWord.original == null || jsonWord.translations == null || jsonWord.translations.isEmpty()) {
                throw new IllegalArgumentException(
                        "Every word in the json file must have \"Original\" and non-empty \"Translations\"");
            }
            String[] translations = jsonWord.translations.stream()
                    .map(String::trim)
                    .toArray(String[]::new);
            words.add(new Word(jsonWord.original.trim(), translations));
        }
    }

    @Override
    public List<Word> getWords() {
        return new ArrayList<>(words);
    }

    private static class JsonWord {
        @JsonProperty("Original")
        private String original;

        @JsonProperty("Translations")
        private List<String> translations;
    }
}
