package ru.omsu.fctkm.server.validators.requests;

import ru.omsu.fctkm.server.requests.IdRequest;
import ru.omsu.fctkm.server.validators.primitive.IdValidator;

import java.util.ArrayList;
import java.util.List;

public class IdRequestValidator {
    private IdValidator idValidator;

    public IdRequestValidator(IdValidator idValidator) {
        this.idValidator = idValidator;
    }

    public List<String> validate(IdRequest idRequest){
        List<String> errors = new ArrayList<>();
        idValidator.isPositive(idRequest.getId(), errors);

        return errors;
    }
}
