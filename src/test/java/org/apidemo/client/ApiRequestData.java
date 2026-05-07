package org.apidemo.client;

import org.apidemo.constants.HttpMethod;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class ApiRequestData {
    private final String requestName;
    private final HttpMethod method;
    private final String endpoint;
    private final Object body;
    private final Map<String, String> headers;
    private final Map<String, String> queryParams;
    private final String authToken;

    private ApiRequestData(Builder builder) {
        this.requestName = builder.requestName;
        this.method = builder.method;
        this.endpoint = builder.endpoint;
        this.body = builder.body;
        this.headers = Collections.unmodifiableMap(new LinkedHashMap<>(builder.headers));
        this.queryParams = Collections.unmodifiableMap(new LinkedHashMap<>(builder.queryParams));
        this.authToken = builder.authToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getRequestName() {
        return requestName;
    }

    public HttpMethod getMethod() {
        return method;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public Object getBody() {
        return body;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public Map<String, String> getQueryParams() {
        return queryParams;
    }

    public String getAuthToken() {
        return authToken;
    }

    public static class Builder {
        private String requestName;
        private HttpMethod method;
        private String endpoint;
        private Object body;
        private final Map<String, String> headers = new LinkedHashMap<>();
        private final Map<String, String> queryParams = new LinkedHashMap<>();
        private String authToken;

        public Builder requestName(String requestName) {
            this.requestName = requestName;
            return this;
        }

        public Builder method(HttpMethod method) {
            this.method = method;
            return this;
        }

        public Builder endpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }

        public Builder body(Object body) {
            this.body = body;
            return this;
        }

        public Builder header(String key, String value) {
            this.headers.put(key, value);
            return this;
        }

        public Builder headers(Map<String, String> headers) {
            if (headers != null) {
                this.headers.putAll(headers);
            }
            return this;
        }

        public Builder queryParam(String key, String value) {
            this.queryParams.put(key, value);
            return this;
        }

        public Builder queryParams(Map<String, String> queryParams) {
            if (queryParams != null) {
                this.queryParams.putAll(queryParams);
            }
            return this;
        }

        public Builder authToken(String authToken) {
            this.authToken = authToken;
            return this;
        }

        public ApiRequestData build() {
            return new ApiRequestData(this);
        }
    }
}
