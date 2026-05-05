package org.apidemo.testcases;

import com.microsoft.playwright.APIResponse;
import org.apidemo.base.ApiBaseTest;
import org.apidemo.constants.Endpoints;
import org.apidemo.models.Request.LoginRequest;
import org.apidemo.models.Response.ErrorResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashSet;

public class NegativeUserTest extends ApiBaseTest {
    @Test(priority=1)
    public void testGetNonExistentUser() {
        APIResponse apiResponse = apiClient.get(Endpoints.resolve(Endpoints.USER_BY_ID,"id", "999"));

        apiClient.logResponse(apiResponse);

        Assert.assertEquals(apiResponse.status(), 404, "Expected 404 Not Found");

        Assert.assertTrue(apiResponse.text().equals("{}") || apiResponse.text().isEmpty(), "Expected empty body for 404");

        System.out.println("✅ 404 confirmed for non-existent user");
    }

    @Test(priority=2)
    public void testLoginMissingPassword() {
        LoginRequest loginRequest = new LoginRequest("peter@klaven.com", null);

        APIResponse apiResponse = apiClient.post(Endpoints.LOGIN, loginRequest);
        apiClient.logResponse(apiResponse);

        Assert.assertEquals(apiResponse.status(), 400, "Expected 400 Bad Request");

        ErrorResponse errorResponse = apiClient.parse(apiResponse, ErrorResponse.class);

        Assert.assertNotNull(errorResponse.error, "Error message should not be null");
        Assert.assertFalse(errorResponse.error.isEmpty(), "Error message should not be empty");

        System.out.println("✅ 400 confirmed — Error: " + errorResponse.error);
    }

    @Test(priority=3)
    public void testLoginMissingEmailAndPassword() {
        LoginRequest loginRequest = new LoginRequest(null, null);

        APIResponse apiResponse = apiClient.post(Endpoints.LOGIN, loginRequest);

        apiClient.logResponse(apiResponse);

        Assert.assertEquals(apiResponse.status(), 400, "Expected 400 Bad Request");

        ErrorResponse errorResponse = apiClient.parse(apiResponse, ErrorResponse.class);
        Assert.assertNotNull(errorResponse.error, "Error message should not be null");

        System.out.println("✅ 400 confirmed — Error: " + errorResponse.error);
    }
}
