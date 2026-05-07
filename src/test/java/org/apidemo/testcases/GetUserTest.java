package org.apidemo.testcases;

import com.microsoft.playwright.APIResponse;
import org.apidemo.base.ApiBaseTest;
import org.apidemo.constants.Endpoints;
import org.apidemo.constants.HttpMethod;
import org.apidemo.models.Response.UserResponse;
import org.apidemo.models.testdata.GetUserScenario;
import org.apidemo.utils.TestDataProviders;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetUserTest extends ApiBaseTest {

    @Test(priority = 2, dataProvider = "getUserData", dataProviderClass = TestDataProviders.class)
    public void testGetSingleUser(GetUserScenario scenario) {
        APIResponse response = execute(
                scenario.testName,
                HttpMethod.GET,
                Endpoints.resolve(Endpoints.USER_BY_ID, "id", scenario.userId),
                scenario.expectedStatus
        );

        UserResponse userResponse = parse(response, UserResponse.class);
        Assert.assertEquals(userResponse.data.id, scenario.expectedUserId.intValue(), "User id mismatch");
        Assert.assertEquals(userResponse.data.email, scenario.expectedEmail, "Email mismatch");
        Assert.assertEquals(userResponse.data.first_name, scenario.expectedFirstName, "First name mismatch");
        Assert.assertEquals(userResponse.data.last_name, scenario.expectedLastName, "Last name mismatch");
    }
}
