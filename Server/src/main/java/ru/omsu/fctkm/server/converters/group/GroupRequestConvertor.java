package ru.omsu.fctkm.server.converters.group;

import ru.omsu.fctkm.server.entities.GroupEntity;
import ru.omsu.fctkm.server.requests.group.AddGroupRequest;
import ru.omsu.fctkm.server.requests.group.EditGroupRequest;

import java.time.ZoneId;
import java.time.ZonedDateTime;

public class GroupRequestConvertor {
    public GroupEntity ToEntity(AddGroupRequest addGroupRequest){
        long timeNow = ZonedDateTime.now(ZoneId.of("UTC")).toInstant().toEpochMilli();
        return new GroupEntity(null, addGroupRequest.getName(), timeNow, timeNow);
    }

    public GroupEntity ToEntity(EditGroupRequest editGroupRequest, long createdAt){
        long timeNow = ZonedDateTime.now(ZoneId.of("UTC")).toInstant().toEpochMilli();
        return new GroupEntity(editGroupRequest.getId(), editGroupRequest.getName(), createdAt, timeNow);
    }
}
