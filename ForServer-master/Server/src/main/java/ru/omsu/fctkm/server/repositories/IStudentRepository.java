package ru.omsu.fctkm.server.repositories;

import ru.omsu.fctkm.server.RepositoryException;
import ru.omsu.fctkm.server.entities.StudentEntity;

import java.util.List;

public interface IStudentRepository {
    long add(StudentEntity studentEntity);
    void update(StudentEntity studentEntity) throws RepositoryException;
    void delete(long id);
    StudentEntity getById(long id);
    List<StudentEntity> getByGroupId(long groupId);
}
