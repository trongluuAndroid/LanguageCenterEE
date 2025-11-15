/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;
import mypack.entity.RegisterCourse;

/**
 *
 * @author Windows
 */
@Stateless
public class RegisterCourseFacade extends AbstractFacade<RegisterCourse> implements RegisterCourseFacadeLocal {

    @PersistenceContext(unitName = "thuctap2025-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public RegisterCourseFacade() {
        super(RegisterCourse.class);
    }
    // RegisterCourseFacade.java

    
    public void create(RegisterCourse rc) {
        em.persist(rc);
    }

  
    @Override
    public boolean isRegistered(int userId, int classId) {
        String jpql = "SELECT COUNT(r) FROM RegisterCourse r WHERE r.userID.userID = :userId AND r.classID.classID = :classId";
        Long count = em.createQuery(jpql, Long.class)
                       .setParameter("userId", userId)
                       .setParameter("classId", classId)
                       .getSingleResult();
        return count > 0;
    }

    @Override
    public List<RegisterCourse> findByUser(int userId) {
        return em.createQuery("SELECT r FROM RegisterCourse r WHERE r.userID.userID = :userId", RegisterCourse.class)
                 .setParameter("userId", userId)
                 .getResultList();
    }

    @Override
    public List<RegisterCourse> findByClass(int classId) {
        return em.createQuery("SELECT r FROM RegisterCourse r WHERE r.classID.classID = :classId", RegisterCourse.class)
                 .setParameter("classId", classId)
                 .getResultList();
    }
    public List<RegisterCourse> findByClassId(int classId) {
        TypedQuery<RegisterCourse> query = em.createQuery(
            "SELECT r FROM RegisterCourse r WHERE r.classID.classID = :classId AND r.status = :status",
            RegisterCourse.class
        );
        query.setParameter("classId", classId);
        query.setParameter("status", "completed");
        return query.getResultList();
    }
    @Override
public List<RegisterCourse> findByUserId(int userId) {
    return em.createQuery(
        "SELECT r FROM RegisterCourse r WHERE r.userID.userID = :userId", 
        RegisterCourse.class)
        .setParameter("userId", userId)
        .getResultList();
}
}

