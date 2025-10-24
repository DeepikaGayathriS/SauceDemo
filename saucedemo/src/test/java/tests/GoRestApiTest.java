package tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;
import api.GoRestApi;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class GoRestApiTest {

    static int createdUserId;

    @Test
    @Order(1)
    @DisplayName("Create a new user")
    public void testCreateUser() {
        Response response = GoRestApi.createUser("John Doe", "john.doe" + System.currentTimeMillis() + "@test.com", "male", "active");
        assertEquals(201, response.getStatusCode());

        createdUserId = response.jsonPath().getInt("id");
        assertTrue(createdUserId > 0);
    }

    @Test
    @Order(2)
    @DisplayName("Get user details")
    public void testGetUserDetails() {
        assertTrue(createdUserId > 0, "User must be created first");

        Response response = GoRestApi.getUser(createdUserId);
        assertEquals(200, response.getStatusCode());
        assertEquals(createdUserId, response.jsonPath().getInt("id"));
    }

    @Test
    @Order(3)
    @DisplayName("Update user details")
    public void testUpdateUserDetails() {
        assertTrue(createdUserId > 0, "User must be created first");

        Response response = GoRestApi.updateUser(createdUserId, "John Updated", "inactive");
        assertEquals(200, response.getStatusCode());

        assertEquals("John Updated", response.jsonPath().getString("name"));
        assertEquals("inactive", response.jsonPath().getString("status"));
    }
}