package ru.omsu.fctkm.server.converters.group;

import ru.omsu.fctkm.server.entities.GroupEntity;
import ru.omsu.fctkm.server.responses.GroupResponse;

public class GroupEntityconvertor {

    public GroupResponse toResponse(GroupEntity groupEntity){
        return new GroupResponse(groupEntity.getId(), groupEntity.getName());
    }
}
