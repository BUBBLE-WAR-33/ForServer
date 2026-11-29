package ru.omsu.fctkm.server.controllers;

import ru.omsu.fctkm.server.HTTP_CODE;
import ru.omsu.fctkm.server.ServerException;
import ru.omsu.fctkm.server.requests.IdRequest;
import ru.omsu.fctkm.server.requests.group.AddGroupRequest;
import ru.omsu.fctkm.server.requests.group.EditGroupRequest;
import ru.omsu.fctkm.server.responses.APIResponse;
import ru.omsu.fctkm.server.responses.GroupResponse;
import ru.omsu.fctkm.server.responses.IdResponse;
import ru.omsu.fctkm.server.responses.ResponseEntity;
import ru.omsu.fctkm.server.services.GroupService;

import java.util.List;

public class GroupController {
    private GroupService groupService;

    public ResponseEntity<APIResponse<List<GroupResponse>>> getStudentGroups() {
        try{
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(true, groupService.getStudentGroups()), HTTP_CODE.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false, groupService.getStudentGroups()), HTTP_CODE.NOT_FOUD_EROR);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false, groupService.getStudentGroups()), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } finally {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false, groupService.getStudentGroups()), HTTP_CODE.UNKNOW_ERROR);
        }
    }

    public ResponseEntity<APIResponse<GroupResponse>> getStudentById(IdRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(true, groupService.getStudentById(request)), HTTP_CODE.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false, groupService.getStudentById(request)), HTTP_CODE.NOT_FOUD_EROR);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false, groupService.getStudentById(request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } finally {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false, groupService.getStudentById(request)), HTTP_CODE.UNKNOW_ERROR);
        }
    }

    public ResponseEntity<APIResponse<IdResponse>> addStudentGroup(AddGroupRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(true, groupService.addStudentGroup(request)), HTTP_CODE.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false, groupService.addStudentGroup(request)), HTTP_CODE.NOT_FOUD_EROR);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false, groupService.addStudentGroup(request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } finally {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false, groupService.addStudentGroup(request)), HTTP_CODE.UNKNOW_ERROR);
        }
    }

    public ResponseEntity<APIResponse<IdResponse>> editStudentGroup(EditGroupRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(true, groupService.editStudentGroup(request)), HTTP_CODE.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false, groupService.editStudentGroup(request)), HTTP_CODE.NOT_FOUD_EROR);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false, groupService.editStudentGroup(request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } finally {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false, groupService.editStudentGroup(request)), HTTP_CODE.UNKNOW_ERROR);
        }
    }

    public ResponseEntity<APIResponse<>> deleteStudentGroup(IdRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(true), HTTP_CODE.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false), HTTP_CODE.NOT_FOUD_EROR);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } finally {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false), HTTP_CODE.UNKNOW_ERROR);
        }
    }
}
