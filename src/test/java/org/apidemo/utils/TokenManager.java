package org.apidemo.utils;

public class TokenManager {
    private static String authToken;

    private TokenManager() {
    }

    public static void setAuthToken(String token) {
        authToken = token;
        System.out.println("🔑 Token stored: " + token);
    }

    public static String getAuthToken() {
        if (authToken == null || authToken.isEmpty()) {
            throw new IllegalStateException("Auth token is not set. Ensure LoginTest runs before tests that need it.");
        }
        return authToken;
    }

    public static boolean hasAuthToken() {
        return authToken != null && !authToken.isEmpty();
    }

    public static void clearAuthToken() {
        authToken = null;
        System.out.println("🗑️ Token cleared");
    }
}
