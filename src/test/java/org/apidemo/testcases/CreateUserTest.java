package org.apidemo.testcases;

import com.microsoft.playwright.APIResponse;
import org.apidemo.base.ApiBaseTest;
import org.apidemo.constants.Endpoints;
import org.apidemo.constants.HttpMethod;
import org.apidemo.models.Request.CreateUserRequest;
import org.apidemo.models.Response.CreateUserResponse;
import org.apidemo.models.testdata.CreateUserScenario;
import org.apidemo.utils.ApiAssertions;
import org.apidemo.utils.TestDataProviders;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateUserTest extends ApiBaseTest {

    @Test(priority = 3, dataProvider = "createUserData", dataProviderClass = TestDataProviders.class)
    public void testCreateUser(CreateUserScenario scenario) {
        APIResponse response = execute(
                scenario.testName,
                HttpMethod.POST,
                Endpoints.USERS,
                new CreateUserRequest(scenario.name, scenario.job),
                scenario.expectedStatus
        );

        CreateUserResponse createdUser = parse(response, CreateUserResponse.class);
        Assert.assertEquals(createdUser.name, scenario.name, "Name mismatch");
        Assert.assertEquals(createdUser.job, scenario.job, "Job mismatch");
        ApiAssertions.assertNotBlank(createdUser.id, "Created user id should not be blank");
        ApiAssertions.assertNotBlank(createdUser.createdAt, "createdAt should not be blank");
    }
}
