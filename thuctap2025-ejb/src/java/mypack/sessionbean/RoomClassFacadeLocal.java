/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Local;
import java.util.List;
import mypack.entity.RoomClass;

/**
 *
 * @author Windows
 */
@Local
public interface RoomClassFacadeLocal {

    void create(RoomClass roomClass);

    void edit(RoomClass roomClass);

    void remove(RoomClass roomClass);

    RoomClass find(Object id);

    List<RoomClass> findAll();

    List<RoomClass> findRange(int[] range);

    int count();
    
}
