package org.apidemo.exceptions;

public class DataLoadException extends FrameworkException {
    public DataLoadException(String message) {
        super(message);
    }

    public DataLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}
