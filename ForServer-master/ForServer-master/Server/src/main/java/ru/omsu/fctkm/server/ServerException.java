package ru.omsu.fctkm.server;

import java.util.List;

public class ServerException extends RuntimeException {
    private final int code;
    private final List<String> details;

    public ServerException(String message, int code, List<String> details) {
        super(message);
        this.code = code;
        this.details = details;
    }

    public ServerException(String message, Throwable cause, int code, List<String> details) {
        super(message, cause);
        this.code = code;
        this.details = details;
    }

    public ServerException(String message, int code) {
        super(message);
        this.code = code;
        this.details = null;
    }

    public int getCode() {
        return code;
    }

    public List<String> getDetails() {
        return details;
    }
}