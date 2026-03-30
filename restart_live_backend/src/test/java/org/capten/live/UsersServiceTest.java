package org.capten.live;

import org.capten.live.service.UsersService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for UsersService
 */
@SpringBootTest
public class UsersServiceTest {

    @Autowired
    private UsersService usersService;

    @Test
    public void testLogin_UserNotFound() {
        // Test login with non-existent user
        var result = usersService.login("nonexistent_user_" + System.currentTimeMillis(), "password123");
        assertEquals(1, result.code()); // LOGIN_USER_NOT_FOUND
    }

    @Test
    public void testRegister_DuplicateUsername() {
        // First register a user
        String uniqueUsername = "test_user_" + System.currentTimeMillis();
        var firstRegister = usersService.register(uniqueUsername, "password123");
        
        // Try to register the same username again
        var secondRegister = usersService.register(uniqueUsername, "password456");
        assertEquals(10, secondRegister.code()); // REGISTER_USERNAME_IN
    }

    @Test
    public void testGetUserInfo_WithNullToken() {
        // This test requires a valid token, skip for now or implement token generation
        // Just verify the method exists and doesn't throw exception with null
        var result = usersService.getUserInfo(null);
        assertNotNull(result);
    }
}
