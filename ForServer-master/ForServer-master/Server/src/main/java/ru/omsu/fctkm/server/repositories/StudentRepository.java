package ru.omsu.fctkm.server.repositories;

import ru.omsu.fctkm.server.DataBase;
import ru.omsu.fctkm.server.RepositoryException;
import ru.omsu.fctkm.server.entities.StudentEntity;

import java.util.ArrayList;
import java.util.List;

public class StudentRepository implements IStudentRepository {
    private DataBase dataBase;

    public StudentRepository(DataBase dataBase) {
        this.dataBase = dataBase;
    }

    @Override
    public long add(StudentEntity studentEntity) {
        long id = dataBase.nextGroupId();
        dataBase.getStudents().put(id, studentEntity);
        return id;
    }

    @Override
    public void update(StudentEntity studentEntity) throws RepositoryException {
        if(!dataBase.getStudents().containsKey(studentEntity.getId())){
            throw new RepositoryException("Entity with this id is not found");
        }
        dataBase.getStudents().put(studentEntity.getId(), studentEntity);
    }

    @Override
    public void delete(long id) {
        dataBase.getStudents().remove(id);
    }

    @Override
    public StudentEntity getById(long id) {
        return dataBase.getStudents().get(id);
    }

    @Override
    public List<StudentEntity> getByGroupId(long id) {
        return new ArrayList<>(dataBase.getStudents().values());
    }
}
