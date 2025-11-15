/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Local;
import java.util.List;
import mypack.entity.User;

/**
 *
 * @author Windows
 */
@Local
public interface UserFacadeLocal {

    void create(User user);

    void edit(User user);

    void remove(User user);

    User find(Object id);

    List<User> findAll();

    List<User> findRange(int[] range);
     User findByEmail(String email) ;
     User checkLogin(String email, String password);
     User findByPhone(String phone);
      User findByUserName(String userName);
      List<User> findByIds(List<Integer> userIds);
    int count();
    
}
