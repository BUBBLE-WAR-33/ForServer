package ru.omsu.fctkm.server;

import java.util.List;

public class ValidationException extends ServerException{
    public ValidationException(String message, int code, List<String> details) {
        super(message, code, details);
    }

    public ValidationException(String message, Throwable cause, int code, List<String> details) {
        super(message, cause, code, details);
    }

    public ValidationException(String message, int code) {
        super(message, code);
    }
}
