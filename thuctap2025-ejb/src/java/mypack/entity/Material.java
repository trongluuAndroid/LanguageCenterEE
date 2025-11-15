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
@Table(name = "Material")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Material.findAll", query = "SELECT m FROM Material m"),
    @NamedQuery(name = "Material.findByMaterialID", query = "SELECT m FROM Material m WHERE m.materialID = :materialID"),
    @NamedQuery(name = "Material.findByMaterialName", query = "SELECT m FROM Material m WHERE m.materialName = :materialName"),
    @NamedQuery(name = "Material.findByDescription", query = "SELECT m FROM Material m WHERE m.description = :description"),
    @NamedQuery(name = "Material.findByFilepath", query = "SELECT m FROM Material m WHERE m.filepath = :filepath"),
    @NamedQuery(name = "Material.findByUploadDate", query = "SELECT m FROM Material m WHERE m.uploadDate = :uploadDate")})
public class Material implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Material_ID")
    private Integer materialID;
    @Size(max = 200)
    @Column(name = "Material_Name")
    private String materialName;
    @Size(max = 300)
    @Column(name = "Description")
    private String description;
    @Size(max = 300)
    @Column(name = "Filepath")
    private String filepath;
    @Column(name = "Upload_Date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date uploadDate;
    @JoinColumn(name = "Class_ID", referencedColumnName = "Class_ID")
    @JsonbTransient
    @ManyToOne
    private Class classID;
    @JoinColumn(name = "Course_ID", referencedColumnName = "Course_ID")
    @JsonbTransient
    @ManyToOne
    private Courses courseID;
    @JoinColumn(name = "UploadBy", referencedColumnName = "User_ID")
    @JsonbTransient
    @ManyToOne
    private User uploadBy;

    public Material() {
    }

    public Material(Integer materialID) {
        this.materialID = materialID;
    }

    public Integer getMaterialID() {
        return materialID;
    }

    public void setMaterialID(Integer materialID) {
        this.materialID = materialID;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFilepath() {
        return filepath;
    }

    public void setFilepath(String filepath) {
        this.filepath = filepath;
    }

    public Date getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(Date uploadDate) {
        this.uploadDate = uploadDate;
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

    public User getUploadBy() {
        return uploadBy;
    }

    public void setUploadBy(User uploadBy) {
        this.uploadBy = uploadBy;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (materialID != null ? materialID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Material)) {
            return false;
        }
        Material other = (Material) object;
        if ((this.materialID == null && other.materialID != null) || (this.materialID != null && !this.materialID.equals(other.materialID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "mypack.entity.Material[ materialID=" + materialID + " ]";
    }
    
}
