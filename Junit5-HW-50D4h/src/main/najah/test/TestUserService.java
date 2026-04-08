package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import main.najah.code.UserService;

@DisplayName("User Service Tests")
@Execution(ExecutionMode.CONCURRENT)
public class TestUserService {

    UserService service;

    @BeforeEach
    void setUp() {
        service = new UserService();
    }

    @Test
    @DisplayName("Validate correct email format")
    void testValidEmail() {
        assertTrue(service.isValidEmail("admin@test.com"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"admintest.com", "admin@testcom", "admin.com"})
    @DisplayName("Reject invalid email formats")
    void testInvalidEmails(String email) {
        assertFalse(service.isValidEmail(email));
    }

    @Test
    @DisplayName("Reject null email")
    void testNullEmail() {
        assertFalse(service.isValidEmail(null));
    }

    @Test
    @DisplayName("Authenticate valid admin credentials")
    void testAuthenticateValid() {
        assertTrue(service.authenticate("admin", "1234"));
    }

    @Test
    @DisplayName("Reject wrong username")
    void testAuthenticateWrongUsername() {
        assertFalse(service.authenticate("user", "1234"));
    }

    @Test
    @DisplayName("Reject wrong password")
    void testAuthenticateWrongPassword() {
        assertFalse(service.authenticate("admin", "0000"));
    }

    @Test
    @Timeout(1)
    @DisplayName("Authentication should finish within one second")
    void testAuthenticationTimeout() {
        assertTrue(service.authenticate("admin", "1234"));
    }
}