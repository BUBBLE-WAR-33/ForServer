package ru.omsu.fctkm.server.validators.primitive;

import java.util.List;

public class StatusValidator {
    public void isNotEmpty(String str, List<String> errors){
        if("".equals(str) || str == null){
            errors.add("String " + str + " should be null");
        }
    }

    public void isNotTooLong(String str, List<String> errors, int maxLength){
        if(str.length() > maxLength){
            errors.add("String " + str + " should not be longer than maxLength");
        }
    }
}
