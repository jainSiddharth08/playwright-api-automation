package org.apidemo.client;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;

import java.util.Map;

import static com.microsoft.playwright.options.RequestOptions.*;

public class ApiClient {

    private final APIRequestContext request;
    private final Gson gson;

    public ApiClient(APIRequestContext request, Gson gson) {
        this.request = request;
        this.gson = gson;
    }

    // ─── GET ────────────────────────────────────────────────
    public APIResponse get(String endpoint) {
        return request.get(endpoint);
    }

    public APIResponse get(String endpoint, Map<String, String> queryParams) {
        RequestOptions options = RequestOptions.create();
        // Set each param individually — Playwright doesn't accept a Map directly
        queryParams.forEach(options::setQueryParam);
        return request.get(endpoint, options);
    }

    // ─── GET with Auth token ─────────────────────────────────
    public APIResponse getWithAuth(String endpoint, String token) {
        return request.get(endpoint, RequestOptions.create()
                .setHeader("Authorization", "Bearer " + token));
    }

    // ─── POST ───────────────────────────────────────────────
    public APIResponse post(String endpoint, Object body) {
        return request.post(endpoint, create()
                .setData(gson.toJson(body)));
    }

    // ─── POST with Auth token ────────────────────────────────
    public APIResponse postWithAuth(String endpoint, Object body, String token) {
        return request.post(endpoint, RequestOptions.create()
                .setHeader("Authorization", "Bearer " + token)
                .setData(gson.toJson(body)));
    }

    // ─── PUT ────────────────────────────────────────────────
    public APIResponse put(String endpoint, Object body) {
        return request.put(endpoint, create()
                .setData(gson.toJson(body)));
    }

    // ─── PATCH ──────────────────────────────────────────────
    public APIResponse patch(String endpoint, Object body) {
        return request.patch(endpoint, create()
                .setData(gson.toJson(body)));
    }

    // ─── DELETE ─────────────────────────────────────────────
    public APIResponse delete(String endpoint) {
        return request.delete(endpoint);
    }

    // ─── DELETE with Auth token ──────────────────────────────
    public APIResponse deleteWithAuth(String endpoint, String token) {
        return request.delete(endpoint, RequestOptions.create()
                .setHeader("Authorization", "Bearer " + token));
    }

    // ─── PARSE RESPONSE ─────────────────────────────────────
    // Generic method to deserialize any response into any class
    public <T> T parse(APIResponse response, Class<T> clazz) {
        return gson.fromJson(response.text(), clazz);
    }

    // ─── EXTRACT SINGLE FIELD ────────────────────────────────
    public String extractField(APIResponse response, String fieldName) {
        JsonObject jsonObject = gson.fromJson(response.text(), JsonObject.class);
        JsonElement element = jsonObject.get(fieldName);
        return element != null ? element.getAsString() : null;
    }

    // ─── LOGGING HELPER ─────────────────────────────────────
    public void logResponse(APIResponse response) {
        System.out.println("─────────────────────────────────");
        System.out.println("📡 Status  : " + response.status());
        System.out.println("📦 Body    : " + response.text());
        System.out.println("─────────────────────────────────");
    }
}