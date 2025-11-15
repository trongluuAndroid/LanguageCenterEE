/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.NonUniqueResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import java.util.List;
import mypack.entity.Invoice;

/**
 *
 * @author Windows
 */
@Stateless
public class InvoiceFacade extends AbstractFacade<Invoice> implements InvoiceFacadeLocal {

    @PersistenceContext(unitName = "thuctap2025-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public InvoiceFacade() {
        super(Invoice.class);
    }
   
//public List<Invoice> findByUserAndClass(int userID, int classID) {
//    Query q = em.createQuery(
//        "SELECT i FROM Invoice i WHERE i.userID.userID = :userID AND i.classID.classID = :classID"
//    );
//    q.setParameter("userID", userID);
//    q.setParameter("classID", classID);
//    return q.getResultList();
//}
    // InvoiceFacade.java
@Override
    public Invoice findByUserAndClass(int userId, int classId) {
        try {
            return em.createQuery(
                    "SELECT i FROM Invoice i WHERE i.userID.userID = :userId AND i.classID.classID = :classId", 
                    Invoice.class)
                .setParameter("userId", userId)
                .setParameter("classId", classId)
                .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
