//package mypack.rest;
//
//import mypack.dto.InvoiceDTO;
//import jakarta.ejb.EJB;
//import jakarta.ws.rs.*;
//import jakarta.ws.rs.core.MediaType;
//import jakarta.ws.rs.core.Response;
//import java.math.BigDecimal;
//import java.util.Date;
//import java.util.List;
//import java.util.stream.Collectors;
//import mypack.entity.Invoice;
//import mypack.entity.User;
//import mypack.entity.Class;
//import mypack.sessionbean.InvoiceFacadeLocal;
//import mypack.sessionbean.UserFacadeLocal;
//import mypack.sessionbean.ClassFacadeLocal;
//
//@Path("/invoices")
//@Produces(MediaType.APPLICATION_JSON)
//@Consumes(MediaType.APPLICATION_JSON)
//public class InvoiceResource {
//
//    @EJB
//    private InvoiceFacadeLocal invoiceFacade;
//
//    @EJB
//    private UserFacadeLocal userFacade;
//
//    @EJB
//    private ClassFacadeLocal classFacade;
//
//    // ✅ Tạo hóa đơn
////    @POST
////    @Path("/create")
////    public Response createInvoice(Invoice invoice) {
////        try {
////            if (invoice == null 
////                    || invoice.getClassID() == null 
////                    || invoice.getUserID() == null) {
////                return Response.status(Response.Status.BAD_REQUEST)
////                        .entity("{\"error\":\"Thiếu dữ liệu cần thiết!\"}")
////                        .build();
////            }
////
////            // Tìm entity thực
////            Class cls = classFacade.find(invoice.getClassID().getClassID());
////            User user = userFacade.find(invoice.getUserID().getUserID());
////
////            if (cls == null || user == null) {
////                return Response.status(Response.Status.BAD_REQUEST)
////                        .entity("{\"error\":\"Không tìm thấy Class hoặc User!\"}")
////                        .build();
////            }
////
////            // Thiết lập dữ liệu
////            invoice.setClassID(cls);
////            invoice.setUserID(user);
////            invoice.setInvoiceDate(new Date());
////
////            // Lưu DB
////            invoiceFacade.create(invoice);
////
////            // ✅ Tạo DTO trả về
////            InvoiceDTO dto = new InvoiceDTO(
////                   
////                    cls.getClassID(),
////                    
////                    user.getUserID(),
////                   
////                    invoice.getAmount(),
////                    invoice.getInvoiceDate()
////            );
////
////            return Response.status(Response.Status.CREATED).entity(dto).build();
////
////        } catch (Exception e) {
////            e.printStackTrace();
////            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
////                    .entity("{\"error\":\"Lỗi khi tạo hóa đơn: " + e.getMessage() + "\"}")
////                    .build();
////        }
////    }
//  @POST
//@Path("/create")
//public Response createInvoice(InvoiceDTO dto) {
//    try {
//        // === 1. VALIDATE INPUT ===
//        if (dto.getClassID() == 0 || dto.getUserID() == 0) {
//            return Response.status(Response.Status.BAD_REQUEST)
//                    .entity("{\"error\":\"Thiếu classID hoặc userID!\"}")
//                    .build();
//        }
//
//        // === 2. TÌM CLASS & USER ===
//        Class cls = classFacade.find(dto.getClassID());
//        User user = userFacade.find(dto.getUserID());
//
//        if (cls == null || user == null) {
//            return Response.status(Response.Status.BAD_REQUEST)
//                    .entity("{\"error\":\"Không tìm thấy Class hoặc User!\"}")
//                    .build();
//        }
//
//        // === 3. KIỂM TRA TRÙNG ĐĂNG KÝ (DÙNG cls ĐÃ TÌM ĐƯỢC) ===
//        List<Class> classesInCourse = classFacade.findByCourseID(cls.getCourseID().getCourseID());
//        for (Class c : classesInCourse) {
//            List<Invoice> existing = invoiceFacade.findByUserAndClass(dto.getUserID(), c.getClassID());
//            if (!existing.isEmpty()) {
//                return Response.status(400)
//                    .entity("{\"error\":\"Bạn đã đăng ký khóa học này tại lớp: " + c.getClassName() + "\"}")
//                    .build();
//            }
//        }
//
//        // === 4. GÁN DỮ LIỆU ===
//        Invoice invoice = new Invoice();
//        invoice.setClassID(cls);
//        invoice.setUserID(user);
//
//        // AMOUNT: BẮT BUỘC, MẶC ĐỊNH 0 NẾU NULL
//        BigDecimal amount = dto.getAmount();
//        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
//            return Response.status(Response.Status.BAD_REQUEST)
//                    .entity("{\"error\":\"Số tiền không hợp lệ!\"}")
//                    .build();
//        }
//        invoice.setAmount(amount);
//
//        invoice.setInvoiceDate(dto.getInvoiceDate() != null ? dto.getInvoiceDate() : new Date());
//        
//
//        // === 5. LƯU DB ===
//        invoiceFacade.create(invoice);
//
//        // === 6. TRẢ VỀ DTO CÓ invoiceID ===
//        InvoiceDTO responseDto = new InvoiceDTO();
//        responseDto.setInvoiceID(invoice.getInvoiceID()); // QUAN TRỌNG!
//        responseDto.setClassID(cls.getClassID());
//        responseDto.setUserID(user.getUserID());
//        responseDto.setAmount(invoice.getAmount());
//        responseDto.setInvoiceDate(invoice.getInvoiceDate());
//        
//
//        return Response.status(Response.Status.CREATED).entity(responseDto).build();
//
//    } catch (Exception e) {
//        e.printStackTrace();
//        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
//                .entity("{\"error\":\"Lỗi: " + e.getMessage() + "\"}")
//                .build();
//    }
//}
//    // ✅ Lấy danh sách hóa đơn (trả về DTO)
//    @GET
//    @Path("/list")
//    public Response getAllInvoices() {
//        try {
//            List<Invoice> invoices = invoiceFacade.findAll();
//            List<InvoiceDTO> dtoList = invoices.stream()
//                    .map(inv -> new InvoiceDTO(
//                          
//                            inv.getClassID().getClassID(),
//                            
//                            inv.getUserID().getUserID(),
//                            
//                            inv.getAmount(),
//                            inv.getInvoiceDate()
//                    ))
//                    .collect(Collectors.toList());
//
//            return Response.ok(dtoList).build();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
//                    .entity("{\"error\":\"Không thể tải danh sách hóa đơn!\"}")
//                    .build();
//        }
//    }
//    @GET
//@Path("/check")
//public Response checkRegistration(
//    @QueryParam("userID") int userID,
//    @QueryParam("courseID") int courseID) {
//
//    if (userID <= 0 || courseID <= 0) {
//        return Response.status(400)
//            .entity("{\"error\":\"userID và courseID là bắt buộc\"}")
//            .build();
//    }
//
//    List<Class> classes = classFacade.findByCourseID(courseID);
//    if (classes.isEmpty()) {
//        return Response.ok("{\"registered\": false}").build();
//    }
//
//    for (Class cls : classes) {
//        List<Invoice> invoices = invoiceFacade.findByUserAndClass(userID, cls.getClassID());
//        if (!invoices.isEmpty()) {
//            return Response.ok("{\"registered\": true, \"className\": \"" + cls.getClassName() + "\"}").build();
//        }
//    }
//
//    return Response.ok("{\"registered\": false}").build();
//}
//}
