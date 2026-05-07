package org.apidemo.constants;

public final class Endpoints {
    public static final String USERS = "/api/users";
    public static final String USER_BY_ID = "/api/users/{id}";
    public static final String LOGIN = "/api/login";
    public static final String REGISTER = "/api/register";

    private Endpoints() {
    }

    public static String resolve(String endpoint, String... pathParams) {
        if (pathParams == null || pathParams.length == 0) {
            return endpoint;
        }
        if (pathParams.length % 2 != 0) {
            throw new IllegalArgumentException("Path parameters must be provided as key/value pairs");
        }

        String resolvedEndpoint = endpoint;
        for (int index = 0; index < pathParams.length; index += 2) {
            resolvedEndpoint = resolvedEndpoint.replace("{" + pathParams[index] + "}", pathParams[index + 1]);
        }
        return resolvedEndpoint;
    }
}
