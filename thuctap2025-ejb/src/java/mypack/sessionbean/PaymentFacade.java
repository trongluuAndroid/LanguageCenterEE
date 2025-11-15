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
import jakarta.persistence.TypedQuery;
import java.util.Collections;
import java.util.List;
import mypack.entity.Payment;

/**
 *
 * @author Windows
 */
@Stateless
public class PaymentFacade extends AbstractFacade<Payment> implements PaymentFacadeLocal {

    @PersistenceContext(unitName = "thuctap2025-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PaymentFacade() {
        super(Payment.class);
    }
    @Override
    public List<Payment> findByInvoice(int invoiceId) {
        try {
            TypedQuery<Payment> query = em.createQuery(
                "SELECT p FROM Payment p WHERE p.invoiceID.invoiceID = :invoiceId",
                Payment.class
            );
            query.setParameter("invoiceId", invoiceId);
            return query.getResultList();
        } catch (NoResultException e) {
            return Collections.emptyList(); // Không có → trả rỗng
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
    // PaymentFacade.java
public boolean hasSuccessfulPayment(int userId, int classId) {
    String jpql = "SELECT COUNT(p) FROM Payment p JOIN p.invoiceID i WHERE i.userID.userID = :userId AND i.classID.classID = :classId AND p.status = true";
    Query query = em.createQuery(jpql);
    query.setParameter("userId", userId);
    query.setParameter("classId", classId);
    Long count = (Long) query.getSingleResult();
    return count > 0;
}
}
