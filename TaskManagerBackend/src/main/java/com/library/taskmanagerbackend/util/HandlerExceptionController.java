package com.library.taskmanagerbackend.util;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class HandlerExceptionController {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomResponse<List<ErrorResponse>>> constraintValidation(MethodArgumentNotValidException exception)
    {
        List<ErrorResponse> errors = new ArrayList<>(exception.getBindingResult().getFieldErrors().stream().map(err ->{
            String field = err.getField();
            String message = err.getDefaultMessage();
            return new ErrorResponse(String.format("%s: %s", field, message));
        }).toList());

        CustomResponse<List<ErrorResponse>> response = new CustomResponse<>(HttpStatus.BAD_REQUEST.value(), false,null,"Check the sent values", errors,null);
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<CustomResponse<List<ErrorResponse>>> handlePathOrQueryValidation(ConstraintViolationException exception) {

        List<ErrorResponse> errors = exception.getConstraintViolations()
                                              .stream()
                                              .map(violation -> {
                                                  String[] fieldSplit = violation.getPropertyPath().toString().split("\\.");
                                                  String field = fieldSplit[fieldSplit.length - 1];
                                                  String message = violation.getMessage();
                                                  return new ErrorResponse(String.format("%s: %s", field, message));
                                              })
                                              .toList();

        CustomResponse<List<ErrorResponse>> response = new CustomResponse<>(
                HttpStatus.BAD_REQUEST.value(),
                false,
                null,
                "Check the request parameters",
                errors,
                null
        );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
