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
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * This class is the controller for the sign-in page
 */
public class SignUpController {
    private static final String USER_DATA_FILE = "userdata/users.csv";

    @FXML
    private TextField newUsername;
    @FXML
    private PasswordField newPassword;
    @FXML
    private Label messageLabel;

    /**
     * This method is called when the user clicks the sign-in button
     */
    @FXML
    public void handleSignUp() {
        String username = newUsername.getText();
        String password = newPassword.getText();
        if (username.isEmpty()) {
            setText("Registration Failed.\n" +
                    "Please fill out enter text for the username.", "yellow");
            return;
        } else if (password.isEmpty()) {
            setText("Registration Failed.\n" +
                    "Please fill out enter text for the password.", "yellow");
            return;
        }


        if (registerNewUser(username, password)) {
            setText("Registration Successful.\n" +
                    "Welcome, " + username + "!", "green");
            redirectToSignIn();
        }
    }

    private boolean registerNewUser(String username, String password) {
        if (!sanitizeStringForCSV(username) || !sanitizeStringForCSV(password)) {
            setText("Registration Failed.\n" +
                    "Invalid characters in username or password. \n" +
                    "Cannot contain special characters like commas, quotes, or control characters", "red");
            return false;
        }

        try {
            List<String> lines = Files.readAllLines(Path.of(USER_DATA_FILE));
            for (String line : lines) {
                String[] userData = line.split(",");
                if (userData[0].equals(username)) {
                    setText("Registration Failed.\n" +
                            "Username already exists.", "red");
                    return false; //The Username already exists
                }
            }
            try (PrintWriter writer = new PrintWriter(new FileWriter(USER_DATA_FILE, true))) {
                //Assigning default user to player with permission level 5
                writer.println(username + "," + password + ",5");
            }
            return true;
        } catch (IOException e) {
            setText("Registration Failed.\n" +
                    "An error occurred.", "red");
            e.printStackTrace();
            return false;
        }
    }

    private boolean sanitizeStringForCSV(String input) {
        return !input.contains(",")
                && !input.contains("\"")
                && !input.contains("\n")
                && !input.contains("\r")
                && !input.contains("\t")
                && !input.contains("\0")
                && !input.contains("\b")
                && !input.contains("\f")
                && !input.contains("\\")
                && !input.contains(";")
                && !input.contains("|");
    }

    /**
     * Handles the back button being clicked
     *
     * @param actionEvent the event that triggered this method
     */
    public void handleBackToLastPage(ActionEvent actionEvent) {
        redirectToWelcome();
    }

    /**
     * Redirects the user to wordle game page
     */
    private void redirectToSignIn() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("SignIn.fxml"));
            Parent page = loader.load();
            Stage stage = (Stage) newUsername.getScene().getWindow();
            stage.setScene(new Scene(page));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Redirects the user to the welcome page
     */
    private void redirectToWelcome() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("WelcomePage.fxml"));
            Parent page = loader.load();
            Stage stage = (Stage) newUsername.getScene().getWindow();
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

