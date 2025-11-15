/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Local;
import java.util.List;
import mypack.entity.Attendance;

/**
 *
 * @author Windows
 */
@Local
public interface AttendanceFacadeLocal {

    void create(Attendance attendance);

    void edit(Attendance attendance);

    void remove(Attendance attendance);

    Attendance find(Object id);

    List<Attendance> findAll();
List<Object[]> findByStudentId(int studentId);
    List<Attendance> findRange(int[] range);
List<Attendance> findBySchedule(int scheduleId);
    Attendance findByClassUserDate(int classId, int userId, String sessionDate);
    List<Attendance> findByClassAndDate(int classId, String sessionDate);
    void upsert(Attendance attendance);
    int count();
    
}
