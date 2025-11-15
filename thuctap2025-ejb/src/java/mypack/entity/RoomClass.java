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
@Table(name = "RoomClass")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "RoomClass.findAll", query = "SELECT r FROM RoomClass r"),
    @NamedQuery(name = "RoomClass.findByRoomClassID", query = "SELECT r FROM RoomClass r WHERE r.roomClassID = :roomClassID"),
    @NamedQuery(name = "RoomClass.findByRoomClassName", query = "SELECT r FROM RoomClass r WHERE r.roomClassName = :roomClassName"),
    @NamedQuery(name = "RoomClass.findByCapacity", query = "SELECT r FROM RoomClass r WHERE r.capacity = :capacity"),
    @NamedQuery(name = "RoomClass.findByStatus", query = "SELECT r FROM RoomClass r WHERE r.status = :status")})
public class RoomClass implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "RoomClass_ID")
    private Integer roomClassID;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "RoomClass_Name")
    private String roomClassName;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Capacity")
    private int capacity;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "Status")
    private String status;
    @JsonbTransient
    @OneToMany(mappedBy = "roomClassID")
    private Collection<Class> classCollection;

    public RoomClass() {
    }

    public RoomClass(Integer roomClassID) {
        this.roomClassID = roomClassID;
    }

    public RoomClass(Integer roomClassID, String roomClassName, int capacity, String status) {
        this.roomClassID = roomClassID;
        this.roomClassName = roomClassName;
        this.capacity = capacity;
        this.status = status;
    }

    public Integer getRoomClassID() {
        return roomClassID;
    }

    public void setRoomClassID(Integer roomClassID) {
        this.roomClassID = roomClassID;
    }

    public String getRoomClassName() {
        return roomClassName;
    }

    public void setRoomClassName(String roomClassName) {
        this.roomClassName = roomClassName;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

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
        hash += (roomClassID != null ? roomClassID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RoomClass)) {
            return false;
        }
        RoomClass other = (RoomClass) object;
        if ((this.roomClassID == null && other.roomClassID != null) || (this.roomClassID != null && !this.roomClassID.equals(other.roomClassID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "mypack.entity.RoomClass[ roomClassID=" + roomClassID + " ]";
    }
    
}
