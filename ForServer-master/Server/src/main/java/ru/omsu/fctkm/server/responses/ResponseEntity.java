package ru.omsu.fctkm.server.responses;

import ru.omsu.fctkm.server.HTTP_CODE;

public class ResponseEntity<T> {
    private HTTP_CODE httpCode;
    private APIResponse apiResponse;

    public ResponseEntity(APIResponse apiResponse, HTTP_CODE httpCode) {
        this.apiResponse = apiResponse;
        this.httpCode = httpCode;
    }
}
