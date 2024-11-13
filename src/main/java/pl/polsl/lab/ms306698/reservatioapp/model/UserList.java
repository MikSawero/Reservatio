package pl.polsl.lab.ms306698.reservatioapp.model;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import pl.polsl.lab.ms306698.reservatioapp.exceptions.FileNotFoundException;

/**
 * The UserList class manages a list of users for the application.
 * It is responsible for loading user data from a specified file,
 * scanning for user entries, and providing access to user information.
 * 
 * <p>
 * This class maintains a static list of User objects, which can be 
 * manipulated through various methods.
 * </p>
 * 
 * @author ms306698
 */
public class UserList {
    /** A static list containing User objects. */
    public static List<User> userList = new ArrayList<>();
    
    /**
     * Constructs a UserList object and initializes the user list
     * by reading user data from the specified file.
     *
     * @param filename the name of the file from which to read user data.
     * @throws FileNotFoundException if the specified file cannot be found.
     */
    public UserList(String filename) throws FileNotFoundException {
        setUserList(filename);
    }

    /**
     * Sets the user list by reading user data from the specified file.
     *
     * @param filename the name of the file containing user data.
     * @throws FileNotFoundException if the specified file cannot be found.
     */
    private void setUserList(String filename) throws FileNotFoundException {
        try {
            FileReader file_reader = new FileReader(filename);
            scanForUsers(file_reader);
        } catch (java.io.FileNotFoundException ex) {
            throw new FileNotFoundException();
        }
    }

    /**
     * Scans the provided FileReader for user entries and processes each user.
     *
     * @param reader the FileReader from which to read user data.
     */
    private void scanForUsers(FileReader reader) {
        Scanner input = new Scanner(reader);
        while (input.hasNextLine()) {
            scanUser(input);
        }
        input.close(); // Close the scanner to free resources
    }

    /**
     * Scans a single line of user data and adds the corresponding User
     * object to the user list.
     *
     * @param input the Scanner used to read user data.
     */
    private void scanUser(Scanner input) {
        String data = input.nextLine();
        String[] result = data.split("\\, ");
        String userLogin = result[0];
        String userPassword = result[1];
          
        User user = new User(userLogin, userPassword);
        this.addToUserList(user);        
    }
    
    /**
     * Adds a User object to the user list.
     *
     * @param pUser the User object to be added.
     */
    public void addToUserList(User pUser) {
        userList.add(pUser);
    }

    /**
     * Removes a User object from the user list.
     *
     * @param pUser the User object to be removed.
     */
    private void removeUserFromList(User pUser) {
        userList.remove(pUser);
    }

    /**
     * Retrieves a User object based on the provided login.
     *
     * @param pLogin the login of the user to be retrieved.
     * @return the User object if found, or null if not found.
     */
    public User getUser(String pLogin) {
        for (User u : userList) {
            if (u.userLogin().equals(pLogin)) {
                return u;
            }
        }
        return null;
    }
    public List<User> getUserList(){
        return this.userList;
    }
}
