/**
 * Course: SWE 2710
 * Wordle Project
 * Team C
 */
package wordle.FXMLFiles;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import wordle.Driver;
import wordle.UserSession;

import java.io.IOException;

/**
 * This class is the controller for the sign-in page
 */
public class SignInController {
    private static final int GUEST = 10;
    private static final int PLAYER = 5;
    private static final int TESTER = 2;
    private static final int ADMIN = 1;
    @FXML
    private VBox root;
    @FXML
    private TextField username;
    @FXML
    private TextField password;
    @FXML
    private Label messageLabel;


    /**
     * This method is called when the user clicks the sign-in button
     * @throws Exception if the sign-in fails
     */
    public void handleSignIn() throws Exception {
        String username = this.username.getText();
        String password = this.password.getText();
        if (username.isEmpty()) {
            setText("Sign-In Failed.\n" +
                    "Please fill out enter text for the username.", "yellow");
            return;
        } else if (password.isEmpty()) {
            setText("Sign-In Failed.\n" +
                    "Please fill out enter text for the password.", "yellow");
            return;
        }

        int clearanceLevel = AuthenticationSystem.authenticate(username, password);

        switch (clearanceLevel) {
            case GUEST:
                setText("Sign-in Successful. Welcome, Guest!", "green");
                setUserSession(username, clearanceLevel);
                redirectToGame();
                break;
            case PLAYER:
                setText("Sign-in Successful. Welcome, Player:" + username + "!", "green");
                setUserSession(username, clearanceLevel);
                redirectToGame();
                break;
            case TESTER:
                setText("Sign-in Successful. Welcome, Tester!", "green");
                setUserSession(username, clearanceLevel);
                redirectToGame();
                break;
            case ADMIN:
                setText("Sign-in Successful. Welcome, Admin!", "green");
                setUserSession(username, clearanceLevel);
                redirectToGame();
                break;
            default:
                setText("Sign-in Failed. Username or password is incorrect.", "red");
                break;
        }
    }

    private void setUserSession(String username, int clearanceLevel) {
        UserSession session = UserSession.getInstance();
        session.setUsername(username);
        session.setClearanceLevel(clearanceLevel);
        session.saveSession();
    }


    /**
     * Redirects the user to wordle game page
     */
    private void redirectToGame() {
        try {
            // Get the current stage
            Stage stage = (Stage) username.getScene().getWindow();
            // Call the start method of Driver
            new Driver().start(stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Handles the back button being clicked
     * @param actionEvent the event that triggered this method
     */
    public void handleBackToLastPage(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("WelcomePage.fxml"));
            Parent page = loader.load();
            Stage stage = (Stage) username.getScene().getWindow();
            stage.setScene(new Scene(page));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void setText(String message, String color) {
        switch (color) {
            case "red":
                messageLabel.setStyle("-fx-text-fill: red;");
                break;
            case "green":
                messageLabel.setStyle("-fx-text-fill: #538d4e;");
                break;
            case "yellow":
                messageLabel.setStyle("-fx-text-fill: #b59f3b;");
                break;
            default:
                messageLabel.setStyle("-fx-text-fill: " + color + ";");
                break;
        }
        messageLabel.setText(message);
    }
}
