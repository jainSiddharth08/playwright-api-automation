package org.apidemo.base;

import com.google.gson.Gson;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import org.apidemo.client.ApiClient;
import org.apidemo.client.ApiRequestData;
import org.apidemo.constants.HttpMethod;
import org.apidemo.reporting.ExtentTestListener;
import org.apidemo.utils.ApiAssertions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import com.github.tomakehurst.wiremock.WireMockServer;

import java.util.HashMap;
import java.util.Map;

import static com.github.tomakehurst.wiremock.client.WireMock.configureFor;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;

@Listeners(ExtentTestListener.class)
public abstract class WireMockBaseTest {
    protected WireMockServer wireMockServer;
    protected Playwright playwright;
    protected APIRequestContext request;
    protected Gson gson;
    protected ApiClient apiClient;

    @BeforeClass(alwaysRun = true)
    public void setUpMockApiContext() {
        gson = new Gson();
        wireMockServer = new WireMockServer(wireMockConfig().dynamicPort());
        wireMockServer.start();
        configureFor("localhost", wireMockServer.port());

        playwright = Playwright.create();
        request = playwright.request().newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL(wireMockServer.baseUrl())
                        .setExtraHTTPHeaders(defaultHeaders())
        );
        apiClient = new ApiClient(request, gson);
    }

    @BeforeMethod(alwaysRun = true)
    public void resetMockServer() {
        wireMockServer.resetAll();
    }

    @AfterClass(alwaysRun = true)
    public void tearDownMockApiContext() {
        if (request != null) {
            request.dispose();
        }
        if (playwright != null) {
            playwright.close();
        }
        if (wireMockServer != null) {
            wireMockServer.stop();
        }
    }

    protected APIResponse executeMock(ApiRequestData requestData, int expectedStatus) {
        APIResponse response = apiClient.execute(requestData);
        ApiAssertions.assertStatus(response, expectedStatus, requestData.getRequestName());
        return response;
    }

    protected APIResponse executeMock(String requestName, HttpMethod method, String endpoint, int expectedStatus) {
        return executeMock(ApiRequestData.builder()
                .requestName(requestName)
                .method(method)
                .endpoint(endpoint)
                .build(), expectedStatus);
    }

    protected APIResponse executeMock(String requestName, HttpMethod method, String endpoint, Object body, int expectedStatus) {
        return executeMock(ApiRequestData.builder()
                .requestName(requestName)
                .method(method)
                .endpoint(endpoint)
                .body(body)
                .build(), expectedStatus);
    }

    protected <T> T parse(APIResponse response, Class<T> responseType) {
        return apiClient.parse(response, responseType);
    }

    private Map<String, String> defaultHeaders() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        return headers;
    }
}
