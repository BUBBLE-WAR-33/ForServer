package ru.omsu.fctkm.server;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.type.LogicalType;
import ru.omsu.fctkm.server.controllers.GroupController;
import ru.omsu.fctkm.server.controllers.StudentController;
import ru.omsu.fctkm.server.converters.group.GroupEntityconvertor;
import ru.omsu.fctkm.server.converters.group.GroupRequestConvertor;
import ru.omsu.fctkm.server.converters.student.StudentEntityConvertor;
import ru.omsu.fctkm.server.converters.student.StudentRequestConvertor;
import ru.omsu.fctkm.server.entities.GroupEntity;
import ru.omsu.fctkm.server.entities.StudentEntity;
import ru.omsu.fctkm.server.entities.StudentStatus;
import ru.omsu.fctkm.server.repositories.GroupRepository;
import ru.omsu.fctkm.server.repositories.StudentRepository;
import ru.omsu.fctkm.server.requests.IdRequest;
import ru.omsu.fctkm.server.requests.group.AddGroupRequest;
import ru.omsu.fctkm.server.requests.group.EditGroupRequest;
import ru.omsu.fctkm.server.requests.student.AddStudentRequest;
import ru.omsu.fctkm.server.requests.student.EditStudentRequest;
import ru.omsu.fctkm.server.responses.APIResponse;
import ru.omsu.fctkm.server.responses.IdResponse;
import ru.omsu.fctkm.server.responses.ResponseEntity;
import ru.omsu.fctkm.server.services.GroupService;
import ru.omsu.fctkm.server.services.StudentService;
import ru.omsu.fctkm.server.validators.primitive.IdValidator;
import ru.omsu.fctkm.server.validators.primitive.StringValidator;
import ru.omsu.fctkm.server.validators.requests.AddGroupValidator;
import ru.omsu.fctkm.server.validators.requests.AddStudentValidator;
import ru.omsu.fctkm.server.validators.requests.EditGroupValidator;
import ru.omsu.fctkm.server.validators.requests.EditStudentValidator;
import ru.omsu.fctkm.server.validators.requests.IdRequestValidator;

import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;

public class Server {
    private static final ObjectMapper JSON = JsonMapper.builder()
            .visibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.NONE)
            .visibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY)
            .disable(MapperFeature.ALLOW_COERCION_OF_SCALARS)
            .disable(DeserializationFeature.ACCEPT_FLOAT_AS_INT)
            .enable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES)
            .enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)
            .enable(DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY)
            .withCoercionConfig(LogicalType.Textual, config -> config
                    .setCoercion(CoercionInputShape.Integer, CoercionAction.Fail)
                    .setCoercion(CoercionInputShape.Float, CoercionAction.Fail)
                    .setCoercion(CoercionInputShape.Boolean, CoercionAction.Fail))
            .addMixIn(IdRequest.class, IdRequestJson.class)
            .addMixIn(AddGroupRequest.class, AddGroupRequestJson.class)
            .addMixIn(EditGroupRequest.class, EditGroupRequestJson.class)
            .addMixIn(AddStudentRequest.class, AddStudentRequestJson.class)
            .addMixIn(EditStudentRequest.class, EditStudentRequestJson.class)
            .build();

    private final Map<String, Endpoint> endpoints = new HashMap<>();

    public Server() {
        DataBase dataBase = new DataBase();
        GroupRepository groups = groupRepository(dataBase);
        StudentRepository students = studentRepository(dataBase);
        IdRequestValidator ids = new IdRequestValidator(new IdValidator());
        StringValidator strings = new StringValidator() {
            @Override
            public void isNotTooLong(String value, List<String> errors, int maxLength) {
                if (value != null) {
                    super.isNotTooLong(value, errors, maxLength);
                }
            }
        };

        GroupEntityconvertor groupEntities = new GroupEntityconvertor();
        GroupRequestConvertor groupRequests = new GroupRequestConvertor();
        AddGroupValidator addGroups = new AddGroupValidator(strings);
        AddStudentValidator addStudents = new AddStudentValidator(strings);

        GroupService groupService = new GroupService(groups, groupEntities, groupRequests, ids,
                addGroups, new EditGroupValidator(strings)) {
            @Override
            public IdResponse addStudentGroup(AddGroupRequest request) {
                validate(addGroups.validator(request), Errors.ADD_GROUP_FAILED_VALIDATION_ERROR);
                return new IdResponse(groups.add(groupRequests.ToEntity(request)));
            }
        };

        StudentService studentService = new StudentService(students, groups, new StudentEntityConvertor(),
                new StudentRequestConvertor(), groupEntities, ids, addStudents, new EditStudentValidator(strings)) {
            @Override
            public IdResponse addStudent(AddStudentRequest request) {
                Errors error = Errors.ADD_STUDENT_FAILED_VALIDATION_ERROR;
                validate(addStudents.validator(request), error);
                StudentStatus status = studentStatus(request.getStatus(), error);
                groups.getById(request.getGroupId());

                long now = Instant.now().toEpochMilli();
                StudentEntity student = new StudentEntity(null, request.getLastName(), request.getFirstName(),
                        request.getMiddleName(), status, request.getGroupId(), now, now);
                return new IdResponse(students.add(student));
            }

            @Override
            public IdResponse editStudent(EditStudentRequest request) {
                studentStatus(request.getStatus(), Errors.EDIT_STUDENT_FAILED_VALIDATION_ERROR);
                groups.getById(request.getGroupId());
                return super.editStudent(request);
            }
        };

        GroupController groupController = new GroupController() {
            @Override
            public ResponseEntity<APIResponse<Void>> deleteStudentGroup(IdRequest request) {
                groupService.deleteStudentGroup(request);
                return super.deleteStudentGroup(request);
            }
        };
        StudentController studentController = new StudentController() {
            @Override
            public ResponseEntity<APIResponse<Void>> deleteStudent(IdRequest request) {
                studentService.deleteStudent(request);
                return super.deleteStudent(request);
            }
        };

        connectService(GroupController.class, groupController, "groupService", groupService);
        connectService(StudentController.class, studentController, "studentService", studentService);

        endpoints.put("/getStudentGroups", body -> groupController.getStudentGroups());
        register("/getStudentGroupById", IdRequest.class, groupController::getStudentById);
        register("/addStudentGroup", AddGroupRequest.class, groupController::addStudentGroup);
        register("/editStudentGroup", EditGroupRequest.class, groupController::editStudentGroup);
        register("/deleteStudentGroup", IdRequest.class, groupController::deleteStudentGroup);

        register("/getStudentsByGroup", IdRequest.class, studentController::getStudentsByGroup);
        register("/getStudentById", IdRequest.class, studentController::getStudentById);
        register("/addStudent", AddStudentRequest.class, studentController::addStudent);
        register("/editStudent", EditStudentRequest.class, studentController::editStudent);
        register("/deleteStudent", IdRequest.class, studentController::deleteStudent);
    }

    private <T> void register(String path, Class<T> requestType, Function<T, ResponseEntity<?>> action) {
        endpoints.put(path, body -> action.apply(JSON.treeToValue(body, requestType)));
    }

    public synchronized String accept(String request) {
        if (request == null) {
            return badRequest();
        }

        String[] parts = request.strip().split("\\s+", 2);
        if (parts.length != 2 || !parts[0].startsWith("/")) {
            return badRequest();
        }

        Endpoint endpoint = endpoints.get(parts[0]);
        if (endpoint == null) {
            return notFound();
        }

        try {
            JsonNode body = JSON.readTree(parts[1]);
            if (body == null || !body.isObject()) {
                return badRequest();
            }
            return serialize(endpoint.handle(body));
        } catch (JsonProcessingException e) {
            return badRequest();
        } catch (ValidationException e) {
            return error(HTTP_CODE.UNPROCESSIBLE_ENTITY, e.getCode(), "Validation failed", e.getDetails());
        } catch (ServerException e) {
            if (e.getCode() == Errors.NOT_FOUND.getCode()) {
                return notFound();
            }
            return internalError();
        } catch (RuntimeException e) {
            return internalError();
        }
    }

    private static String serialize(ResponseEntity<?> response) {
        JsonNode envelope = JSON.valueToTree(response);
        HTTP_CODE status = HTTP_CODE.valueOf(envelope.path("httpCode").asText());
        return response(status, envelope.path("apiResponse").get("response")).toString();
    }

    private static ObjectNode response(HTTP_CODE status, JsonNode body) {
        ObjectNode envelope = JSON.createObjectNode();
        envelope.put("httpStatusCode", status.getCode());
        envelope.set("body", body);
        return envelope;
    }

    private static String error(HTTP_CODE status, int code, String message, List<String> details) {
        ObjectNode body = JSON.createObjectNode();
        body.put("errorCode", code);
        body.put("errorMessage", message);
        if (details != null && !details.isEmpty()) {
            body.set("details", JSON.valueToTree(details));
        }
        return response(status, body).toString();
    }

    private static String badRequest() {
        return error(HTTP_CODE.BAD_REQUEST, Errors.BAD_REQUEST_FORMAT.getCode(), "Bad request", null);
    }

    private static String notFound() {
        return error(HTTP_CODE.NOT_FOUD_EROR, Errors.NOT_FOUND.getCode(), "Not found", null);
    }

    private static String internalError() {
        return error(HTTP_CODE.ITERNAL_SERVER_ERROR, Errors.ITERNAL_SERVER_ERROR.getCode(),
                "Internal server error", null);
    }

    private static void validate(List<String> details, Errors error) {
        if (!details.isEmpty()) {
            throw new ValidationException("Validation failed", error.getCode(), details);
        }
    }

    private static StudentStatus studentStatus(String status, Errors error) {
        try {
            return StudentStatus.valueOf(status);
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new ValidationException("Validation failed", error.getCode(),
                    List.of("status must be ACTIVE or VACATIONS"));
        }
    }

    private static <T> T requireFound(T entity) {
        if (entity == null) {
            throw new ServerException("Not found", Errors.NOT_FOUND.getCode());
        }
        return entity;
    }

    private static GroupRepository groupRepository(DataBase dataBase) {
        return new GroupRepository(dataBase) {
            @Override
            public long add(GroupEntity group) {
                long id = dataBase.nextGroupId();
                dataBase.getGroups().put(id,
                        new GroupEntity(id, group.getName(), group.getCreatedAt(), group.getUpdatedAt()));
                return id;
            }

            @Override
            public GroupEntity getById(long id) {
                return requireFound(super.getById(id));
            }

            @Override
            public void delete(long id) {
                getById(id);
                super.delete(id);
            }
        };
    }

    private static StudentRepository studentRepository(DataBase dataBase) {
        return new StudentRepository(dataBase) {
            @Override
            public long add(StudentEntity student) {
                long id = dataBase.nextStudentId();
                dataBase.getStudents().put(id, new StudentEntity(id, student.getLastName(), student.getFirstName(),
                        student.getMiddleName(), student.getStatus(), student.getGroupId(),
                        student.getCreatedAt(), student.getUpdatedAt()));
                return id;
            }

            @Override
            public StudentEntity getById(long id) {
                return requireFound(super.getById(id));
            }

            @Override
            public List<StudentEntity> getByGroupId(long id) {
                return super.getByGroupId(id).stream()
                        .filter(student -> student.getGroupId() == id)
                        .toList();
            }

            @Override
            public void delete(long id) {
                getById(id);
                super.delete(id);
            }
        };
    }

    private static void connectService(Class<?> type, Object controller, String fieldName, Object service) {
        // The controllers expose neither a service constructor nor a setter.
        try {
            Field field = type.getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(controller, service);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot connect " + type.getSimpleName() + " to its service", e);
        }
    }

    public static void run() {
        Server server = new Server();
        Charset charset = System.console() == null ? StandardCharsets.UTF_8 : System.console().charset();
        Scanner input = new Scanner(System.in, charset);
        PrintWriter output = new PrintWriter(System.out, true, charset);
        while (input.hasNextLine()) {
            output.println(server.accept(input.nextLine()));
        }
    }

    public static void main(String[] args) {
        run();
    }

    // The request classes have parameterized constructors and no JSON annotations.
    private abstract static class IdRequestJson {
        @JsonCreator
        IdRequestJson(@JsonProperty("id") long id) {}
    }

    private abstract static class AddGroupRequestJson {
        @JsonCreator
        AddGroupRequestJson(@JsonProperty("name") String name) {}
    }

    private abstract static class EditGroupRequestJson {
        @JsonCreator
        EditGroupRequestJson(@JsonProperty("id") long id, @JsonProperty("name") String name) {}
    }

    private abstract static class AddStudentRequestJson {
        @JsonCreator
        AddStudentRequestJson(@JsonProperty("firstName") String firstName,
                              @JsonProperty("middleName") String middleName,
                              @JsonProperty("lastName") String lastName,
                              @JsonProperty("groupId") long groupId,
                              @JsonProperty("status") String status) {}
    }

    private abstract static class EditStudentRequestJson {
        @JsonCreator
        EditStudentRequestJson(@JsonProperty("id") long id,
                               @JsonProperty("firstName") String firstName,
                               @JsonProperty("middleName") String middleName,
                               @JsonProperty("lastName") String lastName,
                               @JsonProperty("groupId") long groupId,
                               @JsonProperty("status") String status) {}
    }

    @FunctionalInterface
    private interface Endpoint {
        ResponseEntity<?> handle(JsonNode body) throws JsonProcessingException;
    }
}

