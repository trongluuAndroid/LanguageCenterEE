// src/main/java/mypack/sessionbean/AttendanceFacade.java
package mypack.sessionbean;

import jakarta.ejb.Stateless;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import mypack.entity.Attendance;
import java.util.Date;
import java.util.List;

@Stateless
public class AttendanceFacade extends AbstractFacade<Attendance> implements AttendanceFacadeLocal {

    @PersistenceContext(unitName = "thuctap2025-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public AttendanceFacade() {
        super(Attendance.class);
    }

    @Override
    public List<Attendance> findBySchedule(int scheduleId) {
        return em.createQuery(
                "SELECT a FROM Attendance a WHERE a.classID.classID IN " +
                "(SELECT s.classID.classID FROM Schedule s WHERE s.scheduleID = :scheduleId)", Attendance.class)
                .setParameter("scheduleId", scheduleId)
                .getResultList();
    }

public Attendance findByClassUserDate(int classId, int userId, Date sessionDate) {
        try {
            return em.createQuery(
                    "SELECT a FROM Attendance a WHERE a.classID.classID = :classId AND a.userID.userID = :userId AND a.sessionDate = :sessionDate",
                    Attendance.class)
                    .setParameter("classId", classId)
                    .setParameter("userId", userId)
                    .setParameter("sessionDate", sessionDate, TemporalType.TIMESTAMP)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public void upsert(Attendance attendance) {
        try {
           
            Attendance existing = findByClassUserDate(
                    attendance.getClassID().getClassID(),
                    attendance.getUserID().getUserID(),
                    attendance.getSessionDate()
            );

            if (existing != null) {
               
                existing.setIsPresent(attendance.getIsPresent());
                em.merge(existing);
            } else {
               
                em.persist(attendance);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Attendance findByClassUserDate(int classId, int userId, String sessionDate) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    @Override
    public List<Attendance> findByClassAndDate(int classId, String dateStr) {
    try {
        System.out.println("=== findByClassAndDate START ===");
        System.out.println("classId: " + classId);
        System.out.println("dateStr: " + dateStr);

        LocalDate date = LocalDate.parse(dateStr);
        LocalDateTime startLDT = date.atStartOfDay();
        LocalDateTime endLDT = date.plusDays(1).atStartOfDay();

        // CHUYỂN LocalDateTime → Date
        Date start = Date.from(startLDT.atZone(ZoneId.systemDefault()).toInstant());
        Date end = Date.from(endLDT.atZone(ZoneId.systemDefault()).toInstant());

        System.out.println("start: " + start);
        System.out.println("end: " + end);

        List<Attendance> result = em.createQuery(
            "SELECT a FROM Attendance a " +
            "WHERE a.classID.classID = :classId " +
            "AND a.sessionDate >= :start " +
            "AND a.sessionDate < :end", Attendance.class)
            .setParameter("classId", classId)
            .setParameter("start", start)
            .setParameter("end", end)
            .getResultList();

        System.out.println("Tìm thấy: " + result.size() + " bản ghi");
        result.forEach(a -> {
            System.out.println("  -> UserID: " + a.getUserID().getUserID() +
                             ", Session: " + a.getSessionDate());
        });
        System.out.println("=== findByClassAndDate END ===");

        return result;
    } catch (Exception e) {
        System.err.println("LỖI findByClassAndDate: " + e.getMessage());
        e.printStackTrace();
        return new ArrayList<>();
    }
}
  @Override
public List<Object[]> findByStudentId(int studentId) {
    try {
        System.out.println("=== findByStudentId START ===");
        System.out.println("studentId: " + studentId);

        String jpql = 
            "SELECT " +
            "    s.scheduleID, " +
            "    s.classID.classID, " +
            "    COALESCE(s.topic, 'Chưa đặt tên buổi'), " +
            "    COALESCE(s.roomnumber, 'Chưa có phòng'), " +
            "    s.studyDate, " +
            "    s.startTime, " +
            "    s.endTime, " +
            "    a.isPresent " +
            "FROM Attendance a " +
            "INNER JOIN Schedule s " +
            "    ON a.classID.classID = s.classID.classID " +
            "    AND CAST(a.sessionDate AS DATE) = s.studyDate " +  // SQL SERVER HỢP LỆ
            "WHERE a.userID.userID = :studentId " +
            "ORDER BY s.studyDate DESC, s.startTime ASC";

        Query query = em.createQuery(jpql);
        query.setParameter("studentId", studentId);

        List<Object[]> result = query.getResultList();

        System.out.println("Tìm thấy: " + result.size() + " buổi điểm danh");
        result.forEach(row -> {
            System.out.printf(" -> ScheduleID: %s, Topic: %s, Room: %s, Date: %s, Present: %s%n",
                row[0], row[2], row[3], row[4], row[7]);
        });
        System.out.println("=== findByStudentId END ===");

        return result;
    } catch (Exception e) {
        System.err.println("LỖI findByStudentId: " + e.getMessage());
        e.printStackTrace();
        return new ArrayList<>();
    }
}
}