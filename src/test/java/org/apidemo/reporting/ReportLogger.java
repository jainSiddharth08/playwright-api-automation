package org.apidemo.reporting;

import com.aventstack.extentreports.ExtentTest;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.microsoft.playwright.APIResponse;
import org.apidemo.client.ApiRequestData;

import java.util.Map;
import java.util.StringJoiner;

public final class ReportLogger {
    private static final Gson PRETTY_GSON = new GsonBuilder().serializeNulls().setPrettyPrinting().create();

    private ReportLogger() {
    }

    public static void logInfo(String message) {
        ExtentTest test = ExtentTestManager.getTest();
        if (test != null) {
            test.info(message);
        }
    }

    public static void logRequest(ApiRequestData requestData, Gson gson) {
        ExtentTest test = ExtentTestManager.getTest();
        if (test == null) {
            return;
        }

        StringJoiner joiner = new StringJoiner(System.lineSeparator());
        joiner.add("Name      : " + defaultValue(requestData.getRequestName()));
        joiner.add("Method    : " + requestData.getMethod());
        joiner.add("Endpoint  : " + requestData.getEndpoint());
        joiner.add("Headers   : " + toDisplayValue(requestData.getHeaders()));
        joiner.add("Query     : " + toDisplayValue(requestData.getQueryParams()));
        joiner.add("Body      : " + formatBody(requestData.getBody(), gson));
        test.info("<pre>" + joiner + "</pre>");
    }

    public static void logResponse(APIResponse response) {
        ExtentTest test = ExtentTestManager.getTest();
        if (test == null) {
            return;
        }

        String body = response.text();
        StringJoiner joiner = new StringJoiner(System.lineSeparator());
        joiner.add("Status    : " + response.status());
        joiner.add("StatusTxt : " + response.statusText());
        joiner.add("Body      : " + defaultValue(prettyPrint(body)));
        test.info("<pre>" + joiner + "</pre>");
    }

    private static String formatBody(Object body, Gson gson) {
        if (body == null) {
            return "<empty>";
        }
        if (body instanceof String) {
            return defaultValue(prettyPrint((String) body));
        }
        return prettyPrint(gson.toJson(body));
    }

    private static String prettyPrint(String value) {
        if (value == null || value.trim().isEmpty()) {
            return "<empty>";
        }
        try {
            JsonElement jsonElement = JsonParser.parseString(value);
            return PRETTY_GSON.toJson(jsonElement);
        } catch (Exception ignored) {
            return value;
        }
    }

    private static String toDisplayValue(Map<String, String> values) {
        return values == null || values.isEmpty() ? "<empty>" : values.toString();
    }

    private static String defaultValue(String value) {
        return value == null || value.trim().isEmpty() ? "<empty>" : value;
    }
}
