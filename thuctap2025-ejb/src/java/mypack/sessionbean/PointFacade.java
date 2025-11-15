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
import mypack.entity.Point;

/**
 *
 * @author Windows
 */
@Stateless
public class PointFacade extends AbstractFacade<Point> implements PointFacadeLocal {

    @PersistenceContext(unitName = "thuctap2025-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PointFacade() {
        super(Point.class);
    }
    @Override
    public List<Point> findByClassId(int classId) {
        return em.createQuery("SELECT p FROM Point p WHERE p.classID.classID = :classId", Point.class)
                .setParameter("classId", classId)
                .getResultList();
    }

    @Override
    public Point findByUserAndClass(int userId, int classId) {
        try {
            return em.createQuery("SELECT p FROM Point p WHERE p.userID.userID = :userId AND p.classID.classID = :classId", Point.class)
                    .setParameter("userId", userId)
                    .setParameter("classId", classId)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
    // mypack.sessionbean.PointFacade
@Override
public List<Object[]> findByClassWithStudentName(int classId) {
    return em.createQuery(
        "SELECT u.userID, u.fullName, p.score, p.note " +
        "FROM Point p JOIN p.userID u " +
        "WHERE p.classID.classID = :classId " +
        "ORDER BY p.note, u.fullName", Object[].class)
        .setParameter("classId", classId)
        .getResultList();
}
@Override
public Point findByUserClassAndNote(int userId, int classId, String note) {
    try {
        return em.createQuery(
                "SELECT p FROM Point p WHERE p.userID.userID = :userId " +
                "AND p.classID.classID = :classId AND p.note = :note", Point.class)
                .setParameter("userId", userId)
                .setParameter("classId", classId)
                .setParameter("note", note)
                .getSingleResult();
    } catch (NoResultException e) {
        return null;
    } catch (Exception e) {
        throw new RuntimeException("Lỗi tìm điểm theo note", e);
    }
}
@Override
    public List<Point> findByClassAndNote(int classId, String note) {
        try {
            return em.createQuery(
                    "SELECT p FROM Point p " +
                    "WHERE p.classID.classID = :classId " +
                    "AND LOWER(TRIM(p.note)) = LOWER(TRIM(:note))", Point.class)
                    .setParameter("classId", classId)
                    .setParameter("note", note.trim())
                    .getResultList();
        } catch (Exception e) {
            System.err.println("Lỗi tìm Point theo class và note: " + e.getMessage());
            return List.of(); // Trả về danh sách rỗng nếu lỗi
        }
    }
    @Override
public List<Point> findByUserId(int userId) {
    Query q = em.createQuery("SELECT p FROM Point p WHERE p.userID.userID = :userId", Point.class);
    q.setParameter("userId", userId);
    return q.getResultList();
}
}
