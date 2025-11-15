package mypack.entity;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

@Entity
@Table(name = "ParentChild")
@NamedQueries({
    @NamedQuery(name = "ParentChild.findAll", query = "SELECT p FROM ParentChild p"),
    @NamedQuery(name = "ParentChild.findByParentID", query = "SELECT p FROM ParentChild p WHERE p.parentChildPK.parentID = :parentID"),
    @NamedQuery(name = "ParentChild.findByStudentID", query = "SELECT p FROM ParentChild p WHERE p.parentChildPK.studentID = :studentID"),
    @NamedQuery(name = "ParentChild.findByDescription", query = "SELECT p FROM ParentChild p WHERE p.description = :description")
})
public class ParentChild implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private ParentChildPK parentChildPK;

    @Size(max = 100)
    @Column(name = "description")
    private String description;

    // === RELATIONSHIP: PARENT (writable) ===
    @MapsId("parentID")
    @ManyToOne(optional = false)
    @JoinColumn(name = "Parent_ID", referencedColumnName = "User_ID")
    private User parentID;

    // === RELATIONSHIP: STUDENT (writable) ===
    @MapsId("studentID")
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "Student_ID", referencedColumnName = "User_ID")
    private User studentID;

    // === CONSTRUCTORS ===
    public ParentChild() {
        this.parentChildPK = new ParentChildPK();
    }

    public ParentChild(User parentID, User studentID) {
        this.parentChildPK = new ParentChildPK();
        this.parentID = parentID;
        this.studentID = studentID;
        this.parentChildPK.setParentID(parentID.getUserID());
        this.parentChildPK.setStudentID(studentID.getUserID());
    }

    // === GETTERS & SETTERS ===
    public ParentChildPK getParentChildPK() {
        return parentChildPK;
    }

    public void setParentChildPK(ParentChildPK parentChildPK) {
        this.parentChildPK = parentChildPK;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public User getParentID() {
        return parentID;
    }

    public void setParentID(User parentID) {
        this.parentID = parentID;
        if (this.parentChildPK == null) this.parentChildPK = new ParentChildPK();
        if (parentID != null) {
            this.parentChildPK.setParentID(parentID.getUserID());
        }
    }

    public User getStudentID() {
        return studentID;
    }

    public void setStudentID(User studentID) {
        this.studentID = studentID;
        if (this.parentChildPK == null) this.parentChildPK = new ParentChildPK();
        if (studentID != null) {
            this.parentChildPK.setStudentID(studentID.getUserID());
        }
    }

    @Override
    public int hashCode() {
        return (parentChildPK != null ? parentChildPK.hashCode() : 0);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ParentChild)) return false;
        ParentChild other = (ParentChild) object;
        return (this.parentChildPK != null || other.parentChildPK == null)
                && (this.parentChildPK == null || this.parentChildPK.equals(other.parentChildPK));
    }

    @Override
    public String toString() {
        return "ParentChild[ parentChildPK=" + parentChildPK + " ]";
    }
}