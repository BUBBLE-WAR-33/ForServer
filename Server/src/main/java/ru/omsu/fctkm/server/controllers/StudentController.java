package ru.omsu.fctkm.server.controllers;

import ru.omsu.fctkm.server.HTTP_CODE;
import ru.omsu.fctkm.server.ServerException;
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

    public ResponseEntity<APIResponse<List<StudentResponse>>> getStudentsByGroup(IdRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(true, getStudentsByGroup(IdRequest request)), HTTP_CODE.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, getStudentsByGroup(IdRequest request)), HTTP_CODE.NOT_FOUD_EROR);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, getStudentsByGroup(IdRequest request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } finally {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, getStudentsByGroup(IdRequest request)), HTTP_CODE.UNKNOW_ERROR);
        }
    }

    public ResponseEntity<APIResponse<StudentResponse>> getStudentById(IdRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(true, getStudentById(IdRequest request)), HTTP_CODE.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, getStudentById(IdRequest request)), HTTP_CODE.NOT_FOUD_EROR);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, getStudentById(IdRequest request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } finally {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, getStudentById(IdRequest request)), HTTP_CODE.UNKNOW_ERROR);
        }
    }

    public ResponseEntity<APIResponse<IdResponse>> addStudent(AddStudentRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(true, addStudent(AddStudentRequest request)), HTTP_CODE.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, addStudent(AddStudentRequest request)), HTTP_CODE.NOT_FOUD_EROR);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, addStudent(AddStudentRequest request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } finally {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, addStudent(AddStudentRequest request)), HTTP_CODE.UNKNOW_ERROR);
        }
    }

    public ResponseEntity<APIResponse<IdResponse>> editStudent(EditStudentRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(true, editStudent(EditStudentRequest request)), HTTP_CODE.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, editStudent(EditStudentRequest request)), HTTP_CODE.NOT_FOUD_EROR);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, editStudent(EditStudentRequest request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } finally {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, editStudent(EditStudentRequest request)), HTTP_CODE.UNKNOW_ERROR);
        }
    }

    public ResponseEntity<APIResponse<>> deleteStudent(IdRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(true, deleteStudent(IdRequest request)), HTTP_CODE.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, deleteStudent(IdRequest request)), HTTP_CODE.NOT_FOUD_EROR);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, deleteStudent(IdRequest request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } finally {
            return new ResponseEntity<>(new APIResponse<List<StudentResponse>>(false, deleteStudent(IdRequest request)), HTTP_CODE.UNKNOW_ERROR);
        }
    }
}
