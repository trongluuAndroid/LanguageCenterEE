//package mypack.sessionbean;
//
//import jakarta.annotation.Resource;
//import jakarta.ejb.Stateless;
//import jakarta.mail.*;
//import jakarta.mail.internet.InternetAddress;
//import jakarta.mail.internet.MimeMessage;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.PersistenceContext;
//import java.util.Calendar;
//import java.util.Properties;
//import java.util.Random;
//import mypack.entity.User;
//import mypack.entity.UserOTP;
//
//@Stateless
//public class OtpService {
//
//    @PersistenceContext(unitName = "thuctap2025-ejbPU")
//    private EntityManager em;
//
//    @Resource(name = "mail/FlatCenter")
//    private Session mailSession;
//
//    private String generateOTP() {
//        int otp = 100000 + new Random().nextInt(900000);
//        return String.valueOf(otp);
//    }
//
//    public void sendOtp(User user) {
//        // Xóa OTP cũ chưa dùng
//        em.createQuery("DELETE FROM UserOTP u WHERE u.user = :usr AND u.isUsed = false")
//                .setParameter("usr", user)
//                .executeUpdate();
//
//        // Tạo OTP mới
//        String otpCode = generateOTP();
//        Calendar cal = Calendar.getInstance();
//        cal.add(Calendar.MINUTE, 5);
//
//        UserOTP otp = new UserOTP();
//        otp.setUser(user);
//        otp.setOtpCode(otpCode);
//        otp.setOtpExpiry(cal.getTime());
//        otp.setIsUsed(false);
//        em.persist(otp);
//
//        try {
//            // ✅ Bổ sung cấu hình tin cậy SSL
//            Properties props = mailSession.getProperties();
//            props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
//            props.put("mail.smtp.ssl.checkserveridentity", "false");
//            props.put("mail.smtp.starttls.enable", "true");
//            props.put("mail.smtp.auth", "true");
//
//            Message msg = new MimeMessage(mailSession);
//            msg.setRecipient(Message.RecipientType.TO, new InternetAddress(user.getEmail()));
//            msg.setSubject("Mã OTP xác thực - FlatCenter");
//            msg.setText(
//                    "Xin chào " + (user.getFullName() != null ? user.getFullName() : "bạn") + ",\n\n"
//                    + "Mã OTP của bạn là: " + otpCode + "\n"
//                    + "Mã này sẽ hết hạn sau 5 phút.\n\n"
//                    + "Trân trọng,\nFlatCenter"
//            );
//
//            Transport.send(msg);
//            System.out.println("✅ Đã gửi OTP thành công tới " + user.getEmail());
//
//        } catch (Exception e) {
//            System.err.println("❌ Lỗi khi gửi OTP: " + e.getMessage());
//            e.printStackTrace();
//        }
//    }
//
//    public boolean verifyOtp(User user, String otpCode) {
//        try {
//            UserOTP otp = em.createQuery(
//                    "SELECT u FROM UserOTP u WHERE u.user = :usr AND u.otpCode = :code AND u.isUsed = false",
//                    UserOTP.class)
//                    .setParameter("usr", user)
//                    .setParameter("code", otpCode)
//                    .getSingleResult();
//
//            // Kiểm tra hết hạn
//            if (otp.getOtpExpiry().before(Calendar.getInstance().getTime())) {
//                return false;
//            }
//
//            otp.setIsUsed(true);
//            em.merge(otp);
//            return true;
//        } catch (Exception e) {
//            return false;
//        }
//    }
//}
