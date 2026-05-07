package org.apidemo.testcases;

import com.microsoft.playwright.APIResponse;
import org.apidemo.base.ApiBaseTest;
import org.apidemo.constants.Endpoints;
import org.apidemo.constants.HttpMethod;
import org.apidemo.models.Request.LoginRequest;
import org.apidemo.models.Response.ErrorResponse;
import org.apidemo.models.testdata.GetUserScenario;
import org.apidemo.models.testdata.LoginScenario;
import org.apidemo.utils.ApiAssertions;
import org.apidemo.utils.TestDataProviders;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NegativeUserTest extends ApiBaseTest {

    @Test(priority = 7, dataProvider = "getMissingUserData", dataProviderClass = TestDataProviders.class)
    public void testGetNonExistentUser(GetUserScenario scenario) {
        APIResponse response = execute(
                scenario.testName,
                HttpMethod.GET,
                Endpoints.resolve(Endpoints.USER_BY_ID, "id", scenario.userId),
                scenario.expectedStatus
        );

        if (scenario.expectEmptyBody) {
            assertEmptyBody(response, "Expected empty body for missing user.");
        }
    }

    @Test(priority = 8, dataProvider = "loginNegativeData", dataProviderClass = TestDataProviders.class)
    public void testLoginValidation(LoginScenario scenario) {
        APIResponse response = execute(
                scenario.testName,
                HttpMethod.POST,
                Endpoints.LOGIN,
                new LoginRequest(scenario.email, scenario.password),
                scenario.expectedStatus
        );

        ErrorResponse errorResponse = parse(response, ErrorResponse.class);
        ApiAssertions.assertNotBlank(errorResponse.error, "Error message should not be blank");
        Assert.assertEquals(errorResponse.error, scenario.expectedError, "Unexpected error message");
    }
}
