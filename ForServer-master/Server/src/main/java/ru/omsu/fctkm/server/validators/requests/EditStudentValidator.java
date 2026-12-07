package ru.omsu.fctkm.server.validators.requests;

import ru.omsu.fctkm.server.requests.student.EditStudentRequest;
import ru.omsu.fctkm.server.validators.primitive.StringValidator;

import java.util.ArrayList;
import java.util.List;

public class EditStudentValidator {
    private StringValidator stringValidator;
    private final int maxLength = 2147483647;

    public EditStudentValidator(StringValidator stringValidator){
        this.stringValidator = stringValidator;
    }

    public List<String> validator(EditStudentRequest editStudentRequest){
        List<String> errors = new ArrayList<>();

        stringValidator.isNotEmpty(editStudentRequest.getFirstName(), errors);
        stringValidator.isNotTooLong(editStudentRequest.getFirstName(), errors, maxLength);
        stringValidator.isNotEmpty(editStudentRequest.getMiddleName(), errors);
        stringValidator.isNotTooLong(editStudentRequest.getMiddleName(), errors, maxLength);
        stringValidator.isNotEmpty(editStudentRequest.getLastName(), errors);
        stringValidator.isNotTooLong(editStudentRequest.getLastName(), errors, maxLength);
        stringValidator.isNotEmpty(editStudentRequest.getStatus(), errors);
        stringValidator.isNotTooLong(editStudentRequest.getStatus(), errors, maxLength);

        return errors;
    }
}
