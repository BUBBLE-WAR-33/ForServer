package ru.omsu.fctkm.server;

public enum Errors {
    ADD_GROUP_FAILED_VALIDATION_ERROR(100),
    EDIT_GROUP_FAILED_VALIDATION_ERROR(101),
    GROUP_NOT_FOUND(102),

    ADD_STUDENT_FAILED_VALIDATION_ERROR(200),
    EDIT_STUDENT_FAILED_VALIDATION_ERROR(201),
    STUDENT_NOT_FOUND(202),

    BAD_REQUEST_FORMAT(303),

    NOT_FOUND(404),

    ITERNAL_SERVER_ERROR(500);

    private int code;

    Errors(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
