package ru.omsu.fctkm.server.repositories;

import ru.omsu.fctkm.server.DataBase;
import ru.omsu.fctkm.server.RepositoryException;
import ru.omsu.fctkm.server.entities.GroupEntity;

import java.util.ArrayList;
import java.util.List;

public class GroupRepository implements IGroupRepository{
    private DataBase dataBase;

    public GroupRepository(DataBase dataBase) {
        this.dataBase = dataBase;
    }

    @Override
    public long add(GroupEntity groupEntity) {
        long id = dataBase.nextGroupId();
        dataBase.getGroups().put(id, groupEntity);
        return id;
    }

    @Override
    public void update(GroupEntity groupEntity) throws RepositoryException {
        if(!dataBase.getGroups().containsKey(groupEntity.getId())){
            throw new RepositoryException("Entity with this id is not found");
        }
        dataBase.getGroups().put(groupEntity.getId(), groupEntity);
    }

    @Override
    public void delete(long id) {
        dataBase.getGroups().remove(id);
    }

    @Override
    public GroupEntity getById(long id) {
        return dataBase.getGroups().get(id);
    }

    @Override
    public List<GroupEntity> getAll() {
        return new ArrayList<>(dataBase.getGroups().values());
    }
}
