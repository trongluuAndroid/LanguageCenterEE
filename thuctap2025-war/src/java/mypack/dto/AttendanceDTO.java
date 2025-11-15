// src/main/java/mypack/dto/AttendanceDTO.java
package mypack.dto;



public class AttendanceDTO {
    private Integer classID;
    private Integer userID;
    private String sessionDate;  // "2025-01-15T00:00:00.000"
    private Boolean isPresent;

    // Constructor
    public AttendanceDTO() {}

    // Getters & Setters
    public Integer getClassID() { return classID; }
    public void setClassID(Integer classID) { this.classID = classID; }

    public Integer getUserID() { return userID; }
    public void setUserID(Integer userID) { this.userID = userID; }

    public String getSessionDate() { return sessionDate; }
    public void setSessionDate(String sessionDate) { this.sessionDate = sessionDate; }

    public Boolean getIsPresent() { return isPresent; }
    public void setIsPresent(Boolean isPresent) { this.isPresent = isPresent; }
}