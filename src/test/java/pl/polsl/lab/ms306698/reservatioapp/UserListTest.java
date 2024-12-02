package pl.polsl.lab.ms306698.reservatioapp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import pl.polsl.lab.ms306698.reservatioapp.controller.ReservatioDataBaseController;
import pl.polsl.lab.ms306698.reservatioapp.model.User;
import pl.polsl.lab.ms306698.reservatioapp.model.UserList;

/**
 * Test class for the {@link UserList} class.
 * This class contains tests for methods in the {@link UserList} class,
 * including adding and removing users, validating users, and retrieving user lists.
 * It uses {@link ReservatioDataBaseController} mock to simulate database interactions.
 * 
 * @author ms306698
 * @version 1.0
 */
class UserListTest {

    private UserList userList;  // Instance of UserList to be tested
    private ReservatioDataBaseController dbController;  // Mocked database controller

    /**
     * Setup method executed before each test.
     * Initializes the mock database controller and sets up the user list.
     * 
     * @throws SQLException if there is an error during database interaction
     */
    @BeforeEach
    void setUp() throws SQLException {
        dbController = mock(ReservatioDataBaseController.class);  // Mock the database controller

        // Mock user data to simulate the database return
        List<User> mockUsers = new ArrayList<>();
        mockUsers.add(new User("testUser1", "password1"));
        mockUsers.add(new User("testUser2", "password2"));

        // Define behavior of mock database controller to return mock users
        when(dbController.selectUsers()).thenReturn(mockUsers);

        // Create the user list with the mock data
        userList = new UserList(mockUsers);
    }

    /**
     * Tests the functionality of adding a new user to the user list.
     * Verifies that the user is added successfully.
     */
    @Test
    void testAddToUserList() {
        User newUser = new User("newUser", "newPassword");
        userList.addToUserList(newUser);

        // Assert that the new user is added to the list
        assertTrue(userList.getUserList().contains(newUser), "Użytkownik powinien zostać dodany do listy.");
    }

    /**
     * Tests the functionality of removing a user from the user list.
     * Verifies that the user is removed successfully.
     */
    @Test
    void testRemoveUserFromList() {
        User existingUser = new User("testUser1", "password1");
        userList.removeUserFromList(existingUser);

        // Assert that the user is removed from the list
        assertFalse(userList.getUserList().contains(existingUser), "Użytkownik powinien zostać usunięty z listy.");
    }

    /**
     * Parameterized test for validating a user's credentials.
     * Verifies that the validation works correctly for different username-password pairs.
     * 
     * @param username the username to validate
     * @param password the password to validate
     * @param expectedResult the expected result of the validation
     */
    @ParameterizedTest
    @CsvSource({
        "testUser1, password1, true",  // Correct username and password
        "testUser1, wrongPassword, false",  // Correct username, wrong password
        "nonExistentUser, anyPassword, false"  // Non-existent user
    })
    void testValidateUser(String username, String password, boolean expectedResult) {
        boolean result = userList.validateUser(username, password);

        // Assert that the result matches the expected validation outcome
        assertEquals(expectedResult, result, "Wynik weryfikacji powinien być zgodny z oczekiwaniem.");
    }

    /**
     * Tests the functionality of finding a user by their username.
     * Verifies that the user is found when they exist.
     */
    @Test
    void testFindUserByUsername_UserExists() {
        Optional<User> user = userList.findUserByUsername("testUser1");

        // Assert that the user is found and the username matches
        assertTrue(user.isPresent(), "Użytkownik powinien zostać znaleziony.");
        assertEquals("testUser1", user.get().username(), "Nazwa użytkownika powinna się zgadzać.");
    }

    /**
     * Tests the functionality of finding a user by their username.
     * Verifies that no user is found if the username does not exist.
     */
    @Test
    void testFindUserByUsername_UserDoesNotExist() {
        Optional<User> user = userList.findUserByUsername("nonExistentUser");

        // Assert that no user is found
        assertFalse(user.isPresent(), "Użytkownik nie powinien zostać znaleziony.");
    }

    /**
     * Tests the functionality of retrieving the list of users.
     * Verifies that the list contains the correct number of users.
     */
    @Test
    void testGetUserList() {
        List<User> users = userList.getUserList();

        // Assert that the list has the correct number of users
        assertEquals(2, users.size(), "Rozmiar listy użytkowników powinien się zgadzać.");
    }
}
