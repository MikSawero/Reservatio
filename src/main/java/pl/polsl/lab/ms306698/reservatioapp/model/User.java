package pl.polsl.lab.ms306698.reservatioapp.model;

/**
 * Represents a user in the Reservatio application with a login and password.
 * <p>
 * This class encapsulates the user data, providing methods to access
 * the login credentials while ensuring encapsulation.
 * </p>
 * 
 * @author ms306698
 * @version 1.0
 * 
 * @param username the username of the user
 * @param password the password of the user
 */
public record User(String username, String password) {}