package org.apidemo.exceptions;

public class ApiRequestException extends FrameworkException {
    public ApiRequestException(String message, Throwable cause) {
        super(message, cause);
    }
}
