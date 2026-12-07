package ru.omsu.fctkm.server;

public enum HTTP_CODE {
    OK(200), BAD_REQUEST(400), NOT_FOUND_ERROR(404), UNPROCESSIBLE_ENTITY(422), ITERNAL_SERVER_ERROR(500), UNKNOW_ERROR(520);

    private int code;

    HTTP_CODE(int code) {
        this.code = code;
    }

    public int getCode(){
        return code;
    }
}
