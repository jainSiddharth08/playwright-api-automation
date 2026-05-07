package org.apidemo.mocking;

import com.github.tomakehurst.wiremock.client.MappingBuilder;
import com.github.tomakehurst.wiremock.client.ResponseDefinitionBuilder;
import org.apidemo.constants.HttpMethod;
import org.apidemo.utils.ResourceLoader;

import java.util.Map;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.delete;
import static com.github.tomakehurst.wiremock.client.WireMock.deleteRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.equalToJson;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.getRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.patch;
import static com.github.tomakehurst.wiremock.client.WireMock.patchRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.client.WireMock.postRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.put;
import static com.github.tomakehurst.wiremock.client.WireMock.putRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;
import static com.github.tomakehurst.wiremock.client.WireMock.verify;

public final class WireMockStubs {
    private static final String APPLICATION_JSON = "application/json";

    private WireMockStubs() {
    }

    public static void stubJsonResponse(HttpMethod method, String path, int status, String responseBody) {
        stubJsonResponse(method, path, status, responseBody, null, null, 0);
    }

    public static void stubJsonResponseFromResource(HttpMethod method, String path, int status, String resourcePath) {
        stubJsonResponse(method, path, status, ResourceLoader.readResource(resourcePath));
    }

    public static void stubJsonResponse(
            HttpMethod method,
            String path,
            int status,
            String responseBody,
            String expectedRequestBody,
            Map<String, String> responseHeaders,
            int fixedDelayMillis
    ) {
        MappingBuilder mappingBuilder = mappingBuilder(method, path);
        if (expectedRequestBody != null && !expectedRequestBody.trim().isEmpty()) {
            mappingBuilder.withRequestBody(equalToJson(expectedRequestBody));
        }

        ResponseDefinitionBuilder responseDefinition = aResponse()
                .withStatus(status)
                .withHeader("Content-Type", APPLICATION_JSON)
                .withBody(responseBody);

        if (responseHeaders != null) {
            responseHeaders.forEach(responseDefinition::withHeader);
        }
        if (fixedDelayMillis > 0) {
            responseDefinition.withFixedDelay(fixedDelayMillis);
        }

        stubFor(mappingBuilder.willReturn(responseDefinition));
    }

    public static void verifyRequest(HttpMethod method, String path, int expectedCount) {
        switch (method) {
            case GET:
                verify(expectedCount, getRequestedFor(urlPathEqualTo(path)));
                break;
            case POST:
                verify(expectedCount, postRequestedFor(urlPathEqualTo(path)));
                break;
            case PUT:
                verify(expectedCount, putRequestedFor(urlPathEqualTo(path)));
                break;
            case PATCH:
                verify(expectedCount, patchRequestedFor(urlPathEqualTo(path)));
                break;
            case DELETE:
                verify(expectedCount, deleteRequestedFor(urlPathEqualTo(path)));
                break;
            default:
                throw new IllegalArgumentException("Unsupported HTTP method: " + method);
        }
    }

    private static MappingBuilder mappingBuilder(HttpMethod method, String path) {
        switch (method) {
            case GET:
                return get(urlPathEqualTo(path));
            case POST:
                return post(urlPathEqualTo(path));
            case PUT:
                return put(urlPathEqualTo(path));
            case PATCH:
                return patch(urlPathEqualTo(path));
            case DELETE:
                return delete(urlPathEqualTo(path));
            default:
                throw new IllegalArgumentException("Unsupported HTTP method: " + method);
        }
    }
}
