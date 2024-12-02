package pl.polsl.lab.ms306698.reservatioapp.model;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import pl.polsl.lab.ms306698.reservatioapp.controller.ReservatioDataBaseController;

/**
 * The UserList class manages a list of users for the application.
 * It is responsible for loading user data from the database and providing access to user information.
 * This class implements the UserService interface.
 * 
 * @author ms306698
 * @version 1.0
 * 
 */
public class UserList implements UserService {

    /** A list containing User objects. */
    private List<User> userList = new ArrayList<>();
    
    private ReservatioDataBaseController dbController = new ReservatioDataBaseController();
    
    /**
     * Constructs a UserList object and initializes the user list
     * by reading user data from the database.
     *
     * @throws SQLException if the database cannot be accessed or an error occurs during data retrieval.
     */
    public UserList() throws SQLException {
        setUserList();
    }
    
    public UserList(List<User> pUserList){
        userList = pUserList;
    }

    /**
     * Sets the user list by retrieving user data from the database.
     *
     * @throws SQLException if the database cannot be accessed or an error occurs during data retrieval.
     */
    private void setUserList() throws SQLException {
        userList = dbController.selectUsers();
    }

    /**
     * Adds a User object to the user list.
     *
     * @param pUser the User object to be added.
     */
    public void addToUserList(User pUser) {
        userList.add(pUser);
        dbController.insertUser(pUser.username(), pUser.password());
    }

    /**
     * Removes a User object from the user list.
     *
     * @param pUser the User object to be removed.
     */
    public void removeUserFromList(User pUser) {
        userList.remove(pUser);
        dbController.deleteUser(pUser.username());
    }

    /**
     * Finds a user by their username.
     *
     * @param username the username of the user to be searched.
     * @return an Optional containing the user if found, or an empty Optional if not found.
     */
    @Override
    public Optional<User> findUserByUsername(String username) {
        return userList.stream()
                       .filter(user -> user.username().equals(username))
                       .findFirst();
    }

    /**
     * Validates a user's credentials by comparing the username and password.
     *
     * @param username the username of the user.
     * @param password the password of the user.
     * @return true if the username and password match a user in the list, false otherwise.
     */
    @Override
    public boolean validateUser(String username, String password) {
        return findUserByUsername(username)
                .map(user -> user.password().equals(password))
                .orElse(false);
    }

    /**
     * Retrieves the list of users.
     *
     * @return a list of User objects.
     */
    public List<User> getUserList() {
        return this.userList;
    }
}
