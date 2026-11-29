package ru.omsu.fctkm.server.entities;

import ru.omsu.fctkm.server.responses.GroupResponse;

import java.util.Objects;

public class StudentEntity {
    private Long id;
    private String lastName;
    private String firstName;
    private String middleName;
    private StudentStatus status;
    private long groupId;
    private long createdAt;
    private long updatedAt;

    public StudentEntity(Long id, String lastName, String firstName, String middleName, StudentStatus status, long groupId, long createdAt, long updatedAt) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.status = status;
        this.groupId = groupId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public long getGroupId() {
        return groupId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public StudentStatus getStatus() {
        return status;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public long getUpdatedAt() {
        return updatedAt;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setGroupId(long groupId) {
        this.groupId = groupId;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        StudentEntity that = (StudentEntity) o;
        return id == that.id && groupId == that.groupId && createdAt == that.createdAt && updatedAt == that.updatedAt && Objects.equals(lastName, that.lastName) && Objects.equals(firstName, that.firstName) && Objects.equals(middleName, that.middleName) && status == that.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, lastName, firstName, middleName, status, groupId, createdAt, updatedAt);
    }
}
