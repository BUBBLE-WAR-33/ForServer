package ru.omsu.fctkm.server.requests.student;

public class EditStudentRequest {
    private long id;
    private String firstName;
    private String middleName;
    private String lastName;
    private long groupId;
    private String status;

    public EditStudentRequest(long id, String firstName, String middleName, String lastName, long groupId, String status) {
        this.id = id;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.groupId = groupId;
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

    public long getGroupId() {
        return groupId;
    }

    public String getStatus() {
        return status;
    }
}
