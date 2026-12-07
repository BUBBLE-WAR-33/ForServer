package ru.omsu.fctkm.server;

import ru.omsu.fctkm.server.entities.GroupEntity;
import ru.omsu.fctkm.server.entities.StudentEntity;

import java.util.HashMap;
import java.util.Map;

public class DataBase {
    private Map<Long, StudentEntity> students;
    private Map<Long, GroupEntity> groups;
    private long lastStudentId;
    private long lastGroupId;

    public DataBase() {
        this.students = new HashMap<>();
        this.groups = new HashMap<>();
    }

    public Map<Long, StudentEntity> getStudents() {
        return students;
    }

    public Map<Long, GroupEntity> getGroups() {
        return groups;
    }
    public long nextStudentId() {
        return ++lastStudentId;
    }
    public long nextGroupId() {
        return ++lastGroupId;
    }
}
