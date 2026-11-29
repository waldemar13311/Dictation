package ru.waldemar13311.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class WordTest {

    @Test
    void keepsItsOwnCopyOfTranslations() {
        String[] translations = {"быть"};

        Word word = new Word("be", translations);
        translations[0] = "changed";
        word.getTranslationsOfAWord()[0] = "changed";

        assertArrayEquals(new String[]{"быть"}, word.getTranslationsOfAWord());
    }
}
