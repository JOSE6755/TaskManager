package com.library.taskmanagerbackend.util;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class CustomResponse<T> {

    private int status;
    private boolean success;
    private T data;
    private String message;
    private LocalDateTime timestamp;
    private List<ErrorResponse> errors;
    private Pagination pagination;

    public CustomResponse() {}

    public CustomResponse(int status, boolean success, T data, String message, List<ErrorResponse> errors, Pagination pagination)
    {
        this.status = status;
        this.success = success;
        this.data = data;
        this.message = message;
        this.errors = errors;
        this.pagination = pagination;
        this.timestamp = LocalDateTime.now();
    }
}
