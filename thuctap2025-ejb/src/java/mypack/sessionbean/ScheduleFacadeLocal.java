/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Local;
import java.util.List;
import mypack.entity.Schedule;

/**
 *
 * @author Windows
 */
@Local
public interface ScheduleFacadeLocal {

    void create(Schedule schedule);

    void edit(Schedule schedule);

    void remove(Schedule schedule);

    Schedule find(Object id);

    List<Schedule> findAll();

    List<Schedule> findRange(int[] range);
   List<Schedule> findByUserId(int userId);
List<Schedule> findByClassId(int classId);


    int count();
    
}
