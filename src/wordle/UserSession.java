/**
 * Course: SWE 2710
 * Wordle Project
 * Team C
 */

package wordle;


import java.io.*;

/**
 * Class to store the current user session
 */
public class UserSession {
    private static final String SESSION_FILE = "userdata/session.dat";
    private static UserSession instance;
    private String username;
    private int clearanceLevel;

    private UserSession() {
        // Private constructor to prevent instantiation
    }

    /**
     * Returns the singleton instance of the UserSession.
     * If the instance does not exist, it creates a new one.
     *
     * @return the singleton instance of UserSession
     */
    public static UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getClearanceLevel() {
        return clearanceLevel;
    }

    public void setClearanceLevel(int clearanceLevel) {
        this.clearanceLevel = clearanceLevel;
    }

    /**
     * Clears the current users session
     */
    public void clearSession() {
        username = null;
        clearanceLevel = 0;
        saveSession();
    }

    /**
     * Saves the current session to SESSION_FILE
     */
    public void saveSession() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SESSION_FILE))) {
            oos.writeObject(username);
            oos.writeInt(clearanceLevel);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads the current session from SESSION_FILE
     */
    public void loadSession() {
        File file = new File(SESSION_FILE);
        if (!file.exists()) {
            //If the session file does not exist, create a new one
            username = null;
            clearanceLevel = 0;
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SESSION_FILE))) {
            username = (String) ois.readObject();
            clearanceLevel = ois.readInt();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }


}
