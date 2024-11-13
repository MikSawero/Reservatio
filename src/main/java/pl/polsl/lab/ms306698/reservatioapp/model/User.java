package pl.polsl.lab.ms306698.reservatioapp.model;

/**
 * Represents a user in the Reservatio application with a login and password.
 * <p>
 * This class encapsulates the user data, providing methods to access
 * the login credentials while ensuring encapsulation.
 * </p>
 * 
 * @author ms306698
 */
public record User(String userLogin, String userPassword){};