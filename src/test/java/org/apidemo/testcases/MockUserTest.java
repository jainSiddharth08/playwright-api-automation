package org.apidemo.testcases;

import com.microsoft.playwright.APIResponse;
import org.apidemo.base.WireMockBaseTest;
import org.apidemo.constants.HttpMethod;
import org.apidemo.mocking.WireMockStubs;
import org.apidemo.models.Request.CreateUserRequest;
import org.apidemo.models.Response.CreateUserResponse;
import org.apidemo.models.Response.ErrorResponse;
import org.apidemo.models.Response.UserResponse;
import org.apidemo.models.testdata.MockUserScenario;
import org.apidemo.utils.ApiAssertions;
import org.apidemo.utils.ResourceLoader;
import org.apidemo.utils.TestDataProviders;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MockUserTest extends WireMockBaseTest {

    @Test(priority = 1, dataProvider = "mockGetUserData", dataProviderClass = TestDataProviders.class)
    public void testGetUserFromWireMock(MockUserScenario scenario) {
        HttpMethod method = HttpMethod.valueOf(scenario.method);
        WireMockStubs.stubJsonResponseFromResource(
                method,
                scenario.endpoint,
                scenario.expectedStatus,
                scenario.responseBodyResource
        );

        APIResponse response = executeMock(scenario.testName, method, scenario.endpoint, scenario.expectedStatus);
        UserResponse userResponse = parse(response, UserResponse.class);

        Assert.assertEquals(userResponse.data.id, scenario.expectedUserId.intValue(), "User id mismatch");
        Assert.assertEquals(userResponse.data.email, scenario.expectedEmail, "Email mismatch");
        Assert.assertEquals(userResponse.data.first_name, scenario.expectedFirstName, "First name mismatch");
        Assert.assertEquals(userResponse.data.last_name, scenario.expectedLastName, "Last name mismatch");
        WireMockStubs.verifyRequest(method, scenario.endpoint, 1);
    }

    @Test(priority = 2, dataProvider = "mockCreateUserData", dataProviderClass = TestDataProviders.class)
    public void testCreateUserFromWireMock(MockUserScenario scenario) {
        HttpMethod method = HttpMethod.valueOf(scenario.method);
        WireMockStubs.stubJsonResponse(
                method,
                scenario.endpoint,
                scenario.expectedStatus,
                ResourceLoader.readResource(scenario.responseBodyResource),
                ResourceLoader.readResource(scenario.requestBodyResource),
                null,
                0
        );

        APIResponse response = executeMock(
                scenario.testName,
                method,
                scenario.endpoint,
                new CreateUserRequest(scenario.expectedName, scenario.expectedJob),
                scenario.expectedStatus
        );
        CreateUserResponse createUserResponse = parse(response, CreateUserResponse.class);

        Assert.assertEquals(createUserResponse.name, scenario.expectedName, "Name mismatch");
        Assert.assertEquals(createUserResponse.job, scenario.expectedJob, "Job mismatch");
        ApiAssertions.assertNotBlank(createUserResponse.id, "Created user id should not be blank");
        ApiAssertions.assertNotBlank(createUserResponse.createdAt, "createdAt should not be blank");
        WireMockStubs.verifyRequest(method, scenario.endpoint, 1);
    }

    @Test(priority = 3, dataProvider = "mockErrorData", dataProviderClass = TestDataProviders.class)
    public void testServiceErrorFromWireMock(MockUserScenario scenario) {
        HttpMethod method = HttpMethod.valueOf(scenario.method);
        WireMockStubs.stubJsonResponseFromResource(
                method,
                scenario.endpoint,
                scenario.expectedStatus,
                scenario.responseBodyResource
        );

        APIResponse response = executeMock(scenario.testName, method, scenario.endpoint, scenario.expectedStatus);
        ErrorResponse errorResponse = parse(response, ErrorResponse.class);

        Assert.assertEquals(errorResponse.error, scenario.expectedError, "Unexpected mocked error");
        WireMockStubs.verifyRequest(method, scenario.endpoint, 1);
    }
}
