package ru.omsu.fctkm.server.validators.primitive;

import java.util.List;

public class IdValidator {
    public void isPositive(long id, List<String> errors){
        if(id <= 0){
            errors.add("Id " + id + " should not be negative");
        }
    }
}
