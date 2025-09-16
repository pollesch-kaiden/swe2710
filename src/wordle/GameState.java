/**
 * Course: SWE2710
 * Fall 2024
 * Wordle Project
 */
package wordle;

/**
 * A class for storing data related to the current game state.
 * @author millers
 */
public class GameState {
    private static final int MAXIMUM_GUESSES_COUNT = 6;
    private int usedGuesses;
    private boolean gameEnded;

    /**
     * Constructor for GameState class, initialized on game start.
     */
    public GameState() {
        usedGuesses = 0;
        gameEnded = false;
    }

    public int getUsedGuesses() {
        return usedGuesses;
    }

    public boolean isGameEnded() {
        return gameEnded;
    }

    /**
     * Increase the usedGuesses variable when a guess is made.
     * Also runs updateGameStatus() to keep the game status accurate.
     */
    public void addGuess() {
        usedGuesses++;
        updateGameStatus();
    }

    /**
     * Check if the game has ended yet.
     * @return the new status of the game.
     */
    public boolean updateGameStatus() {
        if (usedGuesses == MAXIMUM_GUESSES_COUNT) {
            gameEnded = true;
        }
        return gameEnded;
    }

    /**
     * Mark the game as ended, regardless of the currently used guesses.
     * This should be used when ending the game after the correct word is inputted.
     */
    public void endGameEarly() {
        this.gameEnded = true;
    }

    /**
     * Mark the game as ended, regardless of the currently used guesses.
     * This should be used when ending the game after all guesses have been used.
     */
    public void endGame() {
        this.gameEnded = true;
    }
}
