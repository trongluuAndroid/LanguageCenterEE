/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.entity;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Windows
 */
@Entity
@Table(name = "Register_Course")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "RegisterCourse.findAll", query = "SELECT r FROM RegisterCourse r"),
    @NamedQuery(name = "RegisterCourse.findByRcId", query = "SELECT r FROM RegisterCourse r WHERE r.rcId = :rcId"),
    @NamedQuery(name = "RegisterCourse.findByPaymentID", query = "SELECT r FROM RegisterCourse r WHERE r.paymentID = :paymentID"),
    @NamedQuery(name = "RegisterCourse.findByStatus", query = "SELECT r FROM RegisterCourse r WHERE r.status = :status"),
    @NamedQuery(name = "RegisterCourse.findByEnrollDate", query = "SELECT r FROM RegisterCourse r WHERE r.enrollDate = :enrollDate")})
public class RegisterCourse implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "RC_ID")
    private Integer rcId;
    @Column(name = "Payment_ID")
    private Integer paymentID;
    @Size(max = 50)
    @Column(name = "Status")
    private String status;
    @Column(name = "EnrollDate")
    @Temporal(TemporalType.DATE)
    private Date enrollDate;
    @JoinColumn(name = "Class_ID", referencedColumnName = "Class_ID")
    @JsonbTransient
    @ManyToOne
    private Class classID;
    @JoinColumn(name = "Course_ID", referencedColumnName = "Course_ID")
    @JsonbTransient
    @ManyToOne
    private Courses courseID;
    @JoinColumn(name = "User_ID", referencedColumnName = "User_ID")
    @JsonbTransient
    @ManyToOne
    private User userID;

    public RegisterCourse() {
    }

    public RegisterCourse(Integer rcId) {
        this.rcId = rcId;
    }

    public Integer getRcId() {
        return rcId;
    }

    public void setRcId(Integer rcId) {
        this.rcId = rcId;
    }

    public Integer getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(Integer paymentID) {
        this.paymentID = paymentID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getEnrollDate() {
        return enrollDate;
    }

    public void setEnrollDate(Date enrollDate) {
        this.enrollDate = enrollDate;
    }

    public Class getClassID() {
        return classID;
    }

    public void setClassID(Class classID) {
        this.classID = classID;
    }

    public Courses getCourseID() {
        return courseID;
    }

    public void setCourseID(Courses courseID) {
        this.courseID = courseID;
    }

    public User getUserID() {
        return userID;
    }

    public void setUserID(User userID) {
        this.userID = userID;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (rcId != null ? rcId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RegisterCourse)) {
            return false;
        }
        RegisterCourse other = (RegisterCourse) object;
        if ((this.rcId == null && other.rcId != null) || (this.rcId != null && !this.rcId.equals(other.rcId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "mypack.entity.RegisterCourse[ rcId=" + rcId + " ]";
    }
    
}
