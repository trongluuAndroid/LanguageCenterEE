/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Local;
import java.util.List;
import mypack.entity.RegisterCourse;

/**
 *
 * @author Windows
 */
@Local
public interface RegisterCourseFacadeLocal {

    void create(RegisterCourse registerCourse);

    void edit(RegisterCourse registerCourse);

    void remove(RegisterCourse registerCourse);

    RegisterCourse find(Object id);

    List<RegisterCourse> findAll();

    List<RegisterCourse> findRange(int[] range);

    int count();

    List<RegisterCourse> findByUserId(int userId);

    List<RegisterCourse> findByUser(int userId);

    List<RegisterCourse> findByClass(int classId);

    boolean isRegistered(int userId, int classId);

    List<RegisterCourse> findByClassId(int classId);

}
