package ru.omsu.fctkm.server.requests;

public class IdRequest {
    private long id;

    public IdRequest(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }
}
