package mypack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "UserOTP")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "UserOTP.findAll", query = "SELECT u FROM UserOTP u"),
    @NamedQuery(name = "UserOTP.findByOtpID", query = "SELECT u FROM UserOTP u WHERE u.otpID = :otpID"),
    @NamedQuery(name = "UserOTP.findByOtpCode", query = "SELECT u FROM UserOTP u WHERE u.otpCode = :otpCode"),
    @NamedQuery(name = "UserOTP.findByOtpExpiry", query = "SELECT u FROM UserOTP u WHERE u.otpExpiry = :otpExpiry"),
    @NamedQuery(name = "UserOTP.findByIsUsed", query = "SELECT u FROM UserOTP u WHERE u.isUsed = :isUsed")
})
public class UserOTP implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Otp_ID")
    private Integer otpID;

    @ManyToOne
    @JoinColumn(name = "User_ID", referencedColumnName = "User_ID")
    private User user; // 🔹 Liên kết đến bảng User

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "Otp_Code")
    private String otpCode;

    @Basic(optional = false)
    @NotNull
    @Column(name = "Otp_Expiry")
    @Temporal(TemporalType.TIMESTAMP)
    private Date otpExpiry;

    @Column(name = "Otp_CreatedAt")
    @Temporal(TemporalType.TIMESTAMP)
    private Date otpCreatedAt;

    @Column(name = "Otp_Attempt")
    private Integer otpAttempt;

    @Column(name = "IsUsed")
    private Boolean isUsed;
    @Column(name = "purpose")
    private String purpose;

    // 🔹 Constructors
    public UserOTP() {
    }

    public UserOTP(Integer otpID) {
        this.otpID = otpID;
    }

    public UserOTP(Integer otpID, String otpCode, Date otpExpiry) {
        this.otpID = otpID;
        this.otpCode = otpCode;
        this.otpExpiry = otpExpiry;
    }

    // 🔹 Getter & Setter
    public Integer getOtpID() {
        return otpID;
    }

    public void setOtpID(Integer otpID) {
        this.otpID = otpID;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getOtpCode() {
        return otpCode;
    }

    public void setOtpCode(String otpCode) {
        this.otpCode = otpCode;
    }

    public Date getOtpExpiry() {
        return otpExpiry;
    }

    public void setOtpExpiry(Date otpExpiry) {
        this.otpExpiry = otpExpiry;
    }

    public Date getOtpCreatedAt() {
        return otpCreatedAt;
    }

    public void setOtpCreatedAt(Date otpCreatedAt) {
        this.otpCreatedAt = otpCreatedAt;
    }

    public Integer getOtpAttempt() {
        return otpAttempt;
    }

    public void setOtpAttempt(Integer otpAttempt) {
        this.otpAttempt = otpAttempt;
    }

    public Boolean getIsUsed() {
        return isUsed;
    }

    public void setIsUsed(Boolean isUsed) {
        this.isUsed = isUsed;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (otpID != null ? otpID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof UserOTP)) {
            return false;
        }
        UserOTP other = (UserOTP) object;
        return (this.otpID != null || other.otpID == null) && (this.otpID == null || this.otpID.equals(other.otpID));
    }

    @Override
    public String toString() {
        return "mypack.entity.UserOTP[ otpID=" + otpID + " ]";
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }
}
