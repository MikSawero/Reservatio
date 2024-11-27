package pl.polsl.lab.ms306698.reservatioapp;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import pl.polsl.lab.ms306698.reservatioapp.model.User;
import pl.polsl.lab.ms306698.reservatioapp.model.UserList;

/**
 *
 * @author ms306698
 */
public class UserListTest {
    
    private UserList userList;
    
    @BeforeEach
    public void setUp(){
        List<User> testUserList = new ArrayList<User>();
        testUserList.add(new User("Abc", "123"));
        testUserList.add(new User("Def", "456"));
        testUserList.add(new User("Ghi", "789"));            
        userList = new UserList(testUserList);
    }
    
    @Test
    public void testDelete(){
        try {
            User testUser = new User("Abc", "123");
            userList.removeUserFromList(testUser);
            assertEquals(userList.getUserList().size(), 2, 0.01, "There should be 2 Users");
        } catch(Exception e) {
            fail("Deleting user from list fails");
        }
    }
    
    @Test
    public void testUserListConstructorWithValidData(){
        try {
            List<User> testList = new ArrayList<User>();
            testList.add(new User("ABC", "123"));
            UserList testUserList = new UserList(testList);
            assertEquals(testUserList.getUserList().size(), 1, 0.01, "There should be 1 User");
        } catch(Exception e) {
            fail("Constructing User List with Valid Data fails");
        }
    }
    
    @Test
    public void testAddToUserList(){
        try {
            userList.addToUserList(new User("ABCD", "12345"));
            assertEquals(userList.getUserList().size(), 4, 0.01, "There should be 3 Users");
        } catch(Exception e) {
            fail("Constructing User List without Valid Data fails");
        }
    }
    
    @Test
    public void testFindUserByValidUsername(){
        userList.addToUserList(new User("ABCD", "12345"));
        Optional<User> foundUser = userList.findUserByUsername("ABCD");
        assertTrue(foundUser.isPresent(), "User should be found");
    }
    
    @Test
    public void testFindUserByInvalidUsername(){
        Optional<User> foundUser = userList.findUserByUsername("fdagewbrwew");
        assertFalse(foundUser.isPresent(), "User shouldn`t be found");
    }
    
    @Test
    public void testValidateUserWithValidCredentials() {
        String username = "Abc";
        String password = "123";

        boolean isValid = userList.validateUser(username, password);

        assertTrue(isValid, "Valid credentials should return true");
    }

    @Test
    public void testValidateUserWithInvalidPassword() {
        String username = "Abc";
        String password = "htu931";

        boolean isValid = userList.validateUser(username, password);

        assertFalse(isValid, "Invalid password should return false");
    }

    @Test
    public void testValidateUserWithNonexistentUser() {
        String username = "nonexistent";
        String password = "123";

        boolean isValid = userList.validateUser(username, password);

        assertFalse(isValid, "Nonexistent user should return false");
    }
}
