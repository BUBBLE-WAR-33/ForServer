package ru.omsu.fctkm.server.validators.requests;

import ru.omsu.fctkm.server.requests.group.AddGroupRequest;
import ru.omsu.fctkm.server.validators.primitive.StringValidator;

import java.util.ArrayList;
import java.util.List;

public class AddGroupValidator {
    private StringValidator stringValidator;
    private final int maxLength = 2147483647;

    public AddGroupValidator(StringValidator stringValidator){
        this.stringValidator = stringValidator;
    }

    public List<String> validator(AddGroupRequest addGroupRequest){
        List<String> errors = new ArrayList<>();

        stringValidator.isNotEmpty(addGroupRequest.getName(), errors);
        stringValidator.isNotTooLong(addGroupRequest.getName(), errors, maxLength);

        return errors;
    }
}
