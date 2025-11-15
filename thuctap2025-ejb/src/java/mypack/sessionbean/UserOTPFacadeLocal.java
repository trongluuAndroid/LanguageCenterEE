/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Local;
import java.util.List;
import mypack.entity.User;
import mypack.entity.UserOTP;

/**
 *
 * @author Windows
 */
@Local
public interface UserOTPFacadeLocal {

    void create(UserOTP userOTP);

    void edit(UserOTP userOTP);

    void remove(UserOTP userOTP);

    UserOTP find(Object id);

    List<UserOTP> findAll();

    List<UserOTP> findRange(int[] range);
 UserOTP findActiveOtpByPurpose(User user, String otpCode, String purpose);
  UserOTP findByUser(User user);
    UserOTP findActiveOtp(User user, String otpCode);
void deleteOldOtps(User user);
    int count();

}
