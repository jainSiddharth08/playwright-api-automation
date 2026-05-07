package org.apidemo.client;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.RequestOptions;
import org.apidemo.constants.HttpMethod;
import org.apidemo.exceptions.ApiRequestException;
import org.apidemo.exceptions.ResponseParseException;
import org.apidemo.reporting.ReportLogger;

import java.util.Map;
import java.util.Objects;

import static com.microsoft.playwright.options.RequestOptions.create;

public class ApiClient {

    private final APIRequestContext request;
    private final Gson gson;

    public ApiClient(APIRequestContext request, Gson gson) {
        this.request = request;
        this.gson = gson;
    }

    public APIResponse execute(ApiRequestData requestData) {
        validate(requestData);
        ReportLogger.logRequest(requestData, gson);
        try {
            APIResponse response = dispatch(requestData);
            ReportLogger.logResponse(response);
            return response;
        } catch (PlaywrightException exception) {
            throw new ApiRequestException(
                    String.format("Failed to execute %s request for %s",
                            requestData.getMethod(),
                            requestData.getEndpoint()),
                    exception
            );
        }
    }

    public APIResponse get(String endpoint) {
        return execute(ApiRequestData.builder()
                .method(HttpMethod.GET)
                .endpoint(endpoint)
                .build());
    }

    public APIResponse get(String endpoint, Map<String, String> queryParams) {
        return execute(ApiRequestData.builder()
                .method(HttpMethod.GET)
                .endpoint(endpoint)
                .queryParams(queryParams)
                .build());
    }

    public APIResponse getWithAuth(String endpoint, String token) {
        return execute(ApiRequestData.builder()
                .method(HttpMethod.GET)
                .endpoint(endpoint)
                .authToken(token)
                .build());
    }

    public APIResponse post(String endpoint, Object body) {
        return execute(ApiRequestData.builder()
                .method(HttpMethod.POST)
                .endpoint(endpoint)
                .body(body)
                .build());
    }

    public APIResponse postWithAuth(String endpoint, Object body, String token) {
        return execute(ApiRequestData.builder()
                .method(HttpMethod.POST)
                .endpoint(endpoint)
                .body(body)
                .authToken(token)
                .build());
    }

    public APIResponse put(String endpoint, Object body) {
        return execute(ApiRequestData.builder()
                .method(HttpMethod.PUT)
                .endpoint(endpoint)
                .body(body)
                .build());
    }

    public APIResponse patch(String endpoint, Object body) {
        return execute(ApiRequestData.builder()
                .method(HttpMethod.PATCH)
                .endpoint(endpoint)
                .body(body)
                .build());
    }

    public APIResponse delete(String endpoint) {
        return execute(ApiRequestData.builder()
                .method(HttpMethod.DELETE)
                .endpoint(endpoint)
                .build());
    }

    public APIResponse deleteWithAuth(String endpoint, String token) {
        return execute(ApiRequestData.builder()
                .method(HttpMethod.DELETE)
                .endpoint(endpoint)
                .authToken(token)
                .build());
    }

    public <T> T parse(APIResponse response, Class<T> clazz) {
        try {
            return gson.fromJson(getResponseBody(response), clazz);
        } catch (Exception exception) {
            throw new ResponseParseException("Failed to parse response into " + clazz.getSimpleName(), exception);
        }
    }

    public String extractField(APIResponse response, String fieldName) {
        JsonObject jsonObject = JsonParser.parseString(getResponseBody(response)).getAsJsonObject();
        JsonElement element = jsonObject.get(fieldName);
        return element != null ? element.getAsString() : null;
    }

    public void logResponse(APIResponse response) {
        ReportLogger.logResponse(response);
    }

    public String getResponseBody(APIResponse response) {
        return response.text();
    }

    private APIResponse dispatch(ApiRequestData requestData) {
        RequestOptions options = buildOptions(requestData);
        switch (requestData.getMethod()) {
            case GET:
                return request.get(requestData.getEndpoint(), options);
            case POST:
                return request.post(requestData.getEndpoint(), options);
            case PUT:
                return request.put(requestData.getEndpoint(), options);
            case PATCH:
                return request.patch(requestData.getEndpoint(), options);
            case DELETE:
                return request.delete(requestData.getEndpoint(), options);
            default:
                throw new IllegalArgumentException("Unsupported HTTP method: " + requestData.getMethod());
        }
    }

    private RequestOptions buildOptions(ApiRequestData requestData) {
        RequestOptions options = create();
        requestData.getHeaders().forEach(options::setHeader);
        requestData.getQueryParams().forEach(options::setQueryParam);

        if (requestData.getAuthToken() != null && !requestData.getAuthToken().trim().isEmpty()) {
            options.setHeader("Authorization", "Bearer " + requestData.getAuthToken());
        }

        if (requestData.getBody() != null) {
            if (requestData.getBody() instanceof String) {
                options.setData((String) requestData.getBody());
            } else {
                options.setData(gson.toJson(requestData.getBody()));
            }
        }
        return options;
    }

    private void validate(ApiRequestData requestData) {
        Objects.requireNonNull(requestData, "ApiRequestData cannot be null");
        Objects.requireNonNull(requestData.getMethod(), "HTTP method cannot be null");
        Objects.requireNonNull(requestData.getEndpoint(), "Endpoint cannot be null");
    }
}
