package org.apidemo.constants;

public class Endpoints {
    private Endpoints() {}
        // Users
        public static final String USERS         = "/api/users";
        public static final String USER_BY_ID    = "/api/users/{id}";

        // Auth
        public static final String LOGIN         = "/api/login";
        public static final String REGISTER      = "/api/register";

        // Utility method for path params
        // e.g. resolve(USER_BY_ID, "id", "2") → "/api/users/2"
        public static String resolve(String endpoint, String key, String value) {
            return endpoint.replace("{" + key + "}", value);
        }
}

