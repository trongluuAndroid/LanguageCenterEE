/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import java.util.List;
import mypack.entity.User;

/**
 *
 * @author Windows
 */
@Stateless
public class UserFacade extends AbstractFacade<User> implements UserFacadeLocal {

    @PersistenceContext(unitName = "thuctap2025-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }
//  public User findByEmail(String email) {
//        List<User> list = em.createQuery(
//                "SELECT u FROM User u WHERE LOWER(u.email) = :em", User.class)
//                .setParameter("em", email.toLowerCase())
//                .setMaxResults(1)
//                .getResultList();
//        return list.isEmpty() ? null : list.get(0);
//    }
    public User findByEmail(String email) {
    if (email == null || email.trim().isEmpty()) return null;

    String trimmedEmail = email.trim().toLowerCase();

    List<User> list = em.createQuery(
            "SELECT u FROM User u WHERE LOWER(TRIM(u.email)) = :em", User.class)
            .setParameter("em", trimmedEmail)
            .setMaxResults(1)
            .getResultList();

    return list.isEmpty() ? null : list.get(0);
}
// Tìm user theo username
public User findByUserName(String userName) {
    List<User> list = em.createQuery(
            "SELECT u FROM User u WHERE LOWER(u.userName) = :uname", User.class)
            .setParameter("uname", userName.toLowerCase())
            .setMaxResults(1)
            .getResultList();
    return list.isEmpty() ? null : list.get(0);
}

// Check đăng nhập bằng username + password
//public User checkLogin(String userName, String password) {
//    Query query = em.createQuery(
//        "SELECT u FROM User u WHERE u.userName = :userName AND u.password = :password"
//    );
//    query.setParameter("userName", userName);
//    query.setParameter("password", password);
//
//    try {
//        return (User) query.getSingleResult();
//    } catch (Exception ex) {
//        return null;
//    }
//}
public User checkLogin(String userName, String password) {
    try {
        Query query = em.createQuery(
            "SELECT u FROM User u JOIN FETCH u.roleID WHERE u.userName = :userName AND u.password = :password"
        );
        query.setParameter("userName", userName);
        query.setParameter("password", password);

        User user = (User) query.getSingleResult();

        // Kiểm tra nếu user có role
        if (user != null && user.getRoleID() != null) {
            System.out.println("Đăng nhập thành công: " + user.getUserName() + 
                               " - Role: " + user.getRoleID().getRoleName());
        }

        return user;
    } catch (NoResultException ex) {
        return null; // Không tìm thấy user
    } catch (Exception ex) {
        ex.printStackTrace();
        return null;
    }
}
@Override
public User findByPhone(String phone) {
    if (phone == null || phone.trim().isEmpty()) return null;

    // Xóa ký tự không phải số
    String cleanPhone = phone.trim().replaceAll("[^0-9]", "");

    try {
        List<User> users = em.createQuery(
                "SELECT u FROM User u WHERE TRIM(u.phone) = :p", User.class)
                .setParameter("p", cleanPhone)
                .getResultList(); // ← DÙNG getResultList()

        return users.isEmpty() ? null : users.get(0);
    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
    
}
@Override
public List<User> findByIds(List<Integer> userIds) {
    if (userIds == null || userIds.isEmpty()) {
        return List.of();
    }

    try {
        return em.createQuery(
                "SELECT u FROM User u WHERE u.userID IN :ids", User.class)
                .setParameter("ids", userIds)
                .getResultList();
    } catch (Exception e) {
        e.printStackTrace();
        return List.of();
    }
}
    public UserFacade() {
        super(User.class);
    }
    
}
