package ru.omsu.fctkm.server.controllers;

import ru.omsu.fctkm.server.HTTP_CODE;
import ru.omsu.fctkm.server.ServerException;
import ru.omsu.fctkm.server.ValidationException;
import ru.omsu.fctkm.server.requests.IdRequest;
import ru.omsu.fctkm.server.requests.student.AddStudentRequest;
import ru.omsu.fctkm.server.requests.student.EditStudentRequest;
import ru.omsu.fctkm.server.responses.APIResponse;
import ru.omsu.fctkm.server.responses.IdResponse;
import ru.omsu.fctkm.server.responses.ResponseEntity;
import ru.omsu.fctkm.server.responses.StudentResponse;
import ru.omsu.fctkm.server.services.StudentService;

import java.util.List;

public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    public ResponseEntity<APIResponse<List<StudentResponse>>> getStudentsByGroup(IdRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(true, studentService.getStudentsByGroup(request)), HTTP_CODE.OK);
        } catch (ValidationException e) {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, studentService.getStudentsByGroup(request)), HTTP_CODE.UNPROCESSIBLE_ENTITY);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, studentService.getStudentsByGroup(request)), HTTP_CODE.UNPROCESSIBLE_ENTITY);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, studentService.getStudentsByGroup(request)), HTTP_CODE.NOT_FOUND_ERROR);
        }
    }

    public ResponseEntity<APIResponse<StudentResponse>> getStudentById(IdRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<StudentResponse>(true, studentService.getStudentById(request)), HTTP_CODE.OK);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<StudentResponse>(false, studentService.getStudentById(request)), HTTP_CODE.UNPROCESSIBLE_ENTITY);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<StudentResponse>(false, studentService.getStudentById(request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<APIResponse<IdResponse>> addStudent(AddStudentRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<IdResponse>(true, studentService.addStudent(request)), HTTP_CODE.OK);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<IdResponse>(false, studentService.addStudent(request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<IdResponse>(false, studentService.addStudent(request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<APIResponse<IdResponse>> editStudent(EditStudentRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<IdResponse>(true, studentService.editStudent(request)), HTTP_CODE.OK);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<IdResponse>(false, studentService.editStudent(request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<IdResponse>(false, studentService.editStudent(request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<APIResponse<Void>> deleteStudent(IdRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<>(true), HTTP_CODE.OK);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<>(false), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<>(false), HTTP_CODE.NOT_FOUND_ERROR);
        }
    }
}
