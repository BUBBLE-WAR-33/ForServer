package ru.omsu.fctkm.server.requests.student;

public class AddStudentRequest {
    private String firstName;
    private String middleName;
    private String lastName;
    private long groupId;
    private String status;

    public AddStudentRequest(String firstName, String middleName, String lastName, long groupId, String status) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.groupId = groupId;
        this.status = status;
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
