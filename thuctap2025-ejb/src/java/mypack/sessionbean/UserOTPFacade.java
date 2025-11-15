/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import java.time.LocalDateTime;
import java.util.Date;
import mypack.entity.User;
import mypack.entity.UserOTP;

/**
 *
 * @author Windows
 */
@Stateless
public class UserOTPFacade extends AbstractFacade<UserOTP> implements UserOTPFacadeLocal {

    @PersistenceContext(unitName = "thuctap2025-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public UserOTPFacade() {
        super(UserOTP.class);
    }

    @Override
    public UserOTP findActiveOtp(User user, String otpCode) {
        try {
            return em.createQuery(
                    "SELECT o FROM UserOTP o WHERE o.user = :user "
                    + "AND o.otpCode = :otpCode "
                    + "AND o.isUsed = false "
                    + "AND o.otpExpiry > :now", UserOTP.class)
                    .setParameter("user", user)
                    .setParameter("otpCode", otpCode)
                    .setParameter("now", new Date())
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public void deleteOldOtps(User user) {
        em.createQuery("DELETE FROM UserOTP o WHERE o.user = :user AND o.isUsed = false")
                .setParameter("user", user)
                .executeUpdate();
    }

    public UserOTP findActiveOtpByPurpose(User user, String otpCode, String purpose) {
        try {
            return em.createQuery(
                    "SELECT o FROM UserOTP o "
                    + "WHERE o.user = :user "
                    + "AND o.otpCode = :otpCode "
                    + "AND o.purpose = :purpose "
                    + "AND o.isUsed = false "
                    + "AND o.otpExpiry > :now", UserOTP.class)
                    .setParameter("user", user)
                    .setParameter("otpCode", otpCode)
                    .setParameter("purpose", purpose)
                    .setParameter("now", new Date())
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    // XÓA OTP CŨ THEO USER
 public UserOTP findByUser(User user) {
        try {
            return em.createQuery("SELECT o FROM UserOTP o WHERE o.user = :user", UserOTP.class)
                    .setParameter("user", user)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
