package ru.omsu.fctkm.server.services;

import ru.omsu.fctkm.server.Errors;
import ru.omsu.fctkm.server.ServerException;
import ru.omsu.fctkm.server.ValidationException;
import ru.omsu.fctkm.server.converters.group.GroupEntityconvertor;
import ru.omsu.fctkm.server.converters.group.GroupRequestConvertor;
import ru.omsu.fctkm.server.repositories.GroupRepository;
import ru.omsu.fctkm.server.requests.IdRequest;
import ru.omsu.fctkm.server.requests.group.AddGroupRequest;
import ru.omsu.fctkm.server.requests.group.EditGroupRequest;
import ru.omsu.fctkm.server.responses.GroupResponse;

import ru.omsu.fctkm.server.responses.IdResponse;
import ru.omsu.fctkm.server.validators.requests.AddGroupValidator;
import ru.omsu.fctkm.server.validators.requests.EditGroupValidator;
import ru.omsu.fctkm.server.validators.requests.IdRequestValidator;

import java.util.ArrayList;
import java.util.List;

public class GroupService {
    private GroupRepository groupRepository;
    private GroupEntityconvertor groupEntityconvertor;
    private GroupRequestConvertor groupRequestConvertor;
    private IdRequestValidator idRequestValidator;
    private AddGroupValidator addGroupValidator;
    private EditGroupValidator editGroupValidator;

    public GroupService(GroupRepository groupRepository,
                        GroupEntityconvertor groupEntityconvertor,
                        GroupRequestConvertor groupRequestConvertor,
                        IdRequestValidator idRequestValidator,
                        AddGroupValidator addGroupValidator,
                        EditGroupValidator editGroupValidator) {
        this.groupRepository = groupRepository;
        this.groupEntityconvertor = groupEntityconvertor;
        this.groupRequestConvertor = groupRequestConvertor;
        this.idRequestValidator = idRequestValidator;
        this.addGroupValidator = addGroupValidator;
        this.editGroupValidator = editGroupValidator;
    }

    public List<GroupResponse> getStudentGroups() {
        List<GroupResponse> allGroups = new ArrayList<>();

        for(int i = 0; i < groupRepository.getAll().size(); i++){
            allGroups.add(i, groupEntityconvertor.toResponse(groupRepository.getAll().get(i)));
        }

        return allGroups;
    }

    public GroupResponse getStudentById(IdRequest request) {
        List<String> errors = idRequestValidator.validate(request);

        if (!errors.isEmpty()) {
            throw new ValidationException("IdRequestValidator: Id should be negative" + request + " : validation failed " + errors,
                    Errors.ADD_GROUP_FAILED_VALIDATION_ERROR.getCode(),
                    errors);
        }

        return groupEntityconvertor.toResponse(groupRepository.getById(request.getId()));
    }

    public IdResponse addStudentGroup(AddGroupRequest request) {
        List<String> errors = addGroupValidator.validator(request);

        if(!errors.isEmpty()){
            throw new ValidationException("Unable to addStudentGroup: invalid request: " + request + " : validation failed " + errors,
                    Errors.ADD_GROUP_FAILED_VALIDATION_ERROR.getCode(),
                    errors);
        }

        groupRepository.add(groupRequestConvertor.ToEntity(request));

        return new IdResponse(groupRequestConvertor.ToEntity(request).getId());
    }

    public IdResponse editStudentGroup(EditGroupRequest groupRequest) {
        List<String> errors = editGroupValidator.validator(groupRequest);

        if(!errors.isEmpty()){
            throw new ValidationException("Unable to editStudentGroup: invalid request: " + groupRequest + " : validation failed " + errors,
                    Errors.EDIT_GROUP_FAILED_VALIDATION_ERROR.getCode(),
                    errors);
        }

        groupRepository.update(groupRequestConvertor.ToEntity(groupRequest, groupRepository.getById(groupRequest.getId()).getCreatedAt()));

        return new IdResponse(groupRequestConvertor.ToEntity(groupRequest, groupRepository.getById(groupRequest.getId()).getCreatedAt()).getId());
    }

    public void deleteStudentGroup(IdRequest request) {
        List<String> errors = idRequestValidator.validate(request);

        if(!errors.isEmpty()){
            throw new ValidationException("Unable to deleteStudentGroup: invalid request: " + request + " : validation failed " + errors,
                    Errors.ADD_GROUP_FAILED_VALIDATION_ERROR.getCode(),
                    errors);
        }

        groupRepository.delete(request.getId());
    }

}
