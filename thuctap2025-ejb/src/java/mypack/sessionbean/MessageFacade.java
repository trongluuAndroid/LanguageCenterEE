/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import mypack.entity.Message;
import mypack.entity.User;

/**
 *
 * @author Windows
 */
@Stateless
public class MessageFacade extends AbstractFacade<Message> implements MessageFacadeLocal {

    @PersistenceContext(unitName = "thuctap2025-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public MessageFacade() {
        super(Message.class);
    }
    @Override

//public List<Message> findByUserId(int userId) {
//    return em.createQuery(
//        "SELECT m FROM Message m WHERE m.sender.userID = :uid OR m.receiver.userID = :uid ORDER BY m.sentTime DESC",
//        Message.class
//    )
//    .setParameter("uid", userId)
//    .getResultList();
//}

public List<Message> findByUserId(int userId) {
    return em.createQuery(
        "SELECT m FROM Message m WHERE m.sender.userID = :uid OR m.receiver.userID = :uid ORDER BY m.sentTime DESC",
        Message.class
    )
    .setParameter("uid", userId)
    .getResultList();
}

    @Override
public List<Object[]> findMessagesWithSender(int userId) {
    return em.createQuery(
        "SELECT m, s.Full_Name FROM Message m JOIN User s ON m.Sender_ID = s.User_ID " +
        "WHERE m.Receiver_ID = :uid ORDER BY m.SentTime DESC",
        Object[].class
    )
    .setParameter("uid", userId)
    .getResultList();
}
@Override
public List<User> findChatContacts(int userId) {
    // Lấy danh sách người mà user này gửi tin nhắn cho
    List<User> sentTo = em.createQuery(
        "SELECT DISTINCT m.receiver FROM Message m WHERE m.sender.userID = :userId",
        User.class)
        .setParameter("userId", userId)
        .getResultList();

    // Lấy danh sách người mà đã gửi tin nhắn cho user này
    List<User> receivedFrom = em.createQuery(
        "SELECT DISTINCT m.sender FROM Message m WHERE m.receiver.userID = :userId",
        User.class)
        .setParameter("userId", userId)
        .getResultList();

    // Gộp hai danh sách lại, tránh trùng
    for (User u : receivedFrom) {
        if (!sentTo.contains(u)) {
            sentTo.add(u);
        }
    }

    return sentTo;
}

    
}
