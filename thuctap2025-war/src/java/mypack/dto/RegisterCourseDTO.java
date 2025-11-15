// Dtos/RegisterCourseDTO.java
package mypack.dto;

import java.util.Date;

public class RegisterCourseDTO {
    private Integer courseId;
    private Integer classId;
    private Integer userId;
    private Integer paymentId;
    private Boolean status;
    private Date enrollDate;

    // Constructor
    public RegisterCourseDTO() {}
    
    public RegisterCourseDTO(Integer courseId, Integer classId, Integer userId, Integer paymentId, Boolean status, Date enrollDate) {
        this.courseId = courseId;
        this.classId = classId;
        this.userId = userId;
        this.paymentId = paymentId;
        this.status = status;
        this.enrollDate = enrollDate;
    }

    // Getters & Setters
    public Integer getCourseId() { return courseId; }
    public void setCourseId(Integer courseId) { this.courseId = courseId; }

    public Integer getClassId() { return classId; }
    public void setClassId(Integer classId) { this.classId = classId; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public Integer getPaymentId() { return paymentId; }
    public void setPaymentId(Integer paymentId) { this.paymentId = paymentId; }

    public Boolean getStatus() { return status; }
    public void setStatus(Boolean status) { this.status = status; }

    public Date getEnrollDate() { return enrollDate; }
    public void setEnrollDate(Date enrollDate) { this.enrollDate = enrollDate; }
}