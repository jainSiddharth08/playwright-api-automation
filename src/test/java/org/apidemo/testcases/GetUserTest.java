package org.apidemo.testcases;

import com.microsoft.playwright.APIResponse;
import org.apidemo.base.ApiBaseTest;
import org.apidemo.constants.Endpoints;
import org.apidemo.models.Response.UserResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetUserTest extends ApiBaseTest {
    @Test
    public void testGetSingleUser() throws Exception {
        APIResponse response = apiClient.get(Endpoints.resolve(Endpoints.USER_BY_ID, "id", "2"));

        apiClient.logResponse(response);

        Assert.assertEquals(response.status(),
                200,
                "Expected status 200 but found " + response.status()
        );
        UserResponse userResponse = apiClient.parse(response, UserResponse.class);

        Assert.assertEquals(userResponse.data.id, 2, "ID mismatched");
        Assert.assertEquals(userResponse.data.email, "janet.weaver@reqres.in", "Email mismatch");
        Assert.assertEquals(userResponse.data.first_name, "Janet", "First name mismatch");
        Assert.assertEquals(userResponse.data.last_name, "Weaver", "Last name mismatch");

        // 6. Print
        System.out.println("✅ User ID     : " + userResponse.data.id);
        System.out.println("✅ Email       : " + userResponse.data.email);
        System.out.println("✅ First Name  : " + userResponse.data.first_name);
        System.out.println("✅ Last Name   : " + userResponse.data.last_name);

    }
}
