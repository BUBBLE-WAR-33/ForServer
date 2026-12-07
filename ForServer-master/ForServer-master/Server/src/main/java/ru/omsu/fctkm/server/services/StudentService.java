package ru.omsu.fctkm.server.services;

import ru.omsu.fctkm.server.Errors;
import ru.omsu.fctkm.server.ServerException;
import ru.omsu.fctkm.server.ValidationException;
import ru.omsu.fctkm.server.converters.group.GroupEntityconvertor;
import ru.omsu.fctkm.server.converters.student.StudentEntityConvertor;
import ru.omsu.fctkm.server.converters.student.StudentRequestConvertor;
import ru.omsu.fctkm.server.entities.StudentEntity;
import ru.omsu.fctkm.server.repositories.GroupRepository;
import ru.omsu.fctkm.server.repositories.StudentRepository;
import ru.omsu.fctkm.server.requests.IdRequest;
import ru.omsu.fctkm.server.requests.student.AddStudentRequest;
import ru.omsu.fctkm.server.requests.student.EditStudentRequest;
import ru.omsu.fctkm.server.responses.IdResponse;
import ru.omsu.fctkm.server.responses.StudentResponse;
import ru.omsu.fctkm.server.validators.requests.AddStudentValidator;
import ru.omsu.fctkm.server.validators.requests.EditStudentValidator;
import ru.omsu.fctkm.server.validators.requests.IdRequestValidator;

import java.util.List;
import java.util.Optional;

public class StudentService {
    private StudentRepository studentRepository;
    private GroupRepository groupRepository;
    private StudentEntityConvertor studentEntityConvertor;
    private StudentRequestConvertor studentRequestConvertor;
    private GroupEntityconvertor groupEntityconvertor;
    private IdRequestValidator idValidator;
    private AddStudentValidator addStudentValidator;
    private EditStudentValidator editStudentValidator;

    public StudentService(StudentRepository studentRepository,
                          GroupRepository groupRepository,
                          StudentEntityConvertor studentEntityConvertor,
                          StudentRequestConvertor studentRequestConvertor,
                          GroupEntityconvertor groupEntityconvertor,
                          IdRequestValidator idValidator,
                          AddStudentValidator addStudentValidator,
                          EditStudentValidator editStudentValidator) {
        this.studentRepository = studentRepository;
        this.groupRepository = groupRepository;
        this.studentEntityConvertor = studentEntityConvertor;
        this.studentRequestConvertor = studentRequestConvertor;
        this.groupEntityconvertor = groupEntityconvertor;
        this.idValidator = idValidator;
        this.addStudentValidator = addStudentValidator;
        this.editStudentValidator = editStudentValidator;
    }

    public List<StudentResponse> getStudentsByGroup(IdRequest request) {
        List<String> errors = idValidator.validate(request);

        if(!errors.isEmpty()){
            throw new ValidationException("Unable to getStudentsByGroup: invalid request: " + request + " : validation failed " + errors,
                    Errors.ADD_STUDENT_FAILED_VALIDATION_ERROR.getCode(),
                    errors);
        }

        List<StudentEntity> students = studentRepository.getByGroupId(request.getId());

        return students.stream().map(student -> studentEntityConvertor.toResponse(
                student,
                groupEntityconvertor.toResponse(groupRepository.getById(request.getId()))
        )).toList();

    }

    public StudentResponse getStudentById(IdRequest request) {
        List<String> errors = idValidator.validate(request);

        if(!errors.isEmpty()){
            throw new ValidationException("Unable to getStudentById: invalid request: " + request + " : validation failed " + errors,
                    Errors.ADD_STUDENT_FAILED_VALIDATION_ERROR.getCode(),
                    errors);
        }

        return studentEntityConvertor.toResponse(studentRepository.getById(request.getId()),
                groupEntityconvertor.toResponse(groupRepository.getById(studentRepository.getById(request.getId()).getGroupId())));
    }

    public IdResponse addStudent(AddStudentRequest request) {
        List<String> errors = addStudentValidator.validator(request);

        if(!errors.isEmpty()){
            throw new ValidationException("Unable to addStudent: invalid request: " + request + " : validation failed " + errors,
                    Errors.ADD_STUDENT_FAILED_VALIDATION_ERROR.getCode(),
                    errors);
        }

        if(groupRepository.getById(request.getGroupId()) == null) {
            throw new ServerException("Unable to addStudent: invalid request: " + request + " : group not found" + errors,
                    Errors.GROUP_NOT_FOUND.getCode(),
                    errors);
        }
        studentRepository.add(studentRequestConvertor.toEntity(request));

        return new IdResponse(studentRequestConvertor.toEntity(request).getId());
    }

    public IdResponse editStudent(EditStudentRequest request) {
        List<String> errors = editStudentValidator.validator(request);

        if(!errors.isEmpty()){
            throw new ValidationException("Unable to editStudent: invalid request: " + request + " : validation failed " + errors,
                    Errors.EDIT_STUDENT_FAILED_VALIDATION_ERROR.getCode(),
                    errors);
        }
        StudentEntity studentEntity = studentRepository.getById(request.getId());

        Optional.ofNullable(studentEntity).orElseThrow(() -> new ServerException(
                "Unable to editStudent: invalid request: " + request + " : student not found ",
                Errors.STUDENT_NOT_FOUND.getCode()
        ));

        studentRepository.update(studentRequestConvertor.toEntity(request, studentRepository.getById(request.getId()).getCreatedAt()));

        return new IdResponse(studentRequestConvertor.toEntity(request, studentRepository.getById(request.getId()).getCreatedAt()).getId());
    }


    public void deleteStudent(IdRequest request) {
        List<String> errors = idValidator.validate(request);

        if(!errors.isEmpty()){
            throw new ValidationException("Unable to deleteStudent: invalid request: " + request + " : validation failed " + errors,
                    Errors.ADD_STUDENT_FAILED_VALIDATION_ERROR.getCode(),
                    errors);
        }

        studentRepository.delete(request.getId());
    }


}
