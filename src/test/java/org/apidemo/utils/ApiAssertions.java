package org.apidemo.utils;

import com.microsoft.playwright.APIResponse;
import org.testng.Assert;

public final class ApiAssertions {

    private ApiAssertions() {
    }

    public static void assertStatus(APIResponse response, int expectedStatus, String operationName) {
        Assert.assertEquals(
                response.status(),
                expectedStatus,
                String.format("%s - expected status %s but found %s. Body: %s",
                        operationName,
                        expectedStatus,
                        response.status(),
                        response.text())
        );
    }

    public static void assertEmptyBody(APIResponse response, String message) {
        String body = response.text();
        Assert.assertTrue(body == null || body.trim().isEmpty() || "{}".equals(body.trim()), message + " Body: " + body);
    }

    public static void assertNotBlank(String value, String message) {
        Assert.assertNotNull(value, message);
        Assert.assertFalse(value.trim().isEmpty(), message);
    }
}
