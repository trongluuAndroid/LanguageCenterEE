/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.entity;

import jakarta.json.bind.annotation.JsonbDateFormat;
import jakarta.json.bind.annotation.JsonbProperty;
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
@Table(name = "Message")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Message.findAll", query = "SELECT m FROM Message m"),
    @NamedQuery(name = "Message.findByMessageID", query = "SELECT m FROM Message m WHERE m.messageID = :messageID"),
    @NamedQuery(name = "Message.findByContent", query = "SELECT m FROM Message m WHERE m.content = :content"),
    @NamedQuery(name = "Message.findByStatus", query = "SELECT m FROM Message m WHERE m.status = :status"),
    @NamedQuery(name = "Message.findBySentTime", query = "SELECT m FROM Message m WHERE m.sentTime = :sentTime")})
public class Message implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Message_ID")
    private Integer messageID;
    @Size(max = 2147483647)
    @Column(name = "Content")
    private String content;
    @Size(max = 50)
    @Column(name = "Status")
    private String status;
    @Column(name = "SentTime")
    @Temporal(TemporalType.TIMESTAMP)
       @JsonbDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSSSS'Z'")
    private Date sentTime;
    @JsonbTransient
    @ManyToOne
    @JoinColumn(name = "Sender_ID")
    private User sender;
    @JsonbTransient
    @ManyToOne
    @JoinColumn(name = "Receiver_ID")
    private User receiver;

    public Message() {
    }

    public Message(Integer messageID) {
        this.messageID = messageID;
    }

    public Integer getMessageID() {
        return messageID;
    }

    public void setMessageID(Integer messageID) {
        this.messageID = messageID;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getSentTime() {
        return sentTime;
    }

    public void setSentTime(Date sentTime) {
        this.sentTime = sentTime;
    }

    @JsonbProperty("senderID")
    public Integer getSenderID() {
        return sender != null ? sender.getUserID() : null;
    }

    @JsonbProperty("receiverID")
    public Integer getReceiverID() {
        return receiver != null ? receiver.getUserID() : null;
    }

    @JsonbProperty("senderName")
    public String getSenderName() {
        return sender != null ? sender.getFullName() : null;
    }

    @JsonbProperty("senderAvatar")
    public String getSenderAvatar() {
        return sender != null ? sender.getAvatar() : null;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (messageID != null ? messageID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Message)) {
            return false;
        }
        Message other = (Message) object;
        if ((this.messageID == null && other.messageID != null) || (this.messageID != null && !this.messageID.equals(other.messageID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "mypack.entity.Message[ messageID=" + messageID + " ]";
    }

    public User getSender() {
        return sender;
    }

    public void setSender(User sender) {
        this.sender = sender;
    }

    public User getReceiver() {
        return receiver;
    }

    public void setReceiver(User receiver) {
        this.receiver = receiver;
    }
        // ⚙️ Cho phép nhận trực tiếp ID từ JSON khi tạo Message
    @JsonbProperty("senderID")
    public void setSenderID(Integer senderID) {
        if (senderID != null) {
            User sender = new User();
            sender.setUserID(senderID);
            this.sender = sender;
        }
    }

    @JsonbProperty("receiverID")
    public void setReceiverID(Integer receiverID) {
        if (receiverID != null) {
            User receiver = new User();
            receiver.setUserID(receiverID);
            this.receiver = receiver;
        }
    }


}
