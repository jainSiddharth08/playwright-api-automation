package org.apidemo.base;

import com.google.gson.Gson;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import org.apidemo.client.ApiClient;
import org.apidemo.client.ApiRequestData;
import org.apidemo.config.ApiTestConfig;
import org.apidemo.constants.HttpMethod;
import org.apidemo.reporting.ExtentTestListener;
import org.apidemo.utils.ApiAssertions;
import org.apidemo.utils.TokenManager;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;

import java.util.HashMap;
import java.util.Map;

@Listeners(ExtentTestListener.class)
public abstract class ApiBaseTest {

    protected Playwright playwright;
    protected APIRequestContext request;
    protected ApiTestConfig config;
    protected Gson gson;
    protected ApiClient apiClient;

    @BeforeClass(alwaysRun = true)
    public void setUpApiContext() {
        config = new ApiTestConfig();
        gson = new Gson();

        playwright = Playwright.create();
        request = playwright.request().newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL(config.getRequired("reqres.base.url"))
                        .setExtraHTTPHeaders(buildHeaders(config.getRequired("reqres.api.key")))
        );

        apiClient = new ApiClient(request, gson);
    }

    @AfterClass(alwaysRun = true)
    public void tearDownApiContext() {
        if (request != null) {
            request.dispose();
        }
        if (playwright != null) {
            playwright.close();
        }
        TokenManager.clearAuthToken();
    }

    protected APIResponse execute(ApiRequestData requestData, int expectedStatus) {
        APIResponse response = apiClient.execute(requestData);
        ApiAssertions.assertStatus(response, expectedStatus, resolveOperationName(requestData));
        return response;
    }

    protected APIResponse execute(String requestName, HttpMethod method, String endpoint, int expectedStatus) {
        return execute(ApiRequestData.builder()
                .requestName(requestName)
                .method(method)
                .endpoint(endpoint)
                .build(), expectedStatus);
    }

    protected APIResponse execute(String requestName, HttpMethod method, String endpoint, Object body, int expectedStatus) {
        return execute(ApiRequestData.builder()
                .requestName(requestName)
                .method(method)
                .endpoint(endpoint)
                .body(body)
                .build(), expectedStatus);
    }

    protected <T> T parse(APIResponse response, Class<T> responseType) {
        return apiClient.parse(response, responseType);
    }

    protected void assertEmptyBody(APIResponse response, String message) {
        ApiAssertions.assertEmptyBody(response, message);
    }

    private Map<String, String> buildHeaders(String apiKey) {
        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key", apiKey);
        headers.put("Content-Type", "application/json");
        headers.put("X-Reqres-Env", config.getEnvironment());
        return headers;
    }

    private String resolveOperationName(ApiRequestData requestData) {
        if (requestData.getRequestName() != null && !requestData.getRequestName().trim().isEmpty()) {
            return requestData.getRequestName();
        }
        return requestData.getMethod() + " " + requestData.getEndpoint();
    }
}
