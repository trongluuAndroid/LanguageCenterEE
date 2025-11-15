/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Local;
import java.util.List;
import mypack.entity.Point;

/**
 *
 * @author Windows
 */
@Local
public interface PointFacadeLocal {

    void create(Point point);

    void edit(Point point);

    void remove(Point point);

    Point find(Object id);

    List<Point> findAll();

    List<Point> findRange(int[] range);
    List<Point> findByClassAndNote(int classId, String note);
    List<Point> findByClassId(int classId);
    Point findByUserClassAndNote(int userId, int classId, String note);
    Point findByUserAndClass(int userId, int classId);
    List<Point> findByUserId(int userId);
List<Object[]> findByClassWithStudentName(int classId);
    int count();

}
