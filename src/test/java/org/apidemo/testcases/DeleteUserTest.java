package org.apidemo.testcases;

import com.microsoft.playwright.APIResponse;
import org.apidemo.base.ApiBaseTest;
import org.apidemo.constants.Endpoints;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DeleteUserTest extends ApiBaseTest {
    @Test
    public void testDeleteUser() {
        APIResponse response = apiClient.delete(Endpoints.resolve(Endpoints.USER_BY_ID, "id", "2"));

        apiClient.logResponse(response);

        Assert.assertEquals(response.status(), 204, "Expected 204 no content");

        Assert.assertTrue(response.text().isEmpty(), "Expected deleted user");

        System.out.println("✅ User deleted successfully — 204 No Content");
    }
}
