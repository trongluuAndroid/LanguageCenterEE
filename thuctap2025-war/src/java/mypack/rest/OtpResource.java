package mypack.rest;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Date;
import java.util.Map;
import mypack.entity.User;
import mypack.entity.UserOTP;
import mypack.sessionbean.UserFacadeLocal;
import mypack.sessionbean.UserOTPFacadeLocal;

@Path("otp")
@Stateless
public class OtpResource {

    @EJB
    private UserOTPFacadeLocal otpFacade;

    @EJB
    private UserFacadeLocal userFacade;

    // =================== LƯU OTP ===================
    @POST
    @Path("save")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveOtp(Map<String, String> request) {
        String email = request.get("email");
        String otpCode = request.get("otp");

        if (email == null || email.trim().isEmpty() || otpCode == null || otpCode.trim().isEmpty()) {
            return Response.status(400)
                    .entity("{\"error\": \"Email hoặc OTP không được để trống\"}")
                    .build();
        }

        try {
            User user = userFacade.findByEmail(email);
            if (user == null) {
                return Response.status(404)
                        .entity("{\"error\": \"Không tìm thấy người dùng với email này\"}")
                        .build();
            }

            // XÓA OTP CŨ (nếu có)
            otpFacade.deleteOldOtps(user);

            // TẠO OTP MỚI
            UserOTP otp = new UserOTP();
            otp.setUser(user);
            otp.setOtpCode(otpCode);
            otp.setOtpCreatedAt(new Date());
            otp.setOtpExpiry(new Date(System.currentTimeMillis() + 5 * 60 * 1000)); // 5 phút
            otp.setOtpAttempt(0);
            otp.setIsUsed(false);

            otpFacade.create(otp);

            return Response.ok("{\"message\": \"Lưu OTP thành công\"}").build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(500)
                    .entity("{\"error\": \"Lỗi server: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    // =================== XÁC THỰC OTP ===================
    @POST
@Path("verify")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response verifyOtp(Map<String, String> request) {
    String email = request.get("email");
    String otpCode = request.get("otp");

    if (email == null || otpCode == null) {
        return Response.status(400).entity("{\"error\": \"Thiếu thông tin\"}").build();
    }

    try {
        User user = userFacade.findByEmail(email);
        if (user == null) {
            return Response.status(404).entity("{\"error\": \"User không tồn tại\"}").build();
        }

        // Kiểm tra OTP hợp lệ
        UserOTP otp = otpFacade.findActiveOtp(user, otpCode);
        if (otp == null) {
            return Response.status(400)
                    .entity("{\"error\": \"OTP không hợp lệ hoặc đã hết hạn\"}").build();
        }

        // 1. Đánh dấu OTP đã dùng
        otp.setIsUsed(true);
        otpFacade.edit(otp);

        // 2. KÍCH HOẠT USER
        user.setIsActive(true);
        userFacade.edit(user);

        return Response.ok("{\"message\": \"Xác thực thành công! Tài khoản đã được kích hoạt.\"}").build();

    } catch (Exception e) {
        return Response.status(500)
                .entity("{\"error\": \"Lỗi xác thực: " + e.getMessage() + "\"}").build();
    }
}
}