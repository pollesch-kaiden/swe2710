/**
 * Course: SWE 2710
 * Wordle Project
 * Team C
 */
package wordle.FXMLFiles;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * This class is the authentication system for the Wordle game.
 */
public class AuthenticationSystem {
    private static final String USER_FILE = "userdata/users.csv";

    /**
     * This method authenticates the user
     * @param username the username of the user
     * @param password the password of the user
     * @return the clearance level of the user
     * @throws IOException if the file cannot be read
     */
    public static int authenticate(String username, String password) throws IOException {
        try {
            List<String> lines = Files.readAllLines(Paths.get(USER_FILE));
            for (String line : lines) {
                String[] userData = line.split(",");
                if (userData[0].equals(username) && userData[1].equals(password)) {
                    // Return the clearance level of the user as an integer
                    return Integer.parseInt(userData[2]);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return -1;
    }
}
