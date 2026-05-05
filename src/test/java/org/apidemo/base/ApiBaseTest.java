package org.apidemo.base;

import com.google.gson.Gson;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import org.apidemo.client.ApiClient;
import org.apidemo.config.ApiTestConfig;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.util.HashMap;
import java.util.Map;

public abstract class ApiBaseTest {

    protected Playwright playwright;
    protected APIRequestContext request;
    protected ApiTestConfig config;
    protected Gson gson;
    protected ApiClient apiClient;          // ← available to all tests

    @BeforeClass(alwaysRun = true)
    public void setUpApiContext() {
        config = new ApiTestConfig();
        gson = new Gson();

        String apiKey = config.getApiKey();
        Assert.assertTrue(
                apiKey != null && !apiKey.isEmpty(),
                "Missing ReqRes API key. Set REQRES_API_KEY or pass -Dreqres.api.key=<your_key>."
        );

        playwright = Playwright.create();
        request = playwright.request().newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL(config.getBaseUrl())
                        .setExtraHTTPHeaders(buildHeaders(apiKey))
        );

        apiClient = new ApiClient(request, gson);   // ← initialise once, reuse everywhere
    }

    @AfterClass(alwaysRun = true)
    public void tearDownApiContext() {
        if (request != null) request.dispose();
        if (playwright != null) playwright.close();
    }

    private Map<String, String> buildHeaders(String apiKey) {
        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key", apiKey);
        headers.put("Content-Type", "application/json");
        headers.put("X-Reqres-Env", config.getEnvironment());
        return headers;
    }
}