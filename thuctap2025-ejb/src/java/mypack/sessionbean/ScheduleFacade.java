/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.Collections;
import java.util.List;
import mypack.entity.Schedule;

/**
 *
 * @author Windows
 */
@Stateless
public class ScheduleFacade extends AbstractFacade<Schedule> implements ScheduleFacadeLocal {

    @PersistenceContext(unitName = "thuctap2025-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public ScheduleFacade() {
        super(Schedule.class);
    }
     @Override
    public List<Schedule> findByUserId(int userId) {
        try {
            return em.createQuery(
                "SELECT s FROM Schedule s " +
                "WHERE s.classID IN (" +
                "   SELECT r.classID FROM RegisterCourse r " +
                "   WHERE r.userID.userID = :userId" +
                ")",
                Schedule.class
            )
            .setParameter("userId", userId)
            .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<Schedule> findByClassId(int classId) {
        return em.createQuery(
                "SELECT s FROM Schedule s WHERE s.classID.classID = :classId", Schedule.class)
                .setParameter("classId", classId)
                .getResultList();
    }

    
}


    

