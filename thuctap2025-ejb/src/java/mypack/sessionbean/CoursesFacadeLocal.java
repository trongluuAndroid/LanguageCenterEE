/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Local;
import java.util.List;
import mypack.entity.Courses;

/**
 *
 * @author Windows
 */
@Local
public interface CoursesFacadeLocal {

    void create(Courses courses);

    void edit(Courses courses);

    void remove(Courses courses);

    Courses find(Object id);

    List<Courses> findAll();

    List<Courses> findRange(int[] range);

    int count();
    
}
