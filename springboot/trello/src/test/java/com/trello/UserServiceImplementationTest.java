package com0.trello;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.csci3130.trellobackend.user.model.UserModel;
import com.csci3130.trellobackend.user.repository.UserRepository;
import com.csci3130.trellobackend.user.service.Implementation.UserServiceImplementation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

public class UserServiceImplementationTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImplementation userService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testSignUpUser() {
        // Arrange
        UserModel userModel = new UserModel();
        userModel.setEmail("test@example.com");

        // Mock the behavior of the userRepository.save() method
        when(userRepository.save(any(UserModel.class))).thenReturn(userModel);
        assertDoesNotThrow(() -> {
            UserModel result = userService.signUpUser(userModel);
            assertEquals(userModel, result);
        });
    }

    @Test
    public void testGetAllUsers() {
        // Arrange
        UserModel user1 = new UserModel();
        UserModel user2 = new UserModel();
        List<UserModel> users = new ArrayList<>();
        users.add(user1);
        users.add(user2);

        // Mock the behavior of the userRepository.findAll() method
        when(userRepository.findAll()).thenReturn(users);

        // Act
        List<UserModel> result = userService.getAllUsers();

        // Assert
        assertEquals(2, result.size());
        assertTrue(result.contains(user1));
        assertTrue(result.contains(user2));
    }

    @Test
    public void testFindPasswordByEmail_ValidEmail() {
        // Arrange
        String email = "test@example.com";
        UserModel userModel = new UserModel();
        userModel.setEmail(email);
        userModel.setPassword("password");

        // Mock the behavior of the userRepository.findByEmail() method
        when(userRepository.findByEmail(email)).thenReturn(userModel);

        // Act
        String result = userService.findPasswordByEmail(email);

        // Assert
        assertEquals(userModel.getPassword(), result);
    }

    @Test
    public void testFindPasswordByEmail_InvalidEmail() {
        // Arrange
        String email = "nonexistent@example.com";

        // Mock the behavior of the userRepository.findByEmail() method to return null
        when(userRepository.findByEmail(email)).thenReturn(null);

        // Act
        String result = userService.findPasswordByEmail(email);

        // Assert
        assertNull(result);
    }

    @Test
    public void testFindSafequestionByEmail_ValidEmail() {
        // Arrange
        String email = "test@example.com";
        UserModel userModel = new UserModel();
        userModel.setEmail(email);
        userModel.setSafequestion("What is your favorite color?");

        // Mock the behavior of the userRepository.findByEmail() method
        when(userRepository.findByEmail(email)).thenReturn(userModel);

        // Act
        String result = userService.findSafequestionByEmail(email);

        // Assert
        assertEquals(userModel.getSafequestion(), result);
    }

    @Test
    public void testFindSafequestionByEmail_InvalidEmail() {
        // Arrange
        String email = "nonexistent@example.com";

        // Mock the behavior of the userRepository.findByEmail() method to return null
        when(userRepository.findByEmail(email)).thenReturn(null);

        // Act
        String result = userService.findSafequestionByEmail(email);

        // Assert
        assertNull(result);
    }

    @Test
    public void testAuthenticateUser_ValidCredentials() {
        // Arrange
        String email = "test@example.com";
        String password = "password";
        UserModel user = new UserModel();
        user.setEmail(email);
        user.setPassword(password);

        // Mock the behavior of the userRepository.findByEmail() method
        when(userRepository.findByEmail(email)).thenReturn(user);

        // Act
        UserModel result = userService.authenticateUser(email, password);

        // Assert
        assertEquals(user, result);
    }

    @Test
    public void testAuthenticateUser_InvalidEmail() {
        // Arrange
        String email = "nonexistent@example.com";
        String password = "password";

        // Mock the behavior of the userRepository.findByEmail() method to return null
        when(userRepository.findByEmail(email)).thenReturn(null);

        // Act
        UserModel result = userService.authenticateUser(email, password);

        // Assert
        assertNull(result);
    }

    @Test
    public void testAuthenticateUser_InvalidPassword() {
        // Arrange
        String email = "test@example.com";
        String password = "wrongpassword";
        UserModel user = new UserModel();
        user.setEmail(email);
        user.setPassword("password");

        // Mock the behavior of the userRepository.findByEmail() method
        when(userRepository.findByEmail(email)).thenReturn(user);

        // Act
        UserModel result = userService.authenticateUser(email, password);

        // Assert
        assertNull(result);
    }

    @Test
    public void testForgotPassword_ValidAnswer() {
        // Arrange
        String email = "test@example.com";
        String answer = "blue";
        String newPass = "newpassword";

        UserModel user = new UserModel();
        user.setEmail(email);
        user.setSafequestion("What is your favorite color?");
        user.setPassword("oldpassword");

        // Mock the behavior of the userRepository.findByEmail() method
        when(userRepository.findByEmail(email)).thenReturn(user);

        // Act
        boolean result = userService.forgotPassword(email, answer, newPass);

        // Assert
        assertTrue(result);
        assertEquals(newPass, user.getPassword());
    }

    @Test
    public void testForgotPassword_InvalidAnswer() {
        // Arrange
        String email = "test@example.com";
        String answer = "wronganswer";
        String newPass = "newpassword";

        UserModel user = new UserModel();
        user.setEmail(email);
        user.setSafequestion("What is your favorite color?");
        user.setPassword("oldpassword");

        // Mock the behavior of the userRepository.findByEmail() method
        when(userRepository.findByEmail(email)).thenReturn(user);

        // Act
        boolean result = userService.forgotPassword(email, answer, newPass);

        // Assert
        assertFalse(result);
        assertNotEquals(newPass, user.getPassword());
    }
}
