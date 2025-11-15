/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.entity;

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
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

/**
 *
 * @author Windows
 */
@Entity
@Table(name = "Point")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Point.findAll", query = "SELECT p FROM Point p"),
    @NamedQuery(name = "Point.findByPointID", query = "SELECT p FROM Point p WHERE p.pointID = :pointID"),
    @NamedQuery(name = "Point.findByScore", query = "SELECT p FROM Point p WHERE p.score = :score"),
    @NamedQuery(name = "Point.findByNote", query = "SELECT p FROM Point p WHERE p.note = :note")})
public class Point implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Point_ID")
    private Integer pointID;
    @Column(name = "Score")
    private Integer score;
    @Size(max = 200)
    @Column(name = "Note")
    private String note;
    @JoinColumn(name = "Class_ID", referencedColumnName = "Class_ID")
    @ManyToOne
    private Class classID;
    @JoinColumn(name = "User_ID", referencedColumnName = "User_ID")
    @ManyToOne
    private User userID;

    public Point() {
    }

    public Point(Integer pointID) {
        this.pointID = pointID;
    }

    public Integer getPointID() {
        return pointID;
    }

    public void setPointID(Integer pointID) {
        this.pointID = pointID;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Class getClassID() {
        return classID;
    }

    public void setClassID(Class classID) {
        this.classID = classID;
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
        hash += (pointID != null ? pointID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Point)) {
            return false;
        }
        Point other = (Point) object;
        if ((this.pointID == null && other.pointID != null) || (this.pointID != null && !this.pointID.equals(other.pointID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "mypack.entity.Point[ pointID=" + pointID + " ]";
    }
    
}
