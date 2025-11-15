/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Local;
import java.util.List;
import mypack.entity.Message;
import mypack.entity.User;

/**
 *
 * @author Windows
 */
@Local
public interface MessageFacadeLocal {

    void create(Message messager);

    void edit(Message messager);

    void remove(Message messager);

    Message find(Object id);

    List<Message> findAll();

    List<Message> findRange(int[] range);
    List<Message> findByUserId(int userId);
    List<Object[]> findMessagesWithSender(int userId);
List<User> findChatContacts(int userId);
    int count();
    
}
