/**
 * Course: SWE 2710 Team C
 * Kaiden Button Color Tests
 * Wordle Project
 */
package wordle.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import wordle.Controller;
import wordle.GameData;

import java.io.IOException;

/**
 * Tests for the checkGuess method in the Controller class
 */
public class ButtonColorTests {
    private Controller controller;
    private GameData gameData;

    @BeforeEach
    void setUp() {
        controller = new Controller();
    }



    @Test
    void testCheckGuessAllCorrect3Letters() {
        char[] inputWord = {'A', 'B', 'C'};
        String targetWord = "ABC";
        controller.setReferenceWord(targetWord.toCharArray());
        String[] expected = {"Correct", "Correct", "Correct"};
        String[] result = controller.checkGuess(inputWord);
        assertArrayEquals(expected, result, 
                "All correct letters should be correct for 3-letter word");
    }

    @Test
    void testCheckGuessAllCorrect4Letters() {
        char[] inputWord = {'A', 'B', 'C', 'D'};
        String targetWord = "ABCD";
        controller.setReferenceWord(targetWord.toCharArray());
        String[] expected = {"Correct", "Correct", "Correct", "Correct"};
        String[] result = controller.checkGuess(inputWord);
        assertArrayEquals(expected, result, 
                "All correct letters should be correct for 4-letter word");
    }

    @Test
    void testCheckGuessAllCorrect5Letters() {
        char[] inputWord = {'A', 'B', 'C', 'D', 'E'};
        String targetWord = "ABCDE";
        controller.setReferenceWord(targetWord.toCharArray());
        String[] expected = {"Correct", "Correct", "Correct", "Correct", "Correct"};
        String[] result = controller.checkGuess(inputWord);
        assertArrayEquals(expected, result, 
                "All correct letters should be correct for 5-letter word");
    }

    @Test
    void testCheckGuessAllCorrect6Letters() {
        char[] inputWord = {'A', 'B', 'C', 'D', 'E', 'F'};
        String targetWord = "ABCDEF";
        controller.setReferenceWord(targetWord.toCharArray());
        String[] expected = {"Correct", "Correct", "Correct", "Correct", "Correct", "Correct"};
        String[] result = controller.checkGuess(inputWord);
        assertArrayEquals(expected, result, 
                "All correct letters should be correct for 6-letter word");
    }

    @Test
    void testCheckGuessAllMisplaced3Letters() {
        char[] inputWord = {'B', 'C', 'A'};
        String targetWord = "ABC";
        controller.setReferenceWord(targetWord.toCharArray());
        String[] expected = {"Misplaced", "Misplaced", "Misplaced"};
        String[] result = controller.checkGuess(inputWord);
        assertArrayEquals(expected, result, 
                "All misplaced letters should be misplaced for 3-letter word");
    }

    @Test
    void testCheckGuessMixedResults() {
        char[] guess = {'A', 'C', 'D'};
        String targetWord = "ABC";
        controller.setReferenceWord(targetWord.toCharArray());
        String[] expected = {"Correct", "Misplaced", "Incorrect"};
        String[] result = controller.checkGuess(guess);
        assertArrayEquals(expected, result, 
                "Mixed results should be correct, misplaced, incorrect for 3-letter word");
    }

    @Test
    void testCheckGuessAllIncorrect() {
        char[] guess = {'X', 'Y', 'Z'};
        String targetWord = "ABC";
        controller.setReferenceWord(targetWord.toCharArray());
        String[] expected = {"Incorrect", "Incorrect", "Incorrect"};
        String[] result = controller.checkGuess(guess);
        assertArrayEquals(expected, result, 
                "All incorrect letters should be incorrect for 3-letter word");
    }

    @Test
    void testCheckGuessApple() {
        char[] guess = {'A', 'P', 'L', 'E', 'E'};
        String targetWord = "APPLE";
        controller.setReferenceWord(targetWord.toCharArray());
        String[] expected = {"Correct", "Correct", "Misplaced", "Incorrect", "Correct"};
        String[] result = controller.checkGuess(guess);
        assertArrayEquals(expected, result, 
                "All correct letters should be correct for 5-letter word");
    }

}