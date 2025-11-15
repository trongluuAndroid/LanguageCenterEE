/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import mypack.entity.ParentChild;

/**
 *
 * @author Windows
 */
@Stateless
public class ParentChildFacade extends AbstractFacade<ParentChild> implements ParentChildFacadeLocal {

    @PersistenceContext(unitName = "thuctap2025-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public ParentChildFacade() {
        super(ParentChild.class);
    }
    @Override
    public int removeByStudentId(Integer studentId) {
        if (studentId == null) return 0;

        return em.createQuery("DELETE FROM ParentChild pc WHERE pc.studentID.userID = :studentId")
                 .setParameter("studentId", studentId)
                 .executeUpdate();
    }
    // Trong ParentChildFacade.java
    @Override
    public int removeByParentId(Integer parentId) {
    if (parentId == null) return 0;

    return em.createQuery("DELETE FROM ParentChild pc WHERE pc.parentID.userID = :parentId")
             .setParameter("parentId", parentId)
             .executeUpdate();
}
    @Override
public ParentChild findByParentId(Integer parentId) {
    try {
        return em.createQuery("SELECT pc FROM ParentChild pc WHERE pc.parentID.userID = :parentId", ParentChild.class)
                 .setParameter("parentId", parentId)
                 .getSingleResult();
    } catch (NoResultException e) {
        return null;
    } catch (Exception e) {
        throw new RuntimeException("Lỗi tìm ParentChild: " + e.getMessage(), e);
    }
}
@Override
public ParentChild findByStudentId(Integer studentId) {
    try {
        return em.createQuery("SELECT pc FROM ParentChild pc WHERE pc.studentID.userID = :studentId", ParentChild.class)
                 .setParameter("studentId", studentId)
                 .getSingleResult();
    } catch (NoResultException e) {
        return null;
    } catch (Exception e) {
        System.err.println("Lỗi tìm ParentChild theo studentId: " + e.getMessage());
        return null;
    }
}

}
