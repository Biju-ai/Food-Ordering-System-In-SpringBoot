package com._sem.e_comm_for_5sem.util.UserApi;

import org.springframework.http.HttpStatus;

public class RequestApi {
    public static ApiResponce error(int code,String message) {
        return ApiResponce.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .code(0)
                .message("Error")
                .build();
    }
    public static ApiResponce success(int code, String message) {
        return ApiResponce.builder()
                .status(HttpStatus.OK)
                .code(code)
                .message(message)
                .build();
    }
    public static ApiResponce success(int code, String message,Object data) {
        return ApiResponce.builder()
                .status(HttpStatus.OK)
                .code(code)
                .message(message)
                .data(data)
                .build();
    }
}
