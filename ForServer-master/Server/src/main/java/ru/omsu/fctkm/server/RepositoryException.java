package ru.omsu.fctkm.server;

public class RepositoryException extends RuntimeException {
    public RepositoryException(String s) {
        super(s);
    }

    public RepositoryException(Throwable cause) {
        super(cause);
    }

}
