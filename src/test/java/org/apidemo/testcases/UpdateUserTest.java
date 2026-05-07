package org.apidemo.testcases;

import com.microsoft.playwright.APIResponse;
import org.apidemo.base.ApiBaseTest;
import org.apidemo.constants.Endpoints;
import org.apidemo.constants.HttpMethod;
import org.apidemo.models.Request.UpdateUserRequest;
import org.apidemo.models.Response.UpdateUserResponse;
import org.apidemo.models.testdata.UpdateUserScenario;
import org.apidemo.utils.ApiAssertions;
import org.apidemo.utils.TestDataProviders;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UpdateUserTest extends ApiBaseTest {

    @Test(priority = 4, dataProvider = "putUserData", dataProviderClass = TestDataProviders.class)
    public void testPutUpdateUser(UpdateUserScenario scenario) {
        APIResponse response = execute(
                scenario.testName,
                HttpMethod.PUT,
                Endpoints.resolve(Endpoints.USER_BY_ID, "id", scenario.userId),
                new UpdateUserRequest(scenario.name, scenario.job),
                scenario.expectedStatus
        );

        UpdateUserResponse updateUser = parse(response, UpdateUserResponse.class);
        Assert.assertEquals(updateUser.name, scenario.name, "Expected name to be updated");
        Assert.assertEquals(updateUser.job, scenario.job, "Expected job to be updated");
        ApiAssertions.assertNotBlank(updateUser.updatedAt, "updatedAt should not be blank");
    }

    @Test(priority = 5, dataProvider = "patchUserData", dataProviderClass = TestDataProviders.class)
    public void testPatchUpdateUser(UpdateUserScenario scenario) {
        APIResponse response = execute(
                scenario.testName,
                HttpMethod.PATCH,
                Endpoints.resolve(Endpoints.USER_BY_ID, "id", scenario.userId),
                new UpdateUserRequest(scenario.job),
                scenario.expectedStatus
        );

        UpdateUserResponse updateUser = parse(response, UpdateUserResponse.class);
        Assert.assertEquals(updateUser.job, scenario.job, "Expected job to be updated");
        if (scenario.expectNameAbsent) {
            Assert.assertNull(updateUser.name, "Name should be absent for patch payload without name");
        }
        ApiAssertions.assertNotBlank(updateUser.updatedAt, "updatedAt should not be blank");
    }
}
