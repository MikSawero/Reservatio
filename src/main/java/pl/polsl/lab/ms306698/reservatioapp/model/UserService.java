package pl.polsl.lab.ms306698.reservatioapp.model;

import java.util.Optional;

/**
 * Interface for user service in the Reservatio application.
 * Provides methods to find users by username and validate user credentials.
 * 
 * <p>
 * This interface defines the necessary methods for managing user data, including
 * searching for a user by their username and validating user credentials.
 * </p>
 * 
 * @author ms306698
 */
public interface UserService {

    /**
     * Finds a user by their username.
     * 
     * @param username the username of the user to be searched
     * @return an Optional containing the user if found, otherwise an empty Optional
     */
    Optional<User> findUserByUsername(String username);

    /**
     * Validates a user's credentials.
     * 
     * @param username the username of the user
     * @param password the password of the user
     * @return true if the credentials are valid, false otherwise
     */
    boolean validateUser(String username, String password);
}
