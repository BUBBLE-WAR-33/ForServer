package ru.omsu.fctkm.server;

import ru.omsu.fctkm.server.controllers.GroupController;
import ru.omsu.fctkm.server.controllers.StudentController;
import ru.omsu.fctkm.server.converters.group.GroupEntityconvertor;
import ru.omsu.fctkm.server.converters.group.GroupRequestConvertor;
import ru.omsu.fctkm.server.converters.student.StudentEntityConvertor;
import ru.omsu.fctkm.server.converters.student.StudentRequestConvertor;
import ru.omsu.fctkm.server.entities.GroupEntity;
import ru.omsu.fctkm.server.entities.StudentEntity;
import ru.omsu.fctkm.server.repositories.GroupRepository;
import ru.omsu.fctkm.server.repositories.StudentRepository;
import ru.omsu.fctkm.server.requests.IdRequest;
import ru.omsu.fctkm.server.requests.group.AddGroupRequest;
import ru.omsu.fctkm.server.requests.group.EditGroupRequest;
import ru.omsu.fctkm.server.requests.student.AddStudentRequest;
import ru.omsu.fctkm.server.requests.student.EditStudentRequest;
import ru.omsu.fctkm.server.responses.GroupResponse;
import ru.omsu.fctkm.server.responses.IdResponse;
import ru.omsu.fctkm.server.responses.StudentResponse;
import ru.omsu.fctkm.server.services.GroupService;
import ru.omsu.fctkm.server.services.StudentService;
import ru.omsu.fctkm.server.validators.primitive.IdValidator;
import ru.omsu.fctkm.server.validators.primitive.StatusValidator;
import ru.omsu.fctkm.server.validators.primitive.StringValidator;
import ru.omsu.fctkm.server.validators.requests.*;

public class Server {
    private StudentEntity studentEntity;
    private GroupEntity groupEntity;

    private AddStudentRequest addStudentRequest;
    private EditStudentRequest editStudentRequest;
    private AddGroupRequest addGroupRequest;
    private EditGroupRequest editGroupRequest;
    private IdRequest idRequest;

    private StudentResponse studentResponse;
    private GroupResponse groupResponse;
    private IdResponse idResponse;

    private IdValidator idValidator;
    private StatusValidator statusValidator;
    private StringValidator stringValidator;
    private AddStudentValidator addStudentValidator;
    private EditStudentValidator editStudentValidator;
    private AddGroupValidator addGroupValidator;
    private EditGroupValidator editGroupValidator;
    private IdRequestValidator idRequestValidator;

    private StudentEntityConvertor studentEntityConvertor;
    private StudentRequestConvertor studentRequestConvertor;
    private GroupEntityconvertor groupEntityconvertor;
    private GroupRequestConvertor groupRequestConvertor;

    private StudentRepository studentRepository;
    private GroupRepository groupRepository;

    private StudentService studentService;
    private GroupService groupService;

    private StudentController studentController;
    private GroupController groupController;
}
