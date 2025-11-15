/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.rest;

import mypack.dto.LoginDtos;
import jakarta.ejb.EJB;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.Map;
import mypack.entity.Role;
import mypack.entity.User;
import mypack.entity.UserOTP;
import mypack.sessionbean.RoleFacadeLocal;
import mypack.sessionbean.UserFacadeLocal;
import mypack.sessionbean.UserOTPFacadeLocal;
import java.util.Date;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import mypack.entity.ParentChild;
import mypack.sessionbean.ParentChildFacade;
import mypack.sessionbean.ParentChildFacadeLocal;
import jakarta.ws.rs.PathParam;
@Path("/users")
public class UserResource {

    @EJB
    private UserOTPFacadeLocal UserOTPFacade;

    @EJB
    private UserFacadeLocal UserFacade;
    @EJB
    private RoleFacadeLocal RoleFacade;
    @EJB
    private ParentChildFacadeLocal ParentChildFacade;

    @GET
    @Path("/list")
    @Produces(MediaType.APPLICATION_JSON)
    public List<User> getAllCourses() {
        return UserFacade.findAll();
    }

    @POST
    @Path("/login")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(LoginDtos request) {
        // 1. Kiểm tra request null
        if (request == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Json.createObjectBuilder()
                            .add("message", "Request body bị null")
                            .build())
                    .build();
        }

        String userName = request.getUserName();
        String password = request.getPassword();

        // 2. Kiểm tra username/password rỗng
        if (userName == null || userName.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Json.createObjectBuilder()
                            .add("message", "Tên đăng nhập và mật khẩu không được để trống")
                            .build())
                    .build();
        }

        // 3. Gọi hàm kiểm tra đăng nhập
        User user = UserFacade.checkLogin(userName.trim(), password.trim());

        // 4. Kiểm tra user tồn tại
        if (user == null) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity(Json.createObjectBuilder()
                            .add("message", "Sai tên đăng nhập hoặc mật khẩu")
                            .build())
                    .build();
        }

        // 5. KIỂM TRA isActive → BẮT BUỘC ĐÃ XÁC MINH OTP
        if (!Boolean.TRUE.equals(user.getIsActive())) {
            return Response.status(Response.Status.FORBIDDEN) // 403
                    .entity(Json.createObjectBuilder()
                            .add("message", "Tài khoản chưa được kích hoạt. Vui lòng kiểm tra email để xác minh OTP.")
                            .build())
                    .build();
        }

        // 6. Lấy role
        String roleName = "";
        if (user.getRoleID() != null && user.getRoleID().getRoleName() != null) {
            roleName = user.getRoleID().getRoleName();
        }

        // 7. Tạo response thành công
        JsonObject response = Json.createObjectBuilder()
                .add("message", "Đăng nhập thành công")
                .add("userID", user.getUserID())
                .add("userName", user.getUserName())
                .add("fullName", user.getFullName() == null ? "" : user.getFullName())
                .add("email", user.getEmail() == null ? "" : user.getEmail())
                .add("phone", user.getPhone() == null ? "" : user.getPhone())
                .add("avatar", user.getAvatar() == null ? "" : user.getAvatar())
                .add("roleName", roleName)
                .build();

        System.out.println("LOGIN SUCCESS: " + response.toString());
        return Response.ok(response).build();
    }

    @POST
    @Path("/register")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response register(User user) {
        try {
            // 1. Kiểm tra bắt buộc
            if (user.getUserName() == null || user.getUserName().trim().isEmpty()
                    || user.getPassword() == null || user.getPassword().trim().isEmpty()
                    || user.getEmail() == null || user.getEmail().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\":\"Thiếu thông tin bắt buộc\"}").build();
            }

            // 2. Kiểm tra trùng username/email
            if (UserFacade.findByUserName(user.getUserName()) != null) {
                return Response.status(Response.Status.CONFLICT)
                        .entity("{\"error\":\"Tên đăng nhập đã tồn tại\"}").build();
            }
            if (UserFacade.findByEmail(user.getEmail()) != null) {
                return Response.status(Response.Status.CONFLICT)
                        .entity("{\"error\":\"Email đã được sử dụng\"}").build();
            }

            // 3. Gán role + avatar
            if (user.getRoleID() == null) {
                Role defaultRole = RoleFacade.find(2);
                user.setRoleID(defaultRole);
            }
            if (user.getAvatar() == null || user.getAvatar().isEmpty()) {
                user.setAvatar("default.png");
            }

            // 4. CHƯA KÍCH HOẠT
            user.setIsActive(false);

            // 5. Lưu tạm vào DB
            UserFacade.create(user);

            return Response.status(Response.Status.CREATED)
                    .entity("{\"message\":\"Vui lòng kiểm tra email để xác minh OTP\"}")
                    .build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Lỗi server\"}").build();
        }
    }

    @GET
    @Path("/check-pending")
    @Produces(MediaType.APPLICATION_JSON)
    public Response checkPendingUser(
            @QueryParam("userName") String userName,
            @QueryParam("email") String email) {

        // BẮT BUỘC: CÓ ÍT NHẤT 1 TRONG 2
        if ((userName == null || userName.trim().isEmpty())
                && (email == null || email.trim().isEmpty())) {
            return Response.status(400)
                    .entity("{\"error\":\"Vui lòng cung cấp userName hoặc email\"}")
                    .build();
        }

        User user = null;

        // ƯU TIÊN KIỂM TRA userName TRƯỚC
        if (userName != null && !userName.trim().isEmpty()) {
            user = UserFacade.findByUserName(userName.trim());
        }

        // NẾU KHÔNG CÓ → KIỂM TRA email
        if (user == null && email != null && !email.trim().isEmpty()) {
            user = UserFacade.findByEmail(email.trim());
        }

        // TRƯỜNG HỢP: TỒN TẠI + CHƯA KÍCH HOẠT
        if (user != null && Boolean.FALSE.equals(user.getIsActive())) {
            JsonObject json = Json.createObjectBuilder()
                    .add("exists", true)
                    .add("email", user.getEmail())
                    .build();

            return Response.ok(json).build();
        }

        // KHÔNG TỒN TẠI HOẶC ĐÃ KÍCH HOẠT
        JsonObject json = Json.createObjectBuilder()
                .add("exists", false)
                .build();

        return Response.ok(json).build();
    }

   @POST
@Path("/delete-pending")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response deletePendingUser(Map<String, String> req) {
    String email = req.get("email");
    if (email == null || email.trim().isEmpty()) {
        return Response.status(400)
                .entity(Map.of("error", "Thiếu email"))
                .build();
    }

    try {
        // 1. TÌM USER THEO EMAIL (HỌC SINH)
        User student = UserFacade.findByEmail(email.trim());
        if (student == null) {
            return Response.status(404)
                    .entity(Map.of("error", "Không tìm thấy tài khoản học sinh"))
                    .build();
        }

        if (Boolean.TRUE.equals(student.getIsActive())) {
            return Response.status(403)
                    .entity(Map.of("error", "Tài khoản học sinh đã được kích hoạt"))
                    .build();
        }

        int deletedCount = 0;
        StringBuilder log = new StringBuilder("XÓA PENDING: ");

        // 2. TÌM PHỤ HUYNH QUA QUAN HỆ
        ParentChild relation = ParentChildFacade.findByStudentId(student.getUserID());
        User parent = null;

        if (relation != null) {
            parent = relation.getParentID();
            log.append("Học sinh ID=").append(student.getUserID())
               .append(" → Phụ huynh ID=").append(parent.getUserID()).append("; ");
        }

        // 3. XÓA OTP CỦA HỌC SINH
        UserOTP studentOtp = UserOTPFacade.findByUser(student);
        if (studentOtp != null) {
            UserOTPFacade.remove(studentOtp);
            log.append("OTP học sinh; ");
        }

        // 4. XÓA QUAN HỆ
        if (relation != null) {
            ParentChildFacade.remove(relation);
            log.append("Quan hệ ParentChild; ");
        }

        // 5. XÓA TÀI KHOẢN HỌC SINH
        UserFacade.remove(student);
        deletedCount++;
        log.append("User học sinh; ");

        // 6. XÓA TÀI KHOẢN PHỤ HUYNH (nếu tồn tại)
        if (parent != null) {
            // XÓA OTP CỦA PHỤ HUYNH (nếu có)
            UserOTP parentOtp = UserOTPFacade.findByUser(parent);
            if (parentOtp != null) {
                UserOTPFacade.remove(parentOtp);
            }

            // XÓA TẤT CẢ QUAN HỆ CỦA PHỤ HUYNH (nếu có con khác)
            ParentChildFacade.removeByParentId(parent.getUserID());

            // XÓA PHỤ HUYNH
            UserFacade.remove(parent);
            deletedCount++;
            log.append("User phụ huynh; ");
        }

        // 7. LOG VÀ TRẢ KẾT QUẢ
        System.out.println(log.toString());
        return Response.ok(Map.of(
                "message", "Đã xóa hoàn toàn tài khoản chưa kích hoạt và phụ huynh liên quan",
                "deletedUsers", deletedCount,
                "studentEmail", email
        )).build();

    } catch (Exception e) {
        e.printStackTrace();
        return Response.status(500)
                .entity(Map.of("error", "Lỗi server: " + e.getMessage()))
                .build();
    }
}
// ================= GỬI OTP ĐỔI MẬT KHẨU (Flutter gửi email, backend chỉ lưu) =================
    @POST
    @Path("/forgot-password")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response forgotPassword(Map<String, String> req) {
        String email = req.get("email");
        if (email == null || email.trim().isEmpty()) {
            return Response.status(400)
                    .entity("{\"error\":\"Email không được để trống\"}")
                    .build();
        }

        try {
            User user = UserFacade.findByEmail(email.trim());
            if (user == null) {
                return Response.status(404)
                        .entity("{\"error\":\"Không tìm thấy tài khoản với email này\"}")
                        .build();
            }

            // XÓA OTP CŨ (nếu có)
            UserOTP oldOtp = UserOTPFacade.findByUser(user);
            if (oldOtp != null) {
                UserOTPFacade.remove(oldOtp);
            }

            // TẠO OTP MỚI (Flutter đã tạo và gửi email)
            // Ở đây chỉ lưu OTP do Flutter gửi lên
            String otp = req.get("otp"); // Flutter gửi kèm OTP
            if (otp == null || otp.length() != 6) {
                return Response.status(400)
                        .entity("{\"error\":\"OTP không hợp lệ\"}")
                        .build();
            }

            UserOTP otpEntity = new UserOTP();
            otpEntity.setUser(user);
            otpEntity.setOtpCode(otp);
            otpEntity.setOtpCreatedAt(new Date());
            otpEntity.setOtpExpiry(new Date(System.currentTimeMillis() + 5 * 60 * 1000)); // 5 phút
            otpEntity.setIsUsed(false);
            otpEntity.setPurpose("RESET_PASSWORD"); // Đánh dấu mục đích
            UserOTPFacade.create(otpEntity);

            return Response.ok("{\"message\":\"OTP đã được lưu. Vui lòng kiểm tra email.\"}")
                    .build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(500)
                    .entity("{\"error\":\"Lỗi hệ thống\"}")
                    .build();
        }
    }

// ================= ĐẶT LẠI MẬT KHẨU SAU KHI XÁC MINH OTP =================
    @POST
    @Path("/reset-password")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response resetPassword(Map<String, String> req) {
        String email = req.get("email");
        String otp = req.get("otp");
        String newPassword = req.get("newPassword");

        if (email == null || otp == null || newPassword == null || newPassword.length() < 6) {
            return Response.status(400)
                    .entity("{\"error\":\"Thông tin không hợp lệ\"}")
                    .build();
        }

        try {
            User user = UserFacade.findByEmail(email.trim());
            if (user == null) {
                return Response.status(404)
                        .entity("{\"error\":\"Tài khoản không tồn tại\"}")
                        .build();
            }

            UserOTP otpEntity = UserOTPFacade.findActiveOtpByPurpose(user, otp.trim(), "RESET_PASSWORD");
            if (otpEntity == null) {
                return Response.status(400)
                        .entity("{\"error\":\"Mã OTP không hợp lệ hoặc đã hết hạn\"}")
                        .build();
            }

            // BỎ MÃ HÓA → LƯU TRỰC TIẾP
            user.setPassword(newPassword.trim());

            UserFacade.edit(user);

            // ĐÁNH DẤU OTP ĐÃ DÙNG
            otpEntity.setIsUsed(true);
            UserOTPFacade.edit(otpEntity);

            return Response.ok("{\"message\":\"Đặt lại mật khẩu thành công!\"}")
                    .build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(500)
                    .entity("{\"error\":\"Lỗi đặt lại mật khẩu\"}")
                    .build();
        }
    }


    @POST
    @Path("create-parent")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createParentAccount(Map<String, String> req) {
        String studentEmail = req.get("studentEmail");
        String parentUserName = req.get("parentUserName");
        String parentPassword = req.get("parentPassword");
        String parentFullName = req.get("parentFullName");
        String parentEmail = req.get("parentEmail");

        if (studentEmail == null || parentUserName == null || parentPassword == null) {
            return Response.status(400)
                .entity(Map.of("error", "Thiếu thông tin"))
                .build();
        }

        try {
            // Tìm học sinh
            User student = UserFacade.findByEmail(studentEmail);
            if (student == null) {
                return Response.status(404)
                    .entity(Map.of("error", "Không tìm thấy học sinh"))
                    .build();
            }

            // Kiểm tra trùng
            if (UserFacade.findByUserName(parentUserName) != null) {
                return Response.status(409)
                    .entity(Map.of("error", "Tên đăng nhập đã tồn tại"))
                    .build();
            }
            if (parentEmail != null && UserFacade.findByEmail(parentEmail) != null) {
                return Response.status(409)
                    .entity(Map.of("error", "Email đã được sử dụng"))
                    .build();
            }

            // Tạo phụ huynh
            User parent = new User();
            parent.setUserName(parentUserName);
            parent.setPassword(parentPassword); // NÊN HASH SAU
            parent.setFullName(parentFullName);
            parent.setEmail(parentEmail);
            parent.setPhone(req.get("parentPhone"));
            parent.setAvatar("default.png");
            parent.setIsActive(true);

            Role parentRole = RoleFacade.findByName("Parents");
            if (parentRole == null) {
                return Response.status(500)
                    .entity(Map.of("error", "Không tìm thấy role Parents"))
                    .build();
            }
            parent.setRoleID(parentRole);

            UserFacade.create(parent);

            // Tạo quan hệ ParentChild
            ParentChild pc = new ParentChild();
            pc.setParentID(parent);
            pc.setStudentID(student);
            pc.setDescription("Phụ huynh tự động tạo từ hệ thống");
            ParentChildFacade.create(pc);

            return Response.status(201)
                .entity(Map.of(
                    "message", "Tạo tài khoản phụ huynh thành công",
                    "parentId", parent.getUserID()
                ))
                .build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(500)
                .entity(Map.of("error", "Lỗi server: " + e.getMessage()))
                .build();
        }
    }

    // ========================================
    // 2. API TẠO QUAN HỆ PARENT-CHILD
    // ========================================
    @POST
    @Path("parentchild/create")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createParentChild(Map<String, Object> req) {
        Integer parentId = null;
        Integer studentId = null;
        String description = null;

        try {
            Object parentObj = req.get("parentID");  // Flutter gửi "parentID"
            Object studentObj = req.get("studentID"); // Flutter gửi "studentID"
            Object descObj = req.get("description");

            // Ép kiểu an toàn
            if (parentObj instanceof Number) parentId = ((Number) parentObj).intValue();
            else if (parentObj instanceof String) parentId = Integer.parseInt((String) parentObj);

            if (studentObj instanceof Number) studentId = ((Number) studentObj).intValue();
            else if (studentObj instanceof String) studentId = Integer.parseInt((String) studentObj);

            if (descObj instanceof String) description = (String) descObj;

            if (parentId == null || studentId == null) {
                return Response.status(400)
                    .entity(Map.of("error", "Thiếu hoặc sai định dạng parentID/studentID"))
                    .build();
            }

            User parent = UserFacade.find(parentId);
            User student = UserFacade.find(studentId);

            if (parent == null || student == null) {
                return Response.status(404)
                    .entity(Map.of("error", "Không tìm thấy phụ huynh hoặc học sinh"))
                    .build();
            }

            ParentChild pc = new ParentChild();
            pc.setParentID(parent);
            pc.setStudentID(student);
            pc.setDescription(description != null ? description : "Phụ huynh của học sinh");

            ParentChildFacade.create(pc);

            return Response.ok(Json.createObjectBuilder()
                .add("message", "Liên kết phụ huynh - học sinh thành công")
                .build())
                .build();

        } catch (NumberFormatException e) {
            return Response.status(400)
                .entity(Map.of("error", "parentID hoặc studentID không phải số"))
                .build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(500)
                .entity(Map.of("error", "Lỗi server"))
                .build();
        }
    }
    // ========================================
// API: LẤY THÔNG TIN HỌC SINH QUA PHỤ HUYNH
// ========================================
@GET
@Path("/parent/{parentId}/student")
@Produces(MediaType.APPLICATION_JSON)
public Response getStudentByParent(@PathParam("parentId") Integer parentId) {  
    // 1. Kiểm tra parentId hợp lệ
    if (parentId == null || parentId <= 0) {
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(Json.createObjectBuilder()
                        .add("error", "parentId không hợp lệ")
                        .build())
                .build();
    }

    try {
        // 2. Tìm quan hệ ParentChild
        ParentChild pc = ParentChildFacade.findByParentId(parentId);
        if (pc == null || pc.getStudentID() == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Json.createObjectBuilder()
                            .add("message", "Không tìm thấy học sinh liên kết với phụ huynh này")
                            .build())
                    .build();
        }

        // 3. Lấy thông tin học sinh
        User student = pc.getStudentID();
        if (student == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(Json.createObjectBuilder()
                            .add("error", "Học sinh không tồn tại")
                            .build())
                    .build();
        }

        // 4. Lấy roleName
        String roleName = "";
        if (student.getRoleID() != null && student.getRoleID().getRoleName() != null) {
            roleName = student.getRoleID().getRoleName();
        }

        // 5. Trả về JSON
        JsonObject response = Json.createObjectBuilder()
                .add("userID", student.getUserID())
                .add("userName", student.getUserName() != null ? student.getUserName() : "")
                .add("fullName", student.getFullName() != null ? student.getFullName() : "")
                .add("email", student.getEmail() != null ? student.getEmail() : "")
                .add("phone", student.getPhone() != null ? student.getPhone() : "")
                .add("avatar", student.getAvatar() != null ? student.getAvatar() : "")
                .add("roleName", roleName)
                .build();

        return Response.ok(response).build();

    } catch (Exception e) {
        e.printStackTrace();
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(Json.createObjectBuilder()
                        .add("error", "Lỗi server: " + e.getMessage())
                        .build())
                .build();
    }
}
@PUT
@Path("/update-profile")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response updateProfile(Map<String, Object> req) {
    Integer userId = null;
    String fullName = null;
    String phone = null;
    String email = null;
    String userName = null;
    String password = null;

    try {
        // 1. LẤY userID
        Object idObj = req.get("userID");
        if (idObj instanceof Number) userId = ((Number) idObj).intValue();
        else if (idObj instanceof String) userId = Integer.parseInt((String) idObj);

        if (userId == null) {
            return Response.status(400)
                    .entity(Json.createObjectBuilder().add("error", "Thiếu userID").build())
                    .build();
        }

        // 2. TÌM USER TRONG DB
        User user = UserFacade.find(userId);
        if (user == null) {
            return Response.status(404)
                    .entity(Json.createObjectBuilder().add("error", "Không tìm thấy người dùng").build())
                    .build();
        }

        // 3. LẤY DỮ LIỆU MỚI
        fullName = req.get("fullName") != null ? req.get("fullName").toString().trim() : null;
        phone = req.get("phone") != null ? req.get("phone").toString().trim() : null;
        email = req.get("email") != null ? req.get("email").toString().trim() : null;
        userName = req.get("userName") != null ? req.get("userName").toString().trim() : null;
        password = req.get("password") != null ? req.get("password").toString().trim() : null;

        boolean hasChanges = false;

        // 4. CẬP NHẬT TỪNG TRƯỜNG
        if (fullName != null && !fullName.isEmpty() && !fullName.equals(user.getFullName())) {
            user.setFullName(fullName);
            hasChanges = true;
        }

        if (phone != null && !phone.isEmpty() && !phone.equals(user.getPhone())) {
            user.setPhone(phone);
            hasChanges = true;
        }

        if (email != null && !email.isEmpty() && !email.equals(user.getEmail())) {
            // KIỂM TRA EMAIL TRÙNG (ngoại trừ chính nó)
            User existingEmail = UserFacade.findByEmail(email);
            if (existingEmail != null && !existingEmail.getUserID().equals(user.getUserID())) {
                return Response.status(409)
                        .entity(Json.createObjectBuilder().add("error", "Email đã được sử dụng").build())
                        .build();
            }
            user.setEmail(email);
            hasChanges = true;
        }

        if (userName != null && !userName.isEmpty() && !userName.equals(user.getUserName())) {
            // KIỂM TRA USERNAME TRÙNG
            User existingUser = UserFacade.findByUserName(userName);
            if (existingUser != null && !existingUser.getUserID().equals(user.getUserID())) {
                return Response.status(409)
                        .entity(Json.createObjectBuilder().add("error", "Tên đăng nhập đã tồn tại").build())
                        .build();
            }
            user.setUserName(userName);
            hasChanges = true;
        }

        if (password != null && !password.isEmpty()) {
            user.setPassword(password); // LƯU TRỰC TIẾP (nếu không mã hóa)
            hasChanges = true;
        }

        // 5. CHỈ GỌI edit() NẾU CÓ THAY ĐỔI
        if (hasChanges) {
            UserFacade.edit(user); // ← BÂY GIỜ SẼ LƯU VÀO DB
            System.out.println("CSDL ĐÃ CẬP NHẬT: " + user.getUserName());
        } else {
            System.out.println("Không có thay đổi để cập nhật");
        }

        return Response.ok(Json.createObjectBuilder()
                .add("message", "Cập nhật thành công")
                .build())
                .build();

    } catch (Exception e) {
        e.printStackTrace();
        return Response.status(500)
                .entity(Json.createObjectBuilder().add("error", "Lỗi server: " + e.getMessage()).build())
                .build();
    }
}
@POST
@Path("/check-username")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response checkUsername(Map<String, String> req) {
    String userName = req.get("userName");
    if (userName == null || userName.trim().isEmpty()) {
        return Response.status(400)
                .entity(Json.createObjectBuilder().add("error", "Thiếu tên đăng nhập").build())
                .build();
    }

    User user = UserFacade.findByUserName(userName.trim());
    return Response.ok(Json.createObjectBuilder()
            .add("exists", user != null)
            .build())
            .build();
}
}
