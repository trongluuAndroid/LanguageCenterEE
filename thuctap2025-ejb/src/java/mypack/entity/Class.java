/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.entity;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author Windows
 */
@Entity
@Table(name = "Class")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Class.findAll", query = "SELECT c FROM Class c"),
    @NamedQuery(name = "Class.findByClassID", query = "SELECT c FROM Class c WHERE c.classID = :classID"),
    @NamedQuery(name = "Class.findByClassName", query = "SELECT c FROM Class c WHERE c.className = :className"),
    @NamedQuery(name = "Class.findByStatus", query = "SELECT c FROM Class c WHERE c.status = :status"),
    @NamedQuery(name = "Class.findBySchedule", query = "SELECT c FROM Class c WHERE c.schedule = :schedule")})
public class Class implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Class_ID")
    private Integer classID;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "Class_Name")
    private String className;
    @Size(max = 50)
    @Column(name = "Status")
    private String status;
    @Size(max = 100)
    @Column(name = "Schedule")
    private String schedule;
 
    @OneToMany(mappedBy = "classID")
    @JsonbTransient
    private Collection<Attendance> attendanceCollection;
    
    @OneToMany(mappedBy = "classID")
    @JsonbTransient
    private Collection<Invoice> invoiceCollection;
    
    @OneToMany(mappedBy = "classID")
    @JsonbTransient
    private Collection<RegisterCourse> registerCourseCollection;
    
    @OneToMany(mappedBy = "classID")
    @JsonbTransient
    private Collection<Material> materialCollection;
    
    @OneToMany(mappedBy = "classID")
    @JsonbTransient
    private Collection<Point> pointCollection;
    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "classID")
    @JsonbTransient
    private Collection<Schedule> scheduleCollection;
    @JoinColumn(name = "Course_ID", referencedColumnName = "Course_ID")
    
    @ManyToOne
    @JsonbTransient
    private Courses courseID;
    @JoinColumn(name = "RoomClass_ID", referencedColumnName = "RoomClass_ID")
    
    @ManyToOne
    @JsonbTransient
    private RoomClass roomClassID;
    @JoinColumn(name = "User_ID", referencedColumnName = "User_ID")
   
    @ManyToOne
    @JsonbTransient
    private User userID;

    public Class() {
    }

    public Class(Integer classID) {
        this.classID = classID;
    }

    public Class(Integer classID, String className) {
        this.classID = classID;
        this.className = className;
    }

    public Integer getClassID() {
        return classID;
    }

    public void setClassID(Integer classID) {
        this.classID = classID;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    @XmlTransient
    public Collection<Attendance> getAttendanceCollection() {
        return attendanceCollection;
    }

    public void setAttendanceCollection(Collection<Attendance> attendanceCollection) {
        this.attendanceCollection = attendanceCollection;
    }

    @XmlTransient
    public Collection<Invoice> getInvoiceCollection() {
        return invoiceCollection;
    }

    public void setInvoiceCollection(Collection<Invoice> invoiceCollection) {
        this.invoiceCollection = invoiceCollection;
    }

    @XmlTransient
    public Collection<RegisterCourse> getRegisterCourseCollection() {
        return registerCourseCollection;
    }

    public void setRegisterCourseCollection(Collection<RegisterCourse> registerCourseCollection) {
        this.registerCourseCollection = registerCourseCollection;
    }

    @XmlTransient
    public Collection<Material> getMaterialCollection() {
        return materialCollection;
    }

    public void setMaterialCollection(Collection<Material> materialCollection) {
        this.materialCollection = materialCollection;
    }

    @XmlTransient
    public Collection<Point> getPointCollection() {
        return pointCollection;
    }

    public void setPointCollection(Collection<Point> pointCollection) {
        this.pointCollection = pointCollection;
    }

    @XmlTransient
    public Collection<Schedule> getScheduleCollection() {
        return scheduleCollection;
    }

    public void setScheduleCollection(Collection<Schedule> scheduleCollection) {
        this.scheduleCollection = scheduleCollection;
    }

    public Courses getCourseID() {
        return courseID;
    }

    public void setCourseID(Courses courseID) {
        this.courseID = courseID;
    }

    public RoomClass getRoomClassID() {
        return roomClassID;
    }

    public void setRoomClassID(RoomClass roomClassID) {
        this.roomClassID = roomClassID;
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
        hash += (classID != null ? classID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Class)) {
            return false;
        }
        Class other = (Class) object;
        if ((this.classID == null && other.classID != null) || (this.classID != null && !this.classID.equals(other.classID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "mypack.entity.Class[ classID=" + classID + " ]";
    }
    
}
