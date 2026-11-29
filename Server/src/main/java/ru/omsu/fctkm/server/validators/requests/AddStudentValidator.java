package ru.omsu.fctkm.server.validators.requests;

import ru.omsu.fctkm.server.requests.student.AddStudentRequest;
import ru.omsu.fctkm.server.validators.primitive.StringValidator;

import java.util.ArrayList;
import java.util.List;

public class AddStudentValidator {
    private StringValidator stringValidator;
    private final int maxLength = 2147483647;

    public AddStudentValidator(StringValidator stringValidator){
        this.stringValidator = stringValidator;
    }

    public List<String> validator(AddStudentRequest addStudentRequest){
        List<String> errors = new ArrayList<>();

        stringValidator.isNotEmpty(addStudentRequest.getFirstName(), errors);
        stringValidator.isNotTooLong(addStudentRequest.getFirstName(), errors, maxLength);
        stringValidator.isNotEmpty(addStudentRequest.getMiddleName(), errors);
        stringValidator.isNotTooLong(addStudentRequest.getMiddleName(), errors, maxLength);
        stringValidator.isNotEmpty(addStudentRequest.getLastName(), errors);
        stringValidator.isNotTooLong(addStudentRequest.getLastName(), errors, maxLength);
        stringValidator.isNotEmpty(addStudentRequest.getStatus(), errors);
        stringValidator.isNotTooLong(addStudentRequest.getStatus(), errors, maxLength);

        return errors;
    }

}
