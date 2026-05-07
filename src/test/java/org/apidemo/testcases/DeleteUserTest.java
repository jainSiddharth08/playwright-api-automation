package org.apidemo.testcases;

import com.microsoft.playwright.APIResponse;
import org.apidemo.base.ApiBaseTest;
import org.apidemo.constants.Endpoints;
import org.apidemo.constants.HttpMethod;
import org.apidemo.models.testdata.DeleteUserScenario;
import org.apidemo.utils.TestDataProviders;
import org.testng.annotations.Test;

public class DeleteUserTest extends ApiBaseTest {

    @Test(priority = 6, dataProvider = "deleteUserData", dataProviderClass = TestDataProviders.class)
    public void testDeleteUser(DeleteUserScenario scenario) {
        APIResponse response = execute(
                scenario.testName,
                HttpMethod.DELETE,
                Endpoints.resolve(Endpoints.USER_BY_ID, "id", scenario.userId),
                scenario.expectedStatus
        );

        if (scenario.expectEmptyBody) {
            assertEmptyBody(response, "Delete response body should be empty.");
        }
    }
}
