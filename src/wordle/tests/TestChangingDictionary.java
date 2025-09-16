/**
 * Course: SWE2710
 * Fall 2024
 * Wordle Project
 */
package wordle.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import wordle.GameData;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Class for testing User Story 12
 */
public class TestChangingDictionary {
    private static final int DEFAULT_WORD_LENGTH = 5;
    private GameData testGameData;
    private List<String> testDictionary;

    @BeforeEach
    protected void setup() throws IOException {
        testGameData = new GameData(DEFAULT_WORD_LENGTH);
        testDictionary = new ArrayList<>();
    }

    /*
    We need to test the following:
    1. Test loading various invalid dictionaries
        a. Make sure all words match the configurable length
        b. Make sure there aren't any words with special characters
        c. Make sure there are at least 6 words in the dictionary
    2. Test loading a valid dictionary
    */

    @Test
    @DisplayName("Testing dictionary with words of varied lengths")
    protected void testInvalidDictionaryVariedLengths() {
        // Test a dictionary with a wrong-length word at the end of the list
        testDictionary.add("words");
        testDictionary.add("worda");
        testDictionary.add("wordb");
        testDictionary.add("wordc");
        testDictionary.add("wordf");
        testDictionary.add("word");
        Assertions.assertFalse(testGameData.changeDictionary(testDictionary));
        // Clear dictionary before testing another edge case.
        testDictionary.clear();
        // Test a dictionary with a wrong-length word at the middle of the list
        testDictionary.add("words");
        testDictionary.add("wordc");
        testDictionary.add("wordd");
        testDictionary.add("word");
        testDictionary.add("worde");
        testDictionary.add("wordf");
        Assertions.assertFalse(testGameData.changeDictionary(testDictionary));
        testDictionary.clear();
        // Test a dictionary with a wrong-length word at the start of the list
        testDictionary.add("word");
        testDictionary.add("words");
        testDictionary.add("wordc");
        testDictionary.add("wordd");
        testDictionary.add("worde");
        testDictionary.add("wordf");
        Assertions.assertFalse(testGameData.changeDictionary(testDictionary));
        testDictionary.clear();
        // Test a dictionary where all words are the wrong length
        testDictionary.add("wors");
        testDictionary.add("worc");
        testDictionary.add("worw");
        testDictionary.add("wort");
        testDictionary.add("wory");
        testDictionary.add("woru");
        Assertions.assertFalse(testGameData.changeDictionary(testDictionary));
    }

    @Test
    @DisplayName("Testing dictionary with words containing invalid characters")
    protected void testInvalidDictionaryInvalidCharacters() {
        // Invalid word in middle of dictionary
        testDictionary.add("worda");
        testDictionary.add("wordb");
        testDictionary.add("wo*dc");
        testDictionary.add("wordd");
        testDictionary.add("worde");
        testDictionary.add("wordf");
        Assertions.assertFalse(testGameData.changeDictionary(testDictionary));
        testDictionary.clear();
        // Invalid word at start of dictionary
        testDictionary.add("wo*da");
        testDictionary.add("wordb");
        testDictionary.add("wordc");
        testDictionary.add("wordd");
        testDictionary.add("worde");
        testDictionary.add("wordf");
        Assertions.assertFalse(testGameData.changeDictionary(testDictionary));
        testDictionary.clear();
        // Invalid word at end of dictionary
        testDictionary.add("worda");
        testDictionary.add("wordb");
        testDictionary.add("wordc");
        testDictionary.add("wordd");
        testDictionary.add("worde");
        testDictionary.add("wo*df");
        Assertions.assertFalse(testGameData.changeDictionary(testDictionary));
        testDictionary.clear();
        // Invalid letter is first character
        testDictionary.add("*orda");
        testDictionary.add("wordb");
        testDictionary.add("wordc");
        testDictionary.add("wordd");
        testDictionary.add("worde");
        testDictionary.add("wordf");
        Assertions.assertFalse(testGameData.changeDictionary(testDictionary));
        testDictionary.clear();
        // Invalid letter is last character
        testDictionary.add("worda");
        testDictionary.add("wordb");
        testDictionary.add("wordc");
        testDictionary.add("wordd");
        testDictionary.add("worde");
        testDictionary.add("word*");
        Assertions.assertFalse(testGameData.changeDictionary(testDictionary));
        testDictionary.clear();
    }

    @Test
    @DisplayName("Testing under-sized dictionary")
    protected void testSmallDictionary() {
        // Test a dictionary with only 5 words
        testDictionary.add("worda");
        testDictionary.add("wordb");
        testDictionary.add("wordc");
        testDictionary.add("wordd");
        testDictionary.add("worde");
        Assertions.assertFalse(testGameData.changeDictionary(testDictionary));
        testDictionary.clear();
        // Test an empty dictionary
        Assertions.assertFalse(testGameData.changeDictionary(testDictionary));
        // Test a dictionary that doesn't have enough unique words
        testDictionary.add("worda");
        testDictionary.add("wordb");
        testDictionary.add("wordc");
        testDictionary.add("wordd");
        testDictionary.add("worde");
        testDictionary.add("worde");
        Assertions.assertFalse(testGameData.changeDictionary(testDictionary));
    }

    @Test
    @DisplayName("Testing valid dictionary")
    protected void testValidDictionary() {
        // Test making a dictionary with 6 unique words
        testDictionary.add("worda");
        testDictionary.add("wordb");
        testDictionary.add("wordc");
        testDictionary.add("wordd");
        testDictionary.add("worde");
        testDictionary.add("wordf");
        Assertions.assertTrue(testGameData.changeDictionary(testDictionary));
    }
}