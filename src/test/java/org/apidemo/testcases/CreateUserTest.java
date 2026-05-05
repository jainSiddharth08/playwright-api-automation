package org.apidemo.testcases;

import com.microsoft.playwright.APIResponse;
import org.apidemo.base.ApiBaseTest;
import org.apidemo.constants.Endpoints;
import org.apidemo.models.Request.CreateUserRequest;
import org.apidemo.models.Response.CreateUserResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateUserTest extends ApiBaseTest {

    @Test
    public void testCreateUser() {
        // 1. Build request body
        CreateUserRequest requestBody = new CreateUserRequest("John Doe", "QA Engineer");

        // 2. POST using generic client — no hardcoded URL
        APIResponse response = apiClient.post(Endpoints.USERS, requestBody);
        apiClient.logResponse(response);

        // 3. Assert status
        Assert.assertEquals(response.status(), 201, "Expected 201 Created");

        // 4. Parse using generic method
        CreateUserResponse createdUser = apiClient.parse(response, CreateUserResponse.class);

        // 5. Assertions
        Assert.assertEquals(createdUser.name, "John Doe");
        Assert.assertEquals(createdUser.job, "QA Engineer");
        Assert.assertNotNull(createdUser.id, "ID should not be null");
        Assert.assertFalse(createdUser.createdAt.isEmpty(), "createdAt should not be empty");
    }
}