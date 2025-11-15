/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.entity;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Objects;

/**
 * Composite Primary Key cho bảng ParentChild
 * Dùng Integer thay vì int để tránh lỗi khi ID chưa gán
 */
@Embeddable
public class ParentChildPK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Column(name = "Parent_ID")
    private Integer parentID;

    @Basic(optional = false)
    @NotNull
    @Column(name = "Student_ID")
    private Integer studentID;

    // === CONSTRUCTORS ===
    public ParentChildPK() {
    }

    public ParentChildPK(Integer parentID, Integer studentID) {
        this.parentID = parentID;
        this.studentID = studentID;
    }

    // === GETTERS & SETTERS ===
    public Integer getParentID() {
        return parentID;
    }

    public void setParentID(Integer parentID) {
        this.parentID = parentID;
    }

    public Integer getStudentID() {
        return studentID;
    }

    public void setStudentID(Integer studentID) {
        this.studentID = studentID;
    }

    // === equals() & hashCode() – DỰA TRÊN Objects (AN TOÀN VỚI NULL) ===
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ParentChildPK)) return false;
        ParentChildPK that = (ParentChildPK) o;
        return Objects.equals(parentID, that.parentID) &&
               Objects.equals(studentID, that.studentID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(parentID, studentID);
    }

    // === toString() ===
    @Override
    public String toString() {
        return "ParentChildPK[ parentID=" + parentID + ", studentID=" + studentID + " ]";
    }
}