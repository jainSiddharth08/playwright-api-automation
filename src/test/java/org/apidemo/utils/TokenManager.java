package org.apidemo.utils;

import java.util.concurrent.atomic.AtomicReference;

public final class TokenManager {
    private static final AtomicReference<String> AUTH_TOKEN = new AtomicReference<>();

    private TokenManager() {
    }

    public static void setAuthToken(String token) {
        AUTH_TOKEN.set(token);
    }

    public static String getAuthToken() {
        String token = AUTH_TOKEN.get();
        if (token == null || token.isEmpty()) {
            throw new IllegalStateException("Auth token is not set. Ensure login runs before protected API calls.");
        }
        return token;
    }

    public static boolean hasAuthToken() {
        String token = AUTH_TOKEN.get();
        return token != null && !token.isEmpty();
    }

    public static void clearAuthToken() {
        AUTH_TOKEN.set(null);
    }
}
