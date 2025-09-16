/**
 * Course: SWE2710
 * Fall 2024
 * Wordle Project
 */
package wordle;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * An object for storing all data relevant to this game's operation.
 * @author millers, polleschk
 */
public class GameData {
    private static final int MINIMUM_WORD_LIST_SIZE = 6;
    private int currentWordLength;
    private static ReferenceWordList currentWordList;
    private static char[] referenceWord;
    private Controller controller;

    /**
     * A constructor for initializing the GameData object
     * @param length The currently set word length
     * @throws IOException when the default word list cannot be found
     */
    public GameData(int length) throws IOException {
        currentWordLength = length;
        currentWordList = new ReferenceWordList();
        referenceWord = currentWordList.getRandomWord().toCharArray();
    }

    /**
     * Changes the currentWordList using the inputted file
     * @param wordList the new dictionary File to load.
     */
    public void changeDictionary(File wordList) {
        List<String> words;
        try {
            words = Files.readAllLines(wordList.toPath());
        } catch (IOException | NullPointerException e) {
            Controller.prepareToastMessage("The provided word list could not be read", "red");
            return;
        }
        // Now that we have a List of words, the remaining functionality
        // should be identical to the other changeDictionary method.
        changeDictionary(words);
    }

    /**
     * Sets the reference word to the inputted word
     * @param word The word to use as a reference word
     */
    public void setReferenceWord(char[] word) {
        referenceWord = word;
    }

    /**
     * Sets the reference word to the inputted word
     */
    public static void setRandomReferenceWord() {
        referenceWord = currentWordList.getRandomWord().toCharArray();
    }

    /**
     * Changes the currentWordList using the inputted list of words
     * @param wordList the List of Strings to use as a new ReferenceWordList
     * @return true on success, otherwise false.
     */
    public boolean changeDictionary(List<String> wordList) {
        // Run validateDictionary to validate the dictionary
        boolean valid = validateDictionary(wordList);
        if (valid) {
            Controller.prepareToastMessage("Changed dictionary successfully", "green");
            // If the dictionary is valid, update the currentWordList,
            // set a new referenceWord, and return success.
            currentWordList = new ReferenceWordList(wordList);
            referenceWord = currentWordList.getRandomWord().toCharArray();
            return true;
        } else {
            // The dictionary must be invalid, so reset the referenceWord and return failure
            referenceWord = currentWordList.getRandomWord().toCharArray();
            return false;
        }
    }

    /**
     * Private method for making sure the provided dictionary is valid.
     * @param wordList the List of Strings to treat as a dictionary
     * @return true if the list is valid, otherwise false.
     */
    private boolean validateDictionary(List<String> wordList) {
        // Make sure there are enough unique words in the word list to play the game.
        Set<String> uniqueWords = new HashSet<>(wordList);
        if (uniqueWords.size() < MINIMUM_WORD_LIST_SIZE) {
            // Early return to improve code performance
            Controller.prepareToastMessage("The word list contains less than 6 unique words", "red");
            return false;
        }

        // Prepare a validity boolean (I can't do too many early returns because of Checkstyle).
        boolean valid = true;

        // Check the length of the first word.
        int firstWordLength = wordList.getFirst().length();

        // Check each word in the word list
        for (String word : wordList) {
            if (word.length() != firstWordLength) {
                Controller.prepareToastMessage("The word list contains multiple word lengths",
                                                                                            "red");
                valid = false;
                break;
            }

            // Make sure all words match the configurable length
            if (word.length() != currentWordLength) {
                String errorMessage = "The word list contains words of length " + word.length() +
                        ". The currently set word length is " + currentWordLength;
                Controller.prepareToastMessage(errorMessage, "red");
                valid = false;
                break;
            }

            // Make sure there aren't any words with special characters
            char[] letters = word.toCharArray();
            for (char letter : letters) {
                if (!Character.isLetter(letter)) {
                    Controller.prepareToastMessage(
                            "The world list contains invalid characters", "red");
                    valid = false;
                    break;
                }
            }
        }

        // Return the determined validity
        return valid;
    }

    /**
     * Changes the currently set word length
     * @param length the new word length to apply
     * @return true if the length changed, otherwise false.
     */
    public boolean changeWordLength(int length) {
        if (length == currentWordLength) {
            return false;
        }
        currentWordLength = length;
        return true;
    }

    public int getWordLength() {
        return currentWordLength;
    }

    public char[] getReferenceWord() {
        return referenceWord;
    }

    public ReferenceWordList getWordList() {
        return currentWordList;
    }

    /**
     * TODO - User Story 15
     * @param file
     * @return
     */
    public File loadMultipleGuesses(File file) {
        return null;
    }

    /**
     * TODO - User Story 14
     * @return
     */
    public boolean runAlgorithmTest() {
        return false;
    }
}