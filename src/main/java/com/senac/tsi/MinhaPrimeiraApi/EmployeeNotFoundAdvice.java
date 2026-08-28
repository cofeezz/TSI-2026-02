package com.senac.tsi.MinhaPrimeiraApi;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RestController

public class EmployeeNotFoundAdvice {

    @ExceptionHandler(EmployeeNotFoundExcepition.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    String employeeNotFoundHandler(EmployeeNotFoundExcepition ex){
        return ex.getMessage();
    }
}
