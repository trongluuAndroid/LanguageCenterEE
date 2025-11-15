/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Local;
import java.util.List;
import mypack.entity.ParentChild;

/**
 *
 * @author Windows
 */
@Local
public interface ParentChildFacadeLocal {

    void create(ParentChild parentChild);

    void edit(ParentChild parentChild);

    void remove(ParentChild parentChild);

    ParentChild find(Object id);

    List<ParentChild> findAll();

    List<ParentChild> findRange(int[] range);
    int removeByStudentId(Integer studentId);
    int removeByParentId(Integer parentId);
    int count();
    ParentChild findByParentId(Integer parentId);
    ParentChild findByStudentId(Integer studentId);
}
