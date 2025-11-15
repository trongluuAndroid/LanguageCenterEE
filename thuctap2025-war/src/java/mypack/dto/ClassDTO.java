/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.dto;

import java.io.Serializable;

/**
 * DTO cho thông tin lớp học (Class) – dùng để trả về JSON trong API.
 *
 * @author Windows
 */
public class ClassDTO implements Serializable {

    private int classID;
    private String className;
    private int courseID;
    private String courseName;
    private int roomClassID;
    private String roomClassName;
    private String capacity;      // <-- String để hiển thị
    private String schedule;
    private String status;

    // ---------- Constructors ----------
    public ClassDTO() {}

    public ClassDTO(int classID, String className, int courseID, String courseName,
                    int roomClassID, String roomClassName, String capacity,
                    String schedule, String status) {
        this.classID = classID;
        this.className = className;
        this.courseID = courseID;
        this.courseName = courseName;
        this.roomClassID = roomClassID;
        this.roomClassName = roomClassName;
        this.capacity = capacity;
        this.schedule = schedule;
        this.status = status;
    }

    // ---------- Getters / Setters ----------
    public int getClassID()               { return classID; }
    public void setClassID(int classID)   { this.classID = classID; }

    public String getClassName()          { return className; }
    public void setClassName(String className) { this.className = className; }

    public int getCourseID()              { return courseID; }
    public void setCourseID(int courseID) { this.courseID = courseID; }

    public String getCourseName()         { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public int getRoomClassID()           { return roomClassID; }
    public void setRoomClassID(int roomClassID) { this.roomClassID = roomClassID; }

    public String getRoomClassName()      { return roomClassName; }
    public void setRoomClassName(String roomClassName) { this.roomClassName = roomClassName; }

    public String getCapacity()           { return capacity; }
    public void setCapacity(String capacity) { this.capacity = capacity; }

    public String getSchedule()           { return schedule; }
    public void setSchedule(String schedule) { this.schedule = schedule; }

    public String getStatus()             { return status; }
    public void setStatus(String status)  { this.status = status; }

    @Override
    public String toString() {
        return "ClassDTO{" +
                "classID=" + classID +
                ", className='" + className + '\'' +
                ", courseID=" + courseID +
                ", courseName='" + courseName + '\'' +
                ", roomClassID=" + roomClassID +
                ", roomClassName='" + roomClassName + '\'' +
                ", capacity='" + capacity + '\'' +
                ", schedule='" + schedule + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}