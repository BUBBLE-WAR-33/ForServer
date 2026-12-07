package ru.omsu.fctkm.server.converters.student;

import ru.omsu.fctkm.server.entities.StudentEntity;
import ru.omsu.fctkm.server.entities.StudentStatus;
import ru.omsu.fctkm.server.requests.student.AddStudentRequest;
import ru.omsu.fctkm.server.requests.student.EditStudentRequest;

import java.time.ZoneId;
import java.time.ZonedDateTime;

public class StudentRequestConvertor {
    public StudentRequestConvertor() {}

    public StudentEntity toEntity(AddStudentRequest addStudentRequest){
        long timeNow = ZonedDateTime.now(ZoneId.of("UTC")).toInstant().toEpochMilli();
        return new StudentEntity(null, addStudentRequest.getLastName(), addStudentRequest.getFirstName(), addStudentRequest.getMiddleName(), StudentStatus.valueof(addStudentRequest.getStatus()), addStudentRequest.getGroupId(), timeNow, timeNow);
    }

    public StudentEntity toEntity(EditStudentRequest editStudentRequest, long createdAt){
        long timeNow = ZonedDateTime.now(ZoneId.of("UTC")).toInstant().toEpochMilli();

        return new StudentEntity(editStudentRequest.getId(),
                editStudentRequest.getLastName(),
                editStudentRequest.getFirstName(),
                editStudentRequest.getMiddleName(),
                StudentStatus.valueOf(editStudentRequest.getStatus()),
                editStudentRequest.getGroupId(),
                createdAt,
                timeNow);
    }
}
