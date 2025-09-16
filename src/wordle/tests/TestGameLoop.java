/**
 * Course: SWE2710
 * Fall 2024
 * Wordle Project
 * Created: 10/10/2024
 */
package wordle.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import wordle.GameState;

/**
 * Class for testing User Story 3
 */
public class TestGameLoop {
    private static final int MAXIMUM_GUESSES_COUNT = 6;
    private GameState gameState;

    @BeforeEach
    protected void setup() {
        // Initialize variable for testing.
        // Cannot test controller functionality, so we test the GameState object instead.
        gameState = new GameState();
    }

    /*
    We need to test:
    1. Normal game behavior (input all 6 guesses, make sure they're valid)
    2.  ̶I̶n̶v̶a̶l̶i̶d̶ ̶w̶o̶r̶d̶ ̶e̶n̶t̶e̶r̶e̶d̶
     NOTE: Cannot test invalid word functionality, as that is based around the controller.
    3. Early game end (input the correct word early, make sure further input isn't accepted)
    */

    @Test
    @DisplayName("Testing Default Loop")
    protected void testNormalLoop() {
        for (int guess = 1; guess <= MAXIMUM_GUESSES_COUNT; guess++) {
            // Enter the word as a guess
            gameState.addGuess();
            // Make sure the guesses count increments as expected
            int usedGuesses = gameState.getUsedGuesses();
            Assertions.assertEquals(guess, usedGuesses);
        }
        Assertions.assertTrue(gameState.isGameEnded());
    }

    @Test
    @DisplayName("Test Early Game Completion")
    protected void testEarlyWin() {
        gameState.endGameEarly();
        // Validate that the game has been completed
        Assertions.assertTrue(gameState.isGameEnded());
    }



}
