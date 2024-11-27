package pl.polsl.lab.ms306698.reservatioapp.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.LinkedList;
import java.util.List;

import pl.polsl.lab.ms306698.reservatioapp.model.User;
import pl.polsl.lab.ms306698.reservatioapp.model.ReservatioModel;

/**
 * The ReservatioDataBaseController class manages the connection to the SQLite database 
 * and provides methods for interacting with the database, including creating tables, 
 * inserting users, and retrieving user and hotel information.
 * 
 * @author ms306698
 */
public class ReservatioDataBaseController {

    /** The JDBC driver for SQLite. */
    public static final String DRIVER = "org.sqlite.JDBC";

    /** The URL for connecting to the SQLite database. */
    public static final String DB_URL = "jdbc:sqlite:reservatioapp.db";

    private Connection conn;
    private Statement stat;

    /**
     * Constructs a ReservatioDataBaseController object and initializes the connection 
     * to the SQLite database.
     * 
     * @throws SQLException if the connection cannot be established.
     */
    public ReservatioDataBaseController() {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("JDBC driver not found.");
            e.printStackTrace();
        }

        try {
            conn = DriverManager.getConnection(DB_URL);
            stat = conn.createStatement();
        } catch (SQLException e) {
            System.err.println("Error opening database connection.");
            e.printStackTrace();
        }
    }

    /**
     * Creates the necessary tables in the database if they do not exist already.
     * 
     * @return true if the tables were successfully created or already exist, false otherwise.
     */
    public boolean createTables() {
        String createUsers = "CREATE TABLE IF NOT EXISTS users (id_user INTEGER PRIMARY KEY AUTOINCREMENT, username varchar(255), password varchar(255))";
        String createReservatioModels = "CREATE TABLE IF NOT EXISTS hotels (id_reservatio_model INTEGER PRIMARY KEY AUTOINCREMENT, hotel_name varchar(255), "
                + "street varchar(255), home_number varchar(255), apartment_number varchar(255), city varchar(255), country varchar(255), postal_code varchar(255))";

        try {
            stat.execute(createUsers);
            stat.execute(createReservatioModels);
        } catch (SQLException e) {
            System.err.println("Error creating tables.");
            e.printStackTrace();
            return false;
        }
        return true;
    }

    /**
     * Inserts a new user into the users table in the database.
     * 
     * @param username the username of the new user.
     * @param password the password of the new user.
     * @return true if the user was successfully inserted, false otherwise.
     */
    public boolean insertUser(String username, String password) {
        try {
            PreparedStatement prepStmt = conn.prepareStatement("INSERT INTO users VALUES (NULL, ?, ?);");
            prepStmt.setString(1, username);
            prepStmt.setString(2, password);
            prepStmt.execute();
        } catch (SQLException e) {
            System.err.println("Error inserting user.");
            e.printStackTrace();
            return false;
        }
        return true;
    }
    
    /**
     * Delets a user from the users table in the database.
     * 
     * @param username the username of the deleting user.
     * @return true if the user was successfully deleted, false otherwise.
     */
    public boolean deleteUser(String username) {
        try {
            PreparedStatement prepStmt = conn.prepareStatement("DELETE FROM users WHERE username = ?");
            prepStmt.setString(1, username);
            prepStmt.execute();
        } catch (SQLException e) {
            System.err.println("Error deleting user.");
            e.printStackTrace();
            return false;
        }
        return true;
    }

    /**
     * Retrieves all users from the users table in the database.
     * 
     * @return a list of User objects representing all users in the database.
     * @throws SQLException if an error occurs while accessing the database.
     */
    public List<User> selectUsers() throws SQLException {
        List<User> users = new LinkedList<>();
        ResultSet result = stat.executeQuery("SELECT * FROM users");
        String username, password;
        while (result.next()) {
            username = result.getString("username");
            password = result.getString("password");
            users.add(new User(username, password));
        }
        return users;
    }

    /**
     * Retrieves all hotels from the hotels table in the database.
     * 
     * @return a list of ReservatioModel objects representing all hotels in the database, or null if an error occurs.
     */
    public List<ReservatioModel> selectHotels() {
        List<ReservatioModel> hotels = new LinkedList<>();
        try {
            ResultSet result = stat.executeQuery("SELECT * FROM hotels");
            String hotelName, street, homeNumber, apartmentNumber, city, country, postalCode;
            while (result.next()) {
                hotelName = result.getString("hotel_name");
                street = result.getString("street");
                homeNumber = result.getString("home_number");
                apartmentNumber = result.getString("apartment_number");
                city = result.getString("city");
                country = result.getString("country");
                postalCode = result.getString("postal_code");
                hotels.add(new ReservatioModel(hotelName, street, homeNumber, apartmentNumber, city, country, postalCode));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
        return hotels;
    }

    /**
     * Closes the connection to the database.
     */
    public void closeConnection() {
        try {
            conn.close();
        } catch (SQLException e) {
            System.err.println("Error closing database connection.");
            e.printStackTrace();
        }
    }
}
