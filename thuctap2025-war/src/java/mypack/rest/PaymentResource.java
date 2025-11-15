//package mypack.rest;
//
//import mypack.dto.PaymentDTO;
//import jakarta.ejb.EJB;
//import jakarta.ws.rs.*;
//import jakarta.ws.rs.core.MediaType;
//import jakarta.ws.rs.core.Response;
//import java.math.BigDecimal;
//import java.util.Date;
//import java.util.List;
//import java.util.stream.Collectors;
//import mypack.dto.ExtraData;
//import mypack.dto.MoMoIPNModel;
//import mypack.entity.Courses;
//import mypack.entity.Invoice;
//import mypack.entity.Payment;
//import mypack.entity.RegisterCourse;
//import mypack.entity.User;
//import mypack.sessionbean.ClassFacadeLocal;
//import mypack.sessionbean.CoursesFacadeLocal;
//
//import mypack.sessionbean.InvoiceFacadeLocal;
//import mypack.sessionbean.PaymentFacadeLocal;
//import mypack.sessionbean.RegisterCourseFacadeLocal; // ĐÃ THÊM
//import mypack.sessionbean.UserFacadeLocal;
//
//@Path("/payment")
//@Produces(MediaType.APPLICATION_JSON)
//@Consumes(MediaType.APPLICATION_JSON)
//public class PaymentResource {
//
//    @EJB
//    private PaymentFacadeLocal paymentFacade;
//
//    @EJB
//    private InvoiceFacadeLocal invoiceFacade;
//
//    @EJB
//    private RegisterCourseFacadeLocal registerCourseFacade; // ĐÃ THÊM
//
//    @EJB
//    private UserFacadeLocal userFacade;
//
//    @EJB
//    private ClassFacadeLocal classFacade;
//
//    @EJB
//    private CoursesFacadeLocal coursesFacade;
//
//    // ĐÃ THÊM
//    // GET all
//    @GET
//    @Path("/list")
//    public List<PaymentDTO> getAllPayments() {
//        List<Payment> payments = paymentFacade.findAll();
//        return payments.stream().map(p -> new PaymentDTO(
//                p.getInvoiceID() != null ? p.getInvoiceID().getInvoiceID() : null,
//                p.getPaymentmethod(),
//                p.getPaymentdate(),
//                p.getAmount(),
//                p.getStatus()
//        )).collect(Collectors.toList());
//    }
//
//    // GET by ID
//    @GET
//    @Path("/{id}")
//    public Response getPaymentById(@PathParam("id") int id) {
//        Payment p = paymentFacade.find(id);
//        if (p == null) {
//            return Response.status(Response.Status.NOT_FOUND).entity("{\"error\":\"Payment not found\"}").build();
//        }
//        PaymentDTO dto = new PaymentDTO(
//                p.getInvoiceID() != null ? p.getInvoiceID().getInvoiceID() : null,
//                p.getPaymentmethod(),
//                p.getPaymentdate(),
//                p.getAmount(),
//                p.getStatus()
//        );
//        return Response.ok(dto).build();
//    }
//
//    // CREATE
//    @POST
//    @Path("/create")
//    public Response createPayment(PaymentDTO dto) {
//        try {
//            // === VALIDATE INPUT ===
//            if (dto.getInvoiceID() == null || dto.getInvoiceID() <= 0) {
//                return Response.status(Response.Status.BAD_REQUEST)
//                        .entity("{\"error\":\"invoiceID là bắt buộc và phải > 0!\"}")
//                        .build();
//            }
//
//            BigDecimal amount = dto.getAmount();
//            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
//                return Response.status(Response.Status.BAD_REQUEST)
//                        .entity("{\"error\":\"Số tiền thanh toán phải > 0!\"}")
//                        .build();
//            }
//
//            String method = dto.getPaymentMethod();
//            if (method == null || method.trim().isEmpty()) {
//                return Response.status(Response.Status.BAD_REQUEST)
//                        .entity("{\"error\":\"Phương thức thanh toán không được để trống!\"}")
//                        .build();
//            }
//
//            // === TÌM INVOICE ===
//            Invoice invoice = invoiceFacade.find(dto.getInvoiceID());
//            if (invoice == null) {
//                return Response.status(Response.Status.BAD_REQUEST)
//                        .entity("{\"error\":\"Không tìm thấy hóa đơn với ID: " + dto.getInvoiceID() + "\"}")
//                        .build();
//            }
//
//            // === TẠO ENTITY ===
//            Payment payment = new Payment();
//            payment.setInvoiceID(invoice);
//            payment.setPaymentmethod(method.trim());
//            payment.setPaymentdate(dto.getPaymentDate() != null ? dto.getPaymentDate() : new Date());
//            payment.setAmount(amount);
//            payment.setStatus(dto.isStatus()); // ✅ set trước khi lưu
//
//            // === LƯU DB ===
//            paymentFacade.create(payment);
//
//            // === GHI DANH NẾU status = true ===
//            if (Boolean.TRUE.equals(payment.getStatus())) {
//                enrollIfNeeded(invoice, payment.getPaymentID());
//            }
//
//            return Response.status(Response.Status.CREATED)
//                    .entity("{\"message\":\"Tạo thanh toán thành công\", \"paymentID\":" + payment.getPaymentID() + "}")
//                    .build();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
//                    .entity("{\"error\":\"Lỗi tạo thanh toán: " + e.getMessage() + "\"}")
//                    .build();
//        }
//    }
//
//    // UPDATE (ADMIN SỬA TAY)
//    @PUT
//    @Path("/update/{id}")
//    public Response updatePayment(@PathParam("id") int id, PaymentDTO dto) {
//        try {
//            if (dto == null) {
//                return Response.status(400)
//                        .entity("{\"error\":\"Dữ liệu đầu vào không hợp lệ\"}")
//                        .build();
//            }
//
//            Payment existing = paymentFacade.find(id);
//            if (existing == null) {
//                return Response.status(404)
//                        .entity("{\"error\":\"Không tìm thấy thanh toán\"}")
//                        .build();
//            }
//
//            // === CẬP NHẬT ===
//            if (dto.getPaymentMethod() != null && !dto.getPaymentMethod().trim().isEmpty()) {
//                existing.setPaymentmethod(dto.getPaymentMethod().trim());
//            }
//            if (dto.getPaymentDate() != null) {
//                existing.setPaymentdate(dto.getPaymentDate());
//            }
//            if (dto.getAmount() != null && dto.getAmount().compareTo(BigDecimal.ZERO) > 0) {
//                existing.setAmount(dto.getAmount());
//            }
//
//            boolean oldStatus = Boolean.TRUE.equals(existing.getStatus());
//
//            boolean newStatus = dto.isStatus();
//            existing.setStatus(newStatus);
//
//            paymentFacade.edit(existing);
//
//            // === GHI DANH KHI CHUYỂN false → true ===
//            if (!oldStatus && newStatus) {
//                enrollIfNeeded(existing.getInvoiceID(), existing.getPaymentID());
//            }
//
//            return Response.ok("{\"message\":\"Cập nhật thành công\"}").build();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return Response.status(500)
//                    .entity("{\"error\":\"Lỗi cập nhật: " + e.getMessage() + "\"}")
//                    .build();
//        }
//    }
//
//    // ======== HÀM GHI DANH CHUNG (DÙNG ENTITY) ========
//    private void enrollIfNeeded(Invoice invoice, int paymentId) {
//        try {
//            // === Lấy thông tin cơ bản từ invoice ===
//            User user = invoice.getUserID();
//            mypack.entity.Class classObj = invoice.getClassID();
//
//            if (user == null || classObj == null) {
//                System.err.println("❌ Thiếu user hoặc class trong invoice!");
//                return;
//            }
//
//            int userId = user.getUserID();
//            int classId = classObj.getClassID();
//
//            // === Kiểm tra đã ghi danh chưa ===
//            if (registerCourseFacade.isRegistered(userId, classId)) {
//                System.out.println("⚠️ ĐÃ GHI DANH: User " + userId + " vào lớp " + classId);
//                return;
//            }
//
//            // === Lấy lại entity dưới dạng managed từ Facade ===
//            User managedUser = userFacade.find(userId);
//            mypack.entity.Class managedClass = classFacade.find(classId);
//            Courses managedCourse = coursesFacade.find(managedClass.getCourseID().getCourseID());
//
//            if (managedUser == null || managedClass == null || managedCourse == null) {
//                System.err.println("❌ Không tìm thấy entity để ghi danh!");
//                return;
//            }
//
//            // === Tạo đối tượng ghi danh mới ===
//            RegisterCourse rc = new RegisterCourse();
//            rc.setUserID(managedUser);
//            rc.setClassID(managedClass);
//            rc.setCourseID(managedCourse);
//            rc.setPaymentID(paymentId);
//            rc.setStatus("completed"); // hoặc true nếu cột là boolean
//            rc.setEnrollDate(new Date());
//
//            // === Lưu xuống DB ===
//            registerCourseFacade.create(rc);
//            System.out.println("✅ GHI DANH THÀNH CÔNG: User " + userId + " vào lớp " + classId);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            System.err.println("❌ Lỗi ghi danh: " + e.getMessage());
//        }
//    }
//    // ======================= MoMo IPN =======================
//@Path("/momo/ipn")
//@POST
//@Consumes(MediaType.APPLICATION_JSON)
//@Produces(MediaType.APPLICATION_JSON)
//public Response receiveMoMoIPN(MoMoIPNModel ipn) {
//    try {
//        System.out.println("🔔 MoMo IPN RECEIVED: " + ipn.getOrderId());
//
//        // ❗ Chỉ xử lý khi MoMo báo SUCCESS
//        if (ipn.getResultCode() != 0) {
//            return Response.ok("{\"message\":\"IPN received - not successful\"}").build();
//        }
//
//        // 1️⃣ Decode extraData
//        ExtraData data = decodeExtra(ipn.getExtraData());
//        if (data == null) {
//            return Response.status(400).entity("{\"error\":\"ExtraData decode failed\"}").build();
//        }
//
//        int userId = data.getUserId();
//        int classId = data.getClassId();
//        long amount = ipn.getAmount();
//
//        // 2️⃣ Tạo Invoice
//        Invoice invoice = new Invoice();
//        invoice.setUserID(userFacade.find(userId));
//        invoice.setClassID(classFacade.find(classId));
//        invoice.setAmount(new java.math.BigDecimal(amount));
//        invoice.setInvoiceDate(new java.util.Date());
//        invoice.setStatus(false);
//
//        invoiceFacade.create(invoice);
//        int invoiceId = invoice.getInvoiceID();
//
//        System.out.println("🧾 Invoice created: ID = " + invoiceId);
//
//        // 3️⃣ Tạo Payment
//        Payment payment = new Payment();
//        payment.setInvoiceID(invoice);
//        payment.setAmount(new java.math.BigDecimal(amount));
//        payment.setPaymentmethod("MoMo IPN");
//        payment.setPaymentdate(new java.util.Date());
//        payment.setStatus(true);
//
//        paymentFacade.create(payment);
//
//        System.out.println("💰 Payment created: ID = " + payment.getPaymentID());
//
//        // 4️⃣ Ghi danh
//        enrollIfNeeded(invoice, payment.getPaymentID());
//
//        return Response.ok("{\"message\":\"IPN processed successfully\"}").build();
//
//    } catch (Exception e) {
//        e.printStackTrace();
//        return Response.status(500)
//            .entity("{\"error\":\"IPN process error: " + e.getMessage() + "\"}")
//            .build();
//    }
//}
//private ExtraData decodeExtra(String encoded) {
//    try {
//        String json = new String(java.util.Base64.getDecoder().decode(encoded));
//        com.google.gson.Gson gson = new com.google.gson.Gson();
//        return gson.fromJson(json, ExtraData.class);
//    } catch (Exception e) {
//        e.printStackTrace();
//        return null;
//    }
//}
//
//
//}
package mypack.rest;

import jakarta.ejb.EJB;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import mypack.dto.PaymentDTO;
import mypack.dto.ExtraData;
import mypack.dto.MoMoIPNModel;

import mypack.entity.Courses;
import mypack.entity.Invoice;
import mypack.entity.Payment;
import mypack.entity.RegisterCourse;
import mypack.entity.User;

import mypack.sessionbean.ClassFacadeLocal;
import mypack.sessionbean.CoursesFacadeLocal;
import mypack.sessionbean.InvoiceFacadeLocal;
import mypack.sessionbean.PaymentFacadeLocal;
import mypack.sessionbean.RegisterCourseFacadeLocal;
import mypack.sessionbean.UserFacadeLocal;

@Path("/payment")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PaymentResource {

    @EJB
    private PaymentFacadeLocal paymentFacade;
    @EJB
    private InvoiceFacadeLocal invoiceFacade;
    @EJB
    private RegisterCourseFacadeLocal registerCourseFacade;
    @EJB
    private UserFacadeLocal userFacade;
    @EJB
    private ClassFacadeLocal classFacade;
    @EJB
    private CoursesFacadeLocal coursesFacade;

    // ======================== GET LIST ==========================
    @GET
    @Path("/list")
    public List<PaymentDTO> getAllPayments() {
        return paymentFacade.findAll().stream()
                .map(p -> new PaymentDTO(
                p.getInvoiceID() != null ? p.getInvoiceID().getInvoiceID() : null,
                p.getPaymentmethod(),
                p.getPaymentdate(),
                p.getAmount(),
                p.getStatus()
        )).collect(Collectors.toList());
    }

    // ======================== GET BY ID ==========================
    @GET
    @Path("/{id}")
    public Response getPaymentById(@PathParam("id") int id) {
        Payment p = paymentFacade.find(id);
        if (p == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\":\"Payment not found\"}")
                    .build();
        }

        PaymentDTO dto = new PaymentDTO(
                p.getInvoiceID() != null ? p.getInvoiceID().getInvoiceID() : null,
                p.getPaymentmethod(),
                p.getPaymentdate(),
                p.getAmount(),
                p.getStatus()
        );

        return Response.ok(dto).build();
    }

    // ======================== CREATE PAYMENT ==========================
    @POST
    @Path("/create")
    public Response createPayment(PaymentDTO dto) {
        try {
            if (dto.getInvoiceID() == null || dto.getInvoiceID() <= 0) {
                return Response.status(400)
                        .entity("{\"error\":\"invoiceID là bắt buộc!\"}")
                        .build();
            }

            Invoice invoice = invoiceFacade.find(dto.getInvoiceID());
            if (invoice == null) {
                return Response.status(400)
                        .entity("{\"error\":\"Không tìm thấy invoice\"}")
                        .build();
            }

            Payment payment = new Payment();
            payment.setInvoiceID(invoice);
            payment.setPaymentmethod(dto.getPaymentMethod());
            payment.setPaymentdate(dto.getPaymentDate() != null ? dto.getPaymentDate() : new Date());
            payment.setAmount(dto.getAmount());
            payment.setStatus(dto.isStatus());

            paymentFacade.create(payment);

            if (payment.getStatus()) {
                enrollIfNeeded(invoice, payment.getPaymentID());
            }

            return Response.ok("{\"message\":\"Created\",\"paymentID\":" + payment.getPaymentID() + "}").build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(500)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        }
    }

    // ======================== UPDATE PAYMENT ==========================
    @PUT
    @Path("/update/{id}")
    public Response updatePayment(@PathParam("id") int id, PaymentDTO dto) {
        try {
            if (dto == null) {
                return Response.status(400)
                        .entity("{\"error\":\"Dữ liệu đầu vào không hợp lệ\"}")
                        .build();
            }

            Payment existing = paymentFacade.find(id);
            if (existing == null) {
                return Response.status(404)
                        .entity("{\"error\":\"Không tìm thấy thanh toán\"}")
                        .build();
            }

            // === CẬP NHẬT ===
            if (dto.getPaymentMethod() != null && !dto.getPaymentMethod().trim().isEmpty()) {
                existing.setPaymentmethod(dto.getPaymentMethod().trim());
            }
            if (dto.getPaymentDate() != null) {
                existing.setPaymentdate(dto.getPaymentDate());
            }
            if (dto.getAmount() != null && dto.getAmount().compareTo(BigDecimal.ZERO) > 0) {
                existing.setAmount(dto.getAmount());
            }

            boolean oldStatus = Boolean.TRUE.equals(existing.getStatus());

            boolean newStatus = dto.isStatus();
            existing.setStatus(newStatus);

            paymentFacade.edit(existing);

            // === GHI DANH KHI CHUYỂN false → true ===
            if (!oldStatus && newStatus) {
                enrollIfNeeded(existing.getInvoiceID(), existing.getPaymentID());
            }

            return Response.ok("{\"message\":\"Cập nhật thành công\"}").build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(500)
                    .entity("{\"error\":\"Lỗi cập nhật: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    // ======================== ENROLL FUNCTION ==========================
    private void enrollIfNeeded(Invoice invoice, int paymentId) {
        try {
            User user = invoice.getUserID();
            mypack.entity.Class clazz = invoice.getClassID();

            if (user == null || clazz == null) {
                System.err.println("❌ Thiếu user/class trong invoice!");
                return;
            }

            int userId = user.getUserID();
            int classId = clazz.getClassID();

            if (registerCourseFacade.isRegistered(userId, classId)) {
                System.out.println("⚠️ User đã đăng ký class này");
                return;
            }

            User managedUser = userFacade.find(userId);
            mypack.entity.Class managedClass = classFacade.find(classId);
            Courses managedCourse = coursesFacade.find(managedClass.getCourseID().getCourseID());

            RegisterCourse rc = new RegisterCourse();
            rc.setUserID(managedUser);
            rc.setClassID(managedClass);
            rc.setCourseID(managedCourse);
            rc.setPaymentID(paymentId);
            rc.setStatus("completed");
            rc.setEnrollDate(new Date());

            registerCourseFacade.create(rc);

            System.out.println("✅ Đã ghi danh user " + userId + " vào class " + classId);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ========================== MoMo IPN ============================
    @POST
    @Path("/momo/ipn")
    public Response receiveMoMoIPN(MoMoIPNModel ipn) {
        try {
            System.out.println("IPN RECEIVED: resultCode=" + ipn.getResultCode()
                    + ", amount=" + ipn.getAmount());
            if (!"fake_signature_for_test".equals(ipn.getSignature())) {
                // TODO: Production: kiểm tra chữ ký thật
                // return Response.status(400).entity("Invalid signature").build();
            }

            if (ipn.getResultCode() != 0) {
                return Response.ok("{\"message\":\"IPN ignored\"}").build();
            }
            // === 1. KIỂM TRA resultCode ===
            if (ipn.getResultCode() != 0) {
                return Response.ok("{\"message\":\"IPN ignored\"}").build();
            }

            // === 2. DECODE extraData ===
            ExtraData data = decodeExtra(ipn.getExtraData());
            if (data == null || data.getUserId() == 0 || data.getClassId() == 0) {
                return Response.status(400).entity("{\"error\":\"invalid extraData\"}").build();
            }

            int userId = data.getUserId();
            int classId = data.getClassId();

            // === 3. CHỐNG TRÙNG: KIỂM TRA ĐÃ CÓ PAYMENT THÀNH CÔNG CHƯA ===
            // TRONG receiveMoMoIPN
            if (paymentFacade.hasSuccessfulPayment(userId, classId)) {
                System.out.println("DUPLICATE IPN: userId=" + userId + ", classId=" + classId);
                return Response.ok("{\"message\":\"already processed\"}").build();
            }

            // === 4. TẠO INVOICE + PAYMENT ===
            User user = userFacade.find(userId);
            mypack.entity.Class clazz = classFacade.find(classId);
            if (user == null || clazz == null) {
                return Response.status(400).entity("{\"error\":\"user or class not found\"}").build();
            }

            Invoice invoice = new Invoice();
            invoice.setUserID(user);
            invoice.setClassID(clazz);
            invoice.setAmount(BigDecimal.valueOf(ipn.getAmount()));
            invoice.setInvoiceDate(new Date());

            invoiceFacade.create(invoice);

            Payment payment = new Payment();
            payment.setInvoiceID(invoice);
            payment.setAmount(BigDecimal.valueOf(ipn.getAmount()));
            payment.setPaymentmethod("MoMo");
            payment.setPaymentdate(new Date());
            payment.setStatus(true);
            // KHÔNG LƯU orderId → vẫn an toàn
            paymentFacade.create(payment);

            // === 5. GHI DANH ===
            enrollIfNeeded(invoice, payment.getPaymentID());

            System.out.println("IPN SUCCESS: paymentID=" + payment.getPaymentID());

            return Response.ok(Json.createObjectBuilder()
                    .add("message", "IPN SUCCESS")
                    .add("paymentID", payment.getPaymentID())
                    .build()).build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(500).entity("{\"error\":\"" + e.getMessage() + "\"}").build();
        }
    }

    private ExtraData decodeExtra(String encoded) {
        try {
            String json = new String(java.util.Base64.getDecoder().decode(encoded));

            JsonObject obj = Json.createReader(new java.io.StringReader(json)).readObject();

            ExtraData data = new ExtraData();
            data.setUserId(obj.getInt("userId"));
            data.setClassId(obj.getInt("classId"));
            data.setCourseId(obj.containsKey("courseId") ? obj.getInt("courseId") : 0);

            return data;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
