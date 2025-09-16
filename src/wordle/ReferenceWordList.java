/**
 * Course: SWE2710
 * Fall 2024
 * Wordle Project
 */
package wordle;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * An object for storing the reference words
 * @author millers, pichan
 */
public class ReferenceWordList {
    protected List<String> words;

    /**
     * Default ReferenceWordList constructor
     * @throws IOException when the default word list cannot be found
     */
    public ReferenceWordList() throws IOException {
        words = new ArrayList<>();
        InputStream input = this.getClass().getResourceAsStream("wordle.txt");
        if (input == null) {
            // Loaded from IDE, use FileSystems class to find the path to the words
            Path pathToWordList =
                    FileSystems.getDefault().getPath("", "wordle.txt");
            // Read the located dictionary and add the strings to a list of strings.
            words = Files.readAllLines(pathToWordList);
        } else {
            // Loaded from JAR, use Scanner to load words from InputStream
            Scanner scanner = new Scanner(input);
            while (scanner.hasNextLine()) {
                words.add(scanner.nextLine());
            }
        }
    }

    /**
     * Alternate ReferenceWordList constructor
     * @param words the list of words to use as a ReferenceWordList
     */
    public ReferenceWordList(List<String> words) {
        this.words = words;
    }

    public List<String> getWords() {
        return words;
    }

    /**
     * Get a random word from this ReferenceWordList
     * @return a random word from the list
     */
    public String getRandomWord() {
        int randomIndex = (int) (Math.random() * words.size());
        return words.get(randomIndex);
    }
}