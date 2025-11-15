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
import java.util.ArrayList;
import java.util.Collection;

/**
 *
 * @author Windows
 */
@Entity
@Table(name = "[User]")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "User.findAll", query = "SELECT u FROM User u"),
    @NamedQuery(name = "User.findByUserID", query = "SELECT u FROM User u WHERE u.userID = :userID"),
    @NamedQuery(name = "User.findByUserName", query = "SELECT u FROM User u WHERE u.userName = :userName"),
    @NamedQuery(name = "User.findByPassword", query = "SELECT u FROM User u WHERE u.password = :password"),
    @NamedQuery(name = "User.findByFullName", query = "SELECT u FROM User u WHERE u.fullName = :fullName"),
    @NamedQuery(name = "User.findByEmail", query = "SELECT u FROM User u WHERE u.email = :email"),
    @NamedQuery(name = "User.findByPhone", query = "SELECT u FROM User u WHERE u.phone = :phone"),
    @NamedQuery(name = "User.findByAvatar", query = "SELECT u FROM User u WHERE u.avatar = :avatar"),
    @NamedQuery(name = "User.findByIsActive", query = "SELECT u FROM User u WHERE u.isActive = :isActive")
})
public class User implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "User_ID")
    private Integer userID;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "User_Name")
    private String userName;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "Password")
    private String password;
    @Size(max = 200)
    @Column(name = "Full_Name")
    private String fullName;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Size(max = 150)
    @Column(name = "Email")
    private String email;
    // @Pattern(regexp="^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$", message="Invalid phone/fax format, should be as xxx-xxx-xxxx")//if the field contains phone or fax number consider using this annotation to enforce field validation
    @Size(max = 20)
    @Column(name = "Phone")
    private String phone;
    @Size(max = 255)
    @Column(name = "Avatar")
    private String avatar;
    @Column(name = "IsActive", nullable = false)
    private Boolean isActive = false;
    @JsonbTransient
    @OneToMany(mappedBy = "userID")
    private Collection<Attendance> attendanceCollection;
    @OneToMany(mappedBy = "userID")
    @JsonbTransient
    private Collection<Invoice> invoiceCollection;
    @JoinColumn(name = "Role_ID", referencedColumnName = "Role_ID")
    @ManyToOne
    private Role roleID;
//    @OneToMany(mappedBy = "userID")
//    private Collection<Message> messagerCollection;
    @JsonbTransient
    @OneToMany(mappedBy = "userID")
    private Collection<RegisterCourse> registerCourseCollection;
    @JsonbTransient
    @OneToMany(mappedBy = "uploadBy")
    private Collection<Material> materialCollection;
    @JsonbTransient
    @OneToMany(mappedBy = "userID")
    private Collection<Point> pointCollection;
//    @JsonbTransient
//    @OneToMany(cascade = CascadeType.ALL, mappedBy = "user")
//    private Collection<ParentChild> parentChildCollection;
//    @JsonbTransient
//    @OneToMany(cascade = CascadeType.ALL, mappedBy = "user1")
//    private Collection<ParentChild> parentChildCollection1;
    @JsonbTransient
    @OneToMany(mappedBy = "userID")
    private Collection<Class> classCollection;
    @JsonbTransient
    @OneToMany(mappedBy = "sender", cascade = CascadeType.ALL, orphanRemoval = true)
    private Collection<Message> sentMessages = new ArrayList<>();
    @JsonbTransient
    @OneToMany(mappedBy = "receiver", cascade = CascadeType.ALL, orphanRemoval = true)
    private Collection<Message> receivedMessages = new ArrayList<>();
    @JsonbTransient
    @OneToMany(mappedBy = "parentID")
    private Collection<ParentChild> parentChildren;

    @JsonbTransient
    @OneToMany(mappedBy = "studentID")
    private Collection<ParentChild> studentChildren;

    public User() {
    }

    public User(Integer userID) {
        this.userID = userID;
    }

    public User(Integer userID, String userName, String password) {
        this.userID = userID;
        this.userName = userName;
        this.password = password;
    }

    public Integer getUserID() {
        return userID;
    }

    public void setUserID(Integer userID) {
        this.userID = userID;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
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

    public Role getRoleID() {
        return roleID;
    }

    public void setRoleID(Role roleID) {
        this.roleID = roleID;
    }

//    @XmlTransient
//    public Collection<Message> getMessagerCollection() {
//        return messagerCollection;
//    }
//
//    public void setMessagerCollection(Collection<Message> messagerCollection) {
//        this.messagerCollection = messagerCollection;
//    }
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

//    @XmlTransient
//    public Collection<ParentChild> getParentChildCollection() {
//        return parentChildCollection;
//    }
//
//    public void setParentChildCollection(Collection<ParentChild> parentChildCollection) {
//        this.parentChildCollection = parentChildCollection;
//    }
//
//    @XmlTransient
//    public Collection<ParentChild> getParentChildCollection1() {
//        return parentChildCollection1;
//    }
//
//    public void setParentChildCollection1(Collection<ParentChild> parentChildCollection1) {
//        this.parentChildCollection1 = parentChildCollection1;
//    }

    @XmlTransient
    public Collection<Class> getClassCollection() {
        return classCollection;
    }

    public void setClassCollection(Collection<Class> classCollection) {
        this.classCollection = classCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (userID != null ? userID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof User)) {
            return false;
        }
        User other = (User) object;
        if ((this.userID == null && other.userID != null) || (this.userID != null && !this.userID.equals(other.userID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "mypack.entity.User[ userID=" + userID + " ]";
    }

    public Collection<Message> getSentMessages() {
        return sentMessages;
    }

    public void setSentMessages(Collection<Message> sentMessages) {
        this.sentMessages = sentMessages;
    }

    public Collection<Message> getReceivedMessages() {
        return receivedMessages;
    }

    public void setReceivedMessages(Collection<Message> receivedMessages) {
        this.receivedMessages = receivedMessages;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public Collection<ParentChild> getParentChildren() {
        return parentChildren;
    }

    public void setParentChildren(Collection<ParentChild> parentChildren) {
        this.parentChildren = parentChildren;
    }

    public Collection<ParentChild> getStudentChildren() {
        return studentChildren;
    }

    public void setStudentChildren(Collection<ParentChild> studentChildren) {
        this.studentChildren = studentChildren;
    }

}
