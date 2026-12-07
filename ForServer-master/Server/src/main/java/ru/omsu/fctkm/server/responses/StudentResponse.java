package ru.omsu.fctkm.server.responses;

import ru.omsu.fctkm.server.entities.StudentStatus;

public class StudentResponse {
    private long id;
    private String firstName;
    private String middleName;
    private String lastName;
    private GroupResponse group;
    private StudentStatus status;

    public StudentResponse(long id, String firstName, String middleName, String lastName, GroupResponse group, StudentStatus status) {
        this.id = id;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.group = group;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public GroupResponse getGroup() {
        return group;
    }

    public StudentStatus getStatus() {
        return status;
    }
}
