package com.senac.tsi.MinhaPrimeiraApi;

public class EmployeeNotFoundExcepition extends RuntimeException {
    public EmployeeNotFoundExcepition(String message) {
        super(message);
    }

    EmployeeNotFoundExcepition(long  id){
        super("coud't find employee with ID" + id);
    }
}
