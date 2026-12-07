package ru.omsu.fctkm.server.responses;

public class APIResponse<T> {
    private boolean succsess;
    private T response;

    public APIResponse(boolean succsess, T response) {
        this.succsess = succsess;
        this.response = response;
    }

    public APIResponse(boolean succsess) {
        this.succsess = succsess;
    }
}
