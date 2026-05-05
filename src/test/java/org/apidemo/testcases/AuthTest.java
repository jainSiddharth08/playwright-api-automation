package org.apidemo.testcases;

import com.microsoft.playwright.APIResponse;
import org.apidemo.base.ApiBaseTest;
import org.apidemo.constants.Endpoints;
import org.apidemo.models.Request.LoginRequest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthTest extends ApiBaseTest {
    // ─── Successful Login ────────────────────────────────────
    @Test(priority = 1)
    public void testSuccessfulLogin() {
        // ReqRes has preset valid credentials
        LoginRequest requestBody = new LoginRequest("eve.holt@reqres.in", "cityslicka");

        APIResponse response = apiClient.post(Endpoints.LOGIN, requestBody);
        apiClient.logResponse(response);

        //Assert 200 OK
        Assert.assertEquals(response.status(), 200, "Expected successful login");
    }

}
