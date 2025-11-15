/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Local;
import java.util.List;
import mypack.entity.Payment;

/**
 *
 * @author Windows
 */
@Local
public interface PaymentFacadeLocal {

    void create(Payment payment);

    void edit(Payment payment);

    void remove(Payment payment);

    Payment find(Object id);

    List<Payment> findAll();
// PaymentFacadeLocal.java

    boolean hasSuccessfulPayment(int userId, int classId);

    List<Payment> findRange(int[] range);

    List<Payment> findByInvoice(int invoiceId);

    int count();

}
