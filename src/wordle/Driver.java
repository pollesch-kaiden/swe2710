/**
 * Course: SWE2710
 * Fall 2024
 * Wordle Project
 */
package wordle;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

/**
 * The driver class that holds methods to launch the application
 * @author millers, polleschk, maddens
 */
public class Driver extends Application {
    private static final int DEFAULT_WORD_LENGTH = 5;
    private GameData gameData;
    private GameState gameState;

    /**
     * Initializes important game variables
     */
    public Driver() {
        try {
            gameData = new GameData(DEFAULT_WORD_LENGTH);
            gameState = new GameState();
        } catch (IOException e) {
            Controller.prepareToastMessage("The default word list could not be loaded", "red");
        }
    }

    private boolean createAdmin(){
        return false;
    }

    /**
     * Creates a new user with the specified permission level
     * @param userPermission the permission level of the new user
     * @return if the user was created successfully, false otherwise
     */
    public boolean createNewUser(int userPermission){
        return false;
    }

    private boolean createPlayer(){
        return false;
    }

    private boolean createTester(){
        return false;
    }

    public GameData getGameData() {
        return gameData;
    }

    public GameState getGameState() {
        return gameState;
    }

    /**
     * Resets the current gameState. Used for resetting the game.
     */
    public void resetGameState() {
        gameState = new GameState();
    }


    /**
     * The main method to launch the Wordle Application
     * @param args command line arguments
     */
    public static void main(String[] args){
        launch(args);
    }

    /**
     * Start method for Wordle GUI application
     * @param stage stage for setting Scene to display GUI
     */
    @Override
    public void start(Stage stage){
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("WordleGUI.fxml"));
        try {
            Parent root = loader.load();
            Scene scene = new Scene(root);

            scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
                Controller controller = loader.getController();
                controller.resetToastMessage();
                if (event.getCode() == KeyCode.ENTER) {
                    controller.handleEnterKeyPress(event);
                    event.consume();
                } else if (event.getCode() == KeyCode.BACK_SPACE) {
                    controller.handleBackspaceKeyPress(event);
                    event.consume();
                } else {
                    controller.handleKeyPress(event);
                    event.consume();
                }
            });

            stage.setScene(scene);
            stage.show();
        } catch(IOException error) {
            System.out.println("Error: " + error);
            error.printStackTrace();
        }
    }
}