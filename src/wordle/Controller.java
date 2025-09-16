/**
 * Course: SWE2710
 * Fall 2024
 * Wordle Project
 */
package wordle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.Objects;

/**
 * This is the controller class for our wordle project
 * @author TeamC
 */
public class Controller {
    private static final Driver GAME = new Driver();
    private static final int DEFAULT_WORD_LENGTH = 5;
    private static final int MAX_NUM_GUESSES = 6;

    /**
     * letter at cell (0,0) in the gridPane
     */
    @FXML
    private Label letter01;
    @FXML
    private Button statsButton;
    @FXML
    private Button loadButton;
    @FXML
    private Button logoutButton;
    @FXML
    private Button hintButton;
    @FXML
    private Button loginButton;
    @FXML
    private Button signUpButton;
    @FXML
    private Button submit;
    @FXML
    private ListView<String> visibleGuesses;
    @FXML
    private Button backspace;
    @FXML
    private Button enter;
    @FXML
    private GridPane gridPane;
    @FXML
    private GridPane guessPane;
    @FXML
    private Label toastMessage;

    private int rowCount = 0;

    private int keyColumnCount = 0;

    private char[] inputWord;

    private char[] referenceWord;

    // Variables for storing next toast message (messages from other classes)
    private static String nextMessage = "";
    private static String nextColor = "";
    private static boolean newMessage = false;

    // Array for holding Label rows
    private final Label[][] rowArray =
            new Label[MAX_NUM_GUESSES][DEFAULT_WORD_LENGTH]; // 6 rows, 5 columns

    /**
     * Constructor for the Controller class, to initialize referenceWord
     */
    public Controller() {
        referenceWord = GAME.getGameData().getReferenceWord();
    }

    public void setReferenceWord(char[] referenceWord) {
        this.referenceWord = referenceWord;
    }

    /**
     * Will get the input word as a function, which can be called outside class
     * @return char[] - the user's guess in a char array
     */
    public char[] getInputWord(){
        return inputWord;
    }

    /**
     * Sets the user's guess to an array of chars
     * @param guess - user's guess
     */
    private void setInputWord(String guess){
        this.inputWord = guess.toCharArray();
    }

    /**
     * Restarts the current game
     */
    protected void restartGame() {
        // Reset the Driver's gameState
        GAME.resetGameState();

        // Empty all labels and remove all colors
        for (Label[] labels : rowArray) {
            for (Label label : labels) {
                if (label.getText().isEmpty()) {
                    // If the label is empty, then all filled labels were accessed.
                    break;
                }
                removeButtonColor(label.getText());
                removeCharColor(label.getId());
                label.setText("");
            }
        }

        // Reset row and column counters
        keyColumnCount = 0;
        rowCount = 0;

        // Update the local referenceWord with the newly generated word
        GameData.setRandomReferenceWord();
    }

    /**
     * initializes an array for use in enter key press
     */
    @FXML
    private void initialize() {
        // Initialize a local referenceWord variable for convenience
        referenceWord = GAME.getGameData().getReferenceWord();

        // If there's an error message from initializing the Driver,
        // this is the earliest place we would receive it.
        if (newMessage) {
            showToastMessage(nextMessage, nextColor);
        }

        //Initialize the user session for user data when the current user needs to be fetched.
        UserSession session = UserSession.getInstance();
        String username = session.getUsername();
        int clearanceLevel = session.getClearanceLevel();

        int columnUpdate;
        for(int k = 0; k < MAX_NUM_GUESSES; k++) {
            for (int j = 0; j < DEFAULT_WORD_LENGTH; j++) {
                columnUpdate = j + 1;
                String textfieldID = "letter" + rowCount + columnUpdate;
                rowArray[k][j] = (Label) guessPane.lookup("#" + textfieldID);
            }
            rowCount++;
        }
        rowCount = 0;
    }

    /**
     * Handles the user pressing the enter key to submit their guess
     * @param event - the event of the user pressing the enter key
     */
    @FXML
    public void handleEnterKeyPress(KeyEvent event) {
        //Not allow the user to submit a guess if the game has ended
        if (GAME.getGameState().isGameEnded()) {
            showToastMessage("Game has ended.\nPlease logout and sign-in to play again.", "red");
            return;
        }

        char[] guess = new char[DEFAULT_WORD_LENGTH];
        // Retrieve the current row from the Game's GameState
        int currentRow = GAME.getGameState().getUsedGuesses();

        // Determine the guess based on the first character in the row's labels
        for (int i = 0; i < DEFAULT_WORD_LENGTH; i++) {
            Label label = rowArray[currentRow][i];
            if (label.getText().isEmpty()) {
                showToastMessage("Incomplete guess.\nPlease fill all letters.", "yellow");
                return;
            }
            guess[i] = label.getText().charAt(0); //labels[0] for row 1
        }
        // Submit the user's guess
        submitGuess(new String(guess));
    }

    /**
     * Handles the user pressing a letter key to enter a letter
     * into the next label and will be uppercase
     * @param event - the event of the user pressing a letter key
     */
    @FXML
    public void handleKeyPress(KeyEvent event) {
        //Not allow the user to enter a letter if the game has ended
        if (GAME.getGameState().isGameEnded()) {
            showToastMessage("Game has ended.\nPlease logout and sign-in to play again.", "red");
            return;
        }
        String letter = event.getText().toUpperCase();
        if (letter.matches("[A-Z]") && keyColumnCount < DEFAULT_WORD_LENGTH) {
            keyColumnCount++;
            int currentRow = GAME.getGameState().getUsedGuesses();

            for (int i = 0; i < DEFAULT_WORD_LENGTH; i++) {
                Label label = rowArray[currentRow][i];
                if (label.getText().isEmpty()) {
                    label.setText(letter);
                    return;
                }
            }
        }
    }

    /**
     * Handles the user pressing the backspace key to delete the last letter entered
     * @param event - the event of the user pressing the backspace key
     */
    @FXML
    public void handleBackspaceKeyPress(KeyEvent event) {
        //Not allow the user to delete a letter if the game has ended
        if (GAME.getGameState().isGameEnded()) {
            showToastMessage("Game has ended.\nPlease logout and sign-in to play again.", "red");
            return;
        }

        int currentRow = GAME.getGameState().getUsedGuesses();
        if (keyColumnCount > 0) {
            keyColumnCount--;
            Label label = rowArray[currentRow][keyColumnCount];
            label.setText("");
        }
    }

    /**
     * Handles the user pressing a button on the virtual keyboard
     * to enter a letter into the next label
     * @param actionEvent - the event of the user pressing a key
     */
    @FXML
    public void handleButtonPress(ActionEvent actionEvent) {
        resetToastMessage();
        //Not allow the user to enter a letter if the game has ended
        if (GAME.getGameState().isGameEnded()) {
            showToastMessage("Game has ended.\nPlease logout and sign-in to play again.", "red");
            return;
        }

        Button button = (Button) actionEvent.getSource();
        String letter = button.getText();
        if (letter.matches("[A-Z]") && keyColumnCount < DEFAULT_WORD_LENGTH) {
            keyColumnCount++;
            int currentRow = GAME.getGameState().getUsedGuesses();

            for (int i = 0; i < DEFAULT_WORD_LENGTH; i++) {
                Label label = rowArray[currentRow][i];
                if (label.getText().isEmpty()) {
                    label.setText(letter);
                    return;
                }
            }
        }
    }

    /**
     * Handles the user pressing the `submit` button on virtual keyboard to submit their guess
     */
    @FXML
    public void handleEnterButtonPress() {
        resetToastMessage();
        //Not allow the user to submit a guess if the game has ended
        if (GAME.getGameState().isGameEnded()) {
            showToastMessage("Game has ended.\nPlease logout and sign-in to play again.", "red");
            return;
        }
        char[] guess = new char[DEFAULT_WORD_LENGTH];
        //Retrieve the current row from the Game's GameState
        int currentRow = GAME.getGameState().getUsedGuesses();

        //Determine the guess based on the first character in the row's labels
        for (int i = 0; i < DEFAULT_WORD_LENGTH; i++) {
            Label label = rowArray[currentRow][i];
            if (label.getText().isEmpty()) {
                showToastMessage("Incomplete guess.\nPlease fill all letters.", "yellow");
                return;
            }
            guess[i] = label.getText().charAt(0); //labels[0] for row 1
        }
        submitGuess(new String(guess));
    }

    /**
     * Handles the user pressing the backspace button on virtual keyboard
     * to delete the last letter entered
     */
    @FXML
    public void handleBackspaceButtonPress() {
        resetToastMessage();
        //Not allow the user to delete a letter if the game has ended
        if (GAME.getGameState().isGameEnded()) {
            showToastMessage("Game has ended.\nPlease logout and sign-in to play again.", "red");
            return;
        }
        int currentRow = GAME.getGameState().getUsedGuesses();
        if (keyColumnCount > 0) {
            keyColumnCount--;
            Label label = rowArray[currentRow][keyColumnCount];
            label.setText("");
        }
    }

    /**
     * Checks if the user's guess is valid by comparing its length
     * to the length of the words in the reference list
     * and by checking if the word entered is in the reference
     * list dictionary
     * @param guess - the users guess
     * @return boolean - true if the guess is valid, false otherwise
     */
    public boolean validateGuess(String guess) {
        // Get the current word list and word length from the Game's GameData
        ReferenceWordList refWordList = GAME.getGameData().getWordList();
        if (guess.length() == GAME.getGameData().getWordLength()){
            if (refWordList.getWords().contains(guess)){
                return true;
            } else {
                showToastMessage("Word is not in Dictionary", "yellow");
                return false;
            }
        } else {
            showToastMessage("Word is Incorrect Length", "yellow");
            return false;
        }
    }

    /**
     * Compares the user's guess with the target word
     * @param guess the character array containing the user's guess
     * @return an array of results showing the correctness of each letter
     */
    public String[] checkGuess(char[] guess){
        String[] result = new String[guess.length];
        boolean[] letterUsed = new boolean[referenceWord.length];

        char[] targetLetters = referenceWord;

        //Check for letters in the correct position
        for (int i = 0; i < guess.length; i++) {
            if (guess[i] == targetLetters[i]) {
                result[i] = "Correct";
                letterUsed[i] = true;
            } else {
                result[i] = "Incorrect";
            }
        }

        //Check for misplaced letters
        for (int i = 0; i < guess.length; i++) {
            if (result[i].equals("Incorrect")) {
                for (int j = 0; j < targetLetters.length; j++) {
                    if (!letterUsed[j] && guess[i] == targetLetters[j]) {
                        result[i] = "Misplaced";
                        letterUsed[j] = true;
                        break;
                    }
                }
            }
        }
        return result;
    }

    /**
     * Updates the keyboard button colors based on the guess.
     * @param guess the character array of the user's guess
     */
    public void updateColors(char[] guess) {
        String[] results = checkGuess(guess);

        //rowNum will increase from 0-5 each time setColors() is called to mark row count
        for (int i = 0; i < guess.length; i++) {
            String buttonID = String.valueOf(guess[i]).toUpperCase();
            String currentColor = getButtonColor(buttonID);
            //numAdd corrects start of i at 0 to start at 1 for labelID
            int columnUpdate = i + 1;
            String labelID = "letter" + rowCount + columnUpdate;
            switch (results[i]) {
                case "Correct":
                    if (!currentColor.equals("green")) {
                        setButtonColorGreen(buttonID);
                    }
                    setGreenChar(labelID);
                    break;
                case "Misplaced":
                    if (!currentColor.equals("green")) {
                        setButtonColorYellow(buttonID);
                    }
                    setYellowChar(labelID);
                    break;
                case "Incorrect":
                    if (currentColor.equals("none")) {
                        setButtonColorGrey(buttonID);
                    }
                    setGrayChar(labelID);
                    break;
            }
        }
        rowCount++;
    }

    /**
     * Retrieves the color of a button
     * @param buttonID The ID of the button to get the color of
     * @return The color of the button
     */
    private String getButtonColor(String buttonID){
        Button button = (Button) gridPane.lookup("#" + buttonID);
        if (button != null) {
            String style = button.getStyle();
            if (style.contains("#538d4e")) {
                return "green";
            } else if (style.contains("#b59f3b")) {
                return "yellow";
            } else if (style.contains("#3a3a3c")) {
                return "grey";
            }
        }
        return "none";
    }

    /**
     * A method for loading in a new dictionary
     */
    @FXML
    private void changeDictionary() {
        // Create a FileChooser and use it to get a user-selected file.
        FileChooser dictionaryChooser = new FileChooser();
        File newDictionary = dictionaryChooser.showOpenDialog(loadButton.getScene().getWindow());

        // Run the GameData changeDictionary method on the chosen file
        GAME.getGameData().changeDictionary(newDictionary);

        // Restart the game
        restartGame();

        // If any toast messages were stored during this process, show them.
        if (newMessage) {
            showToastMessage(nextMessage, nextColor);
        }
    }

    /**
     * Handles the user clicking the stats button
     * @param actionEvent the event that triggered this method
     */
    public void handleLogout(ActionEvent actionEvent) {
        //Clear the user's session
        UserSession session = UserSession.getInstance();
        session.clearSession();

        try {
            // Load the welcome page
            Parent welcomePage = FXMLLoader.load(getClass().getResource("FXMLFiles/WelcomePage.fxml"));
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            Scene scene = new Scene(welcomePage);
            scene.getStylesheets().add(Objects.requireNonNull(getClass()
                    .getResource("FXMLFiles/wordleWelcomePage.css")).toExternalForm());
            stage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
        restartGame();
    }


    /**
     * Handles submitting the user's guess
     * @param guess The user's guess
     */
    public void submitGuess(String guess) {
        showToastMessage("Submitting Guess: " + guess);
        guess = guess.toLowerCase();
        String normalizedRefWord = new String(referenceWord).toLowerCase();
        // Check if the word is valid
        if (validateGuess(guess)) {
            updateColors(guess.toCharArray());
            // If the word is valid, we can track the guess,
            // then check if the word is the correct guess.
            GAME.getGameState().addGuess();
            if (guess.equals(normalizedRefWord)) {
                GAME.getGameState().endGameEarly();
                showToastMessage("You guessed correctly!", "green");
            } else if (GAME.getGameState().getUsedGuesses() >= 6) {
                GAME.getGameState().endGame();
                showToastMessage("The word was: " + normalizedRefWord, "red");
            } else {
                showToastMessage("You guessed incorrectly", "yellow");
            }
            keyColumnCount = 0;
        }
    }

    /**
     * Set the button color to green showing it is the correct letter in the correct place
     * @param buttonId The ID of the button to change the color of
     */
    public void setButtonColorGreen(String buttonId){
        Button button = (Button) gridPane.lookup("#" + buttonId);
        if(button != null){
            button.setStyle("-fx-background-color: #538d4e;");
        } else {
            System.out.println("Button with ID: `" + buttonId + "` not found");
        }
    }

    /**
     * Set the button color to yellow showing it is in the word and not in the right place
     * @param buttonID The ID of the button to change the color of
     */
    public void setButtonColorYellow(String buttonID){
        Button button = (Button) gridPane.lookup("#" + buttonID);
        if(button != null){
            button.setStyle("-fx-background-color: #b59f3b;");
        } else {
            System.out.println("Button with ID: `" + buttonID + "` not found");
        }
    }

    /**
     * Set the button color to gray showing it is not in the word at all.
     * @param buttonID The ID of the button to change the color of
     */
    public void setButtonColorGrey(String buttonID){
        Button button = (Button) gridPane.lookup("#" + buttonID);
        if(button != null){
            button.setStyle("-fx-background-color: #3a3a3c;");
        } else {
            System.out.println("Button with ID: `" + buttonID + "` not found");
        }
    }

    /**
     * Removes colors from a button
     * @param buttonID The ID of the button to change the color of
     */
    public void removeButtonColor(String buttonID) {
        Button button = (Button) gridPane.lookup("#" + buttonID);
        if (button != null){
            button.setStyle("-fx-background-color: #818384;");
        } else {
            System.out.println("Button with ID: `" + buttonID + "` not found");
        }
    }

    /**
     * Sets the background of text field for each char to green for
     * the correct placement of the letter
     * @param labelID ID for text field lookup
     */
    public void setGreenChar(String labelID) {
        Label label = (Label) guessPane.lookup("#" + labelID);
        if (label != null) {
            label.setStyle("-fx-background-color: #538d4e");
        } else {
            System.out.println("Textfield ID "+ labelID +" not found");
        }
    }

    /**
     * Sets the background of text field for each char to yellow
     * for the incorrect placement of a correct letter
     * @param textfieldID ID for textfield lookup
     */
    public void setYellowChar(String textfieldID) {
        Label label = (Label) guessPane.lookup("#" + textfieldID);
        if (label != null) {
            label.setStyle("-fx-background-color: #b59f3b");
        } else {
            System.out.println("Textfield ID "+textfieldID+" not found");
        }

    }

    /**
     * Sets the background of text field for each char to gray
     * for the incorrect placement of an incorrect letter
     * @param textfieldID ID for textfield lookup
     */
    public void setGrayChar(String textfieldID){
        Label label = (Label) guessPane.lookup("#" + textfieldID);
        if(label != null){
            label.setStyle("-fx-background-color: #3a3a3c");
        } else {
            System.out.println("Textfield ID "+textfieldID+" not found");
        }

    }

    /**
     * Removes the color from a label
     * @param labelID the ID of the label to change
     */
    public void removeCharColor(String labelID) {
        Label label = (Label) guessPane.lookup("#" + labelID);
        if(label != null){
            label.setStyle("-fx-background-color: transparent");
        } else {
            System.out.println("Textfield ID "+ labelID +" not found");
        }
    }

    /**
     * A static method for storing the next toast message to show
     * color defaults to white if none is provided
     * @param message the message to show next
     */
    public static void prepareToastMessage(String message) {
        prepareToastMessage(message, "white");
    }

    /**
     * A static method for storing the next toast message to show
     * @param message the message to show next
     * @param color the color of the upcoming message
     */
    public static void prepareToastMessage(String message, String color) {
        nextMessage = message;
        nextColor = color;
        newMessage = true;
    }

    /**
     * Show a popup containing a message for the user
     * @param message The message to show
     */
    private void showToastMessage(String message) {
        showToastMessage(message, "white");
    }

    /**
     * Show a popup containing a message for the user
     * @param message The message to show
     * @param color The color of the toast text
     */
    private void showToastMessage(String message, String color) {
        newMessage = false;
        switch (color.toLowerCase()) {
            case "green":
                toastMessage.setStyle("-fx-text-fill: #538d4e;");
                break;
            case "yellow":
                toastMessage.setStyle("-fx-text-fill: #b59f3b;");
                break;
            case "red":
                toastMessage.setStyle("-fx-text-fill: red;");
                break;
            default:
                toastMessage.setStyle("-fx-text-fill: " + color + ";");
                break;
        }
        toastMessage.setText(message);
        System.out.println(message);
    }

    /**
     * Resets the toast message to an empty string
     */
    public void resetToastMessage() {
        toastMessage.setText("");
        toastMessage.setStyle("-fx-text-fill: white;");
    }

    /**
     * Reveals a letter when the user wants a hint
     */
    private void revealLetter(int index){
        //TODO: Would reveal a letter in the word
        // Part of user story for middle schooler wants a hint
    }

    /**
     * Generates a hint for the user (Revealing one letter)
     */
    private void generateHint(){
        //TODO: Would call revealLetter() method as a hint,
        // Part of user story for middle schooler wants a hint
    }

    /**
     * Shows the user what buttons they have access and permission to use
     */
    public void showPermittedActions(){
        //TODO: Update GUI to show buttons for different users?
    }
}