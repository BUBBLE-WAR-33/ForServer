package ru.omsu.fctkm.server.responses;

public class GroupResponse {
    private long id;
    private String name;

    public GroupResponse(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
