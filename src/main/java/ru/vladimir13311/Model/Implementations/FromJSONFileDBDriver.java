package ru.vladimir13311.Model.Implementations;

import org.apache.commons.text.WordUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import ru.vladimir13311.Model.DBDriver;
import ru.vladimir13311.Model.Word;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

public class FromJSONFileDBDriver implements DBDriver {

    private String path;
    private ArrayList<Word> words = new ArrayList<>();

    public FromJSONFileDBDriver(String path) throws IOException, ParseException {
        this.path = path;
        readWordsFromJSONFile();
    }

    private void readWordsFromJSONFile() throws IOException, ParseException {
        JSONParser jsonParser = new JSONParser();
        JSONArray jsonArray = (JSONArray) jsonParser.parse(new FileReader(path));
        Iterator<JSONObject> wordIterator = jsonArray.iterator();

        while (wordIterator.hasNext()) {
            JSONObject elementOfJSONArray = wordIterator.next();

            String original = elementOfJSONArray.get("Original").toString();

            int numberOfTranslation = ((JSONArray) elementOfJSONArray.get("Translations")).size();
            Iterator<String> translationIterator = ((JSONArray) elementOfJSONArray.get("Translations")).iterator();

            String[] translationsOfAWord = new String[numberOfTranslation];
            int i = 0;
            while (translationIterator.hasNext()) {
                translationsOfAWord[i++] = WordUtils.capitalize(translationIterator.next());
            }
            words.add(new Word(WordUtils.capitalize(original), translationsOfAWord));
        }

    }

    @Override
    public ArrayList<Word> getWords() {
        return words;
    }
}
