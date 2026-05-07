package org.apidemo.testcases;

import com.microsoft.playwright.APIResponse;
import org.apidemo.base.ApiBaseTest;
import org.apidemo.constants.Endpoints;
import org.apidemo.constants.HttpMethod;
import org.apidemo.models.Request.LoginRequest;
import org.apidemo.models.Response.LoginResponse;
import org.apidemo.models.testdata.LoginScenario;
import org.apidemo.utils.ApiAssertions;
import org.apidemo.utils.TestDataProviders;
import org.apidemo.utils.TokenManager;
import org.testng.annotations.Test;

public class AuthTest extends ApiBaseTest {

    @Test(priority = 1, dataProvider = "loginSuccessData", dataProviderClass = TestDataProviders.class)
    public void testSuccessfulLogin(LoginScenario scenario) {
        APIResponse response = execute(
                scenario.testName,
                HttpMethod.POST,
                Endpoints.LOGIN,
                new LoginRequest(scenario.email, scenario.password),
                scenario.expectedStatus
        );

        LoginResponse loginResponse = parse(response, LoginResponse.class);
        if (scenario.expectToken) {
            ApiAssertions.assertNotBlank(loginResponse.token, "Token should be returned for successful login");
            TokenManager.setAuthToken(loginResponse.token);
        }
    }
}
