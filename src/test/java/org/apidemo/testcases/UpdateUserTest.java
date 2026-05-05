package org.apidemo.testcases;

import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import org.apidemo.base.ApiBaseTest;
import org.apidemo.constants.Endpoints;
import org.apidemo.models.Request.UpdateUserRequest;
import org.apidemo.models.Request.UserData;
import org.apidemo.models.Response.UpdateUserResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UpdateUserTest extends ApiBaseTest {
    private static final String USER_ID = "2";
    @Test(priority = 1)
    public void testPutUpdateUser()
    {
        UpdateUserRequest request = new UpdateUserRequest("Siddharth Jain", "Senior QA Engineer");

        //PUT req
        APIResponse response = apiClient.put(Endpoints.resolve(Endpoints.USER_BY_ID, "id", USER_ID),
                request
        );

        //Log response
        apiClient.logResponse(response);

        //Assert 200 ok
        Assert.assertEquals(response.status(), 200, "Expected 200 OK for PUT");

        //Parse response
        UpdateUserResponse updateUser = apiClient.parse(response, UpdateUserResponse.class);

        //Assert both fields are updated
        Assert.assertEquals(updateUser.name, request.name, "Expected name to be updated");
        Assert.assertEquals(updateUser.job, request.job, "Expected job to be updated");
        Assert.assertNotNull(updateUser.updatedAt, "Expected update at to be set");

        System.out.println("✅ [PUT] Name       : " + updateUser.name);
        System.out.println("✅ [PUT] Job        : " + updateUser.job);
        System.out.println("✅ [PUT] Updated At : " + updateUser.updatedAt);
    }

    //PATCH
    @Test(priority = 2)
    public void testPatchUpdateUser() {
        UpdateUserRequest request = new UpdateUserRequest("Lead Automation Engineer");

        APIResponse response = apiClient.patch(Endpoints.resolve(Endpoints.USER_BY_ID, "id", USER_ID), request);

        apiClient.logResponse(response);
        Assert.assertEquals(response.status(), 200, "Expected 200 OK for PATCH");
        UpdateUserResponse updateUser = apiClient.parse(response, UpdateUserResponse.class);

        Assert.assertEquals(updateUser.job,"Lead Automation Engineer", "Job mismatch");
        Assert.assertNull(updateUser.name, "Name should be null — not sent in PATCH");
        Assert.assertNotNull(updateUser.updatedAt,"updatedAt should not be null");

        System.out.println("✅ [PATCH] Job        : " + updateUser.job);
        System.out.println("✅ [PATCH] Updated At : " + updateUser.updatedAt);
    }
}
