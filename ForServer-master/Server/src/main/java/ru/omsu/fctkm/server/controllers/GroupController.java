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

    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }

    public ResponseEntity<APIResponse<List<GroupResponse>>> getStudentGroups() {
        try{
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(true, groupService.getStudentGroups()), HTTP_CODE.OK);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false, groupService.getStudentGroups()), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<List<GroupResponse>>(false, groupService.getStudentGroups()), HTTP_CODE.NOT_FOUND_ERROR);
        }
    }

    public ResponseEntity<APIResponse<GroupResponse>> getStudentById(IdRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<GroupResponse>(true, groupService.getStudentById(request)), HTTP_CODE.OK);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<GroupResponse>(false, groupService.getStudentById(request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<GroupResponse>(false, groupService.getStudentById(request)), HTTP_CODE.NOT_FOUND_ERROR);
        }
    }

    public ResponseEntity<APIResponse<IdResponse>> addStudentGroup(AddGroupRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<IdResponse>(true, groupService.addStudentGroup(request)), HTTP_CODE.OK);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<IdResponse>(false, groupService.addStudentGroup(request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<IdResponse>(false, groupService.addStudentGroup(request)), HTTP_CODE.NOT_FOUND_ERROR);
        }
    }

    public ResponseEntity<APIResponse<IdResponse>> editStudentGroup(EditGroupRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<IdResponse>(true, groupService.editStudentGroup(request)), HTTP_CODE.OK);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<IdResponse>(false, groupService.editStudentGroup(request)), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<IdResponse>(false, groupService.editStudentGroup(request)), HTTP_CODE.NOT_FOUND_ERROR);
        }
    }

    public ResponseEntity<APIResponse<Void>> deleteStudentGroup(IdRequest request) {
        try{
            return new ResponseEntity<>(new APIResponse<>(true), HTTP_CODE.OK);
        } catch (ServerException e) {
            return new ResponseEntity<>(new APIResponse<>(false), HTTP_CODE.ITERNAL_SERVER_ERROR);
        } catch (Exception e) {
            return new ResponseEntity<>(new APIResponse<>(false), HTTP_CODE.NOT_FOUND_ERROR);
        }
    }
}
