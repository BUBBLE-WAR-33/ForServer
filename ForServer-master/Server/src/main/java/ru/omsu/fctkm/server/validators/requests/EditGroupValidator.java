package ru.omsu.fctkm.server.validators.requests;

import ru.omsu.fctkm.server.requests.group.EditGroupRequest;
import ru.omsu.fctkm.server.validators.primitive.StringValidator;

import java.util.ArrayList;
import java.util.List;

public class EditGroupValidator {
    private StringValidator stringValidator;
    private final int maxLength = 2147483647;

    public EditGroupValidator(StringValidator stringValidator){
        this.stringValidator = stringValidator;
    }

    public List<String> validator(EditGroupRequest editGroupRequest){
        List<String> errors = new ArrayList<>();

        stringValidator.isNotEmpty(editGroupRequest.getName(), errors);
        stringValidator.isNotTooLong(editGroupRequest.getName(), errors, maxLength);

        return errors;
    }
}
