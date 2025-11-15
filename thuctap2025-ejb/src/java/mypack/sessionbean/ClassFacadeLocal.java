package mypack.sessionbean;

import jakarta.ejb.Local;
import java.util.List;
import mypack.entity.Class;

@Local
public interface ClassFacadeLocal {

    void create(Class classEntity);

    void edit(Class classEntity);

    void remove(Class classEntity);

    Class find(Object id);

    List<Class> findAll();

    List<Class> findRange(int[] range);
List<Class> findByCourseId(int courseId);
List<Class> findByCourseID(int courseID);
List<Class> findByUserId(int userId);
    int count();
}