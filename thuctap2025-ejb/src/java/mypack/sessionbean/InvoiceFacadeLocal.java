/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Local;
import java.util.List;
import mypack.entity.Invoice;

/**
 *
 * @author Windows
 */
@Local
public interface InvoiceFacadeLocal {

    void create(Invoice invoice);

    void edit(Invoice invoice);

    void remove(Invoice invoice);

    Invoice find(Object id);

    List<Invoice> findAll();

    List<Invoice> findRange(int[] range);

    int count();
//    List<Invoice> findByUserAndClass(int userID, int classID);
    Invoice findByUserAndClass(int userID, int classID);
}
