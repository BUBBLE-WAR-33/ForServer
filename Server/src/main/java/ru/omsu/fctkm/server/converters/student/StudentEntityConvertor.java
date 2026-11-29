package ru.omsu.fctkm.server.converters.student;

import ru.omsu.fctkm.server.entities.StudentEntity;
import ru.omsu.fctkm.server.responses.GroupResponse;
import ru.omsu.fctkm.server.responses.StudentResponse;

public class StudentEntityConvertor {
    public StudentResponse ToResponse(StudentEntity studentEntity, GroupResponse groupResponse){
        return new StudentResponse(studentEntity.getId(), studentEntity.getFirstName(), studentEntity.getMiddleName(), studentEntity.getLastName(), groupResponse, studentEntity.getStatus());
    }
}
