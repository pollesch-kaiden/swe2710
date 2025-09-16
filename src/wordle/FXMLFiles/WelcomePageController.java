/**
 * Course: SWE 2710
 * Wordle Project
 * Team C
 */
package wordle.FXMLFiles;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import wordle.Driver;
import wordle.UserSession;

import java.io.*;
import java.util.Objects;

/**
 * GUI Controller for the welcome page
 */
public class WelcomePageController extends Application {

    @FXML
    private VBox root;

    /**
     * Handles the sign-in button being clicked
     * @param actionEvent the event that triggered this method
     * @throws Exception if the page cannot be loaded
     */
    @FXML
    public void handleSignIn(ActionEvent actionEvent) throws Exception {
        loadPage("SignIn.fxml");
    }

    /**
     * Handles the sign-up button being clicked
     * @param actionEvent the event that triggered this method
     * @throws Exception if the page cannot be loaded
     */
    @FXML
    public void handleSignUp(ActionEvent actionEvent) throws Exception {
        loadPage("SignUp.fxml");
    }


    /**
     * Handles the guest button being clicked
     * @param actionEvent the event that triggered this method.
     * @throws Exception if the page cannot be loaded
     */
    @FXML
    //Not sure if we are going to be having a guest user, but implemented it just in case we do want it.
    public void handleGuest(ActionEvent actionEvent) throws Exception{
        // Get the current stage
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        // Call the start method of Driver
        new Driver().start(stage);
    }

    /**
     * Loads a new page
     * @param fxml the fxml file to load
     * @throws Exception if the page cannot be loaded
     */
    public void loadPage(String fxml) throws Exception {
        try {
            // Load the new page
            Parent page = FXMLLoader.load(getClass().getResource(fxml));
            Stage stage = (Stage) root.getScene().getWindow();
            Scene scene = new Scene(page);
            scene.getStylesheets().add(Objects.requireNonNull(getClass()
                    .getResource("wordleWelcomePage.css")).toExternalForm());
            stage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * A function for preparing a userdata folder and blank data files
     * This is needed to make a working JAR, as you cannot write to files inside a JAR.
     */
    private void prepareUserData() throws IOException {
        File userDataFolder = new File("./userdata");
        if (!userDataFolder.exists()) {
            userDataFolder.mkdir();
        }
        File userData = new File("./userdata/users.csv");
        if (!userData.exists()) {
            userData.createNewFile();
            try (PrintWriter writer = new PrintWriter(new FileWriter(userData, true))) {
                // Create default admin and tester profiles
                writer.println("admin" + "," + "admin" + ",1");
                writer.println("tester" + "," + " tester" + ",2");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        File sessionData = new File("./userdata/session.dat");
        if (!sessionData.exists()) {
            sessionData.createNewFile();
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(sessionData))) {
                oos.writeObject(null);
                oos.writeInt(0);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


    public void start(Stage stage) throws Exception {
        prepareUserData();
        UserSession session = UserSession.getInstance();
        session.loadSession();

        if (session.getUsername() != null) {
            // If the user is already signed in, redirect to the game page
            new Driver().start(stage);
        } else {
            //Loads the welcome page
            Parent root = FXMLLoader.load(Objects.requireNonNull(
                    getClass().getResource("WelcomePage.fxml")));
            root.getStylesheets().add(Objects.requireNonNull(getClass()
                    .getResource("wordleWelcomePage.css")).toExternalForm());
            Scene scene = new Scene(root);
            stage.setTitle("Wordle Game");
            stage.setScene(scene);
            stage.show();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
