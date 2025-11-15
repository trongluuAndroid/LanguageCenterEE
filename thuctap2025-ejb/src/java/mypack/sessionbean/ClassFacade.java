/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import java.util.List;
import mypack.entity.Class;

/**
 *
 * @author Windows
 */
@Stateless
public class ClassFacade extends AbstractFacade<Class> implements ClassFacadeLocal {

    @PersistenceContext(unitName = "thuctap2025-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }
@Override
public List<Class> findByCourseId(int courseId) {
    return em.createQuery("SELECT c FROM Class c WHERE c.courseID.courseID = :courseId", Class.class)
             .setParameter("courseId", courseId)
             .getResultList();
}

public List<Class> findByCourseID(int courseID) {
    Query q = em.createQuery("SELECT c FROM Class c WHERE c.courseID.courseID = :courseID");
    q.setParameter("courseID", courseID);
    return q.getResultList();
}



    public ClassFacade() {
        super(Class.class);
    }
    public List<Class> findByUserId(int userId) {
        return em.createQuery(
                "SELECT c FROM Class c WHERE c.userID.userID = :userId", Class.class)
                .setParameter("userId", userId)
                .getResultList();
    }
    
}
