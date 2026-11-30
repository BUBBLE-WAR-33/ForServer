package ru.omsu.fctkm.server.repositories;

import ru.omsu.fctkm.server.RepositoryException;
import ru.omsu.fctkm.server.entities.GroupEntity;

import java.util.List;

public interface IGroupRepository {
    long add(GroupEntity groupEntity);
    void update(GroupEntity groupEntity) throws RepositoryException;
    void delete(long id);
    GroupEntity getById(long id);
    List<GroupEntity> getAll();
}
