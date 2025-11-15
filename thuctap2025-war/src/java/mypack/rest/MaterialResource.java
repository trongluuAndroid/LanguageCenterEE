package mypack.rest;

import mypack.entity.Material;
import mypack.entity.Class;
import mypack.entity.User;
import mypack.sessionbean.*;
import mypack.util.UploadDirInitializer;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.glassfish.jersey.media.multipart.*;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Path("/materials")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MaterialResource {

    @EJB private MaterialFacadeLocal materialFacade;
    @EJB private ClassFacadeLocal   classFacade;
    @EJB private UserFacadeLocal    userFacade;

    // GET: Lấy danh sách tài liệu theo lớp
    @GET
    @Path("/list/{classId}")
    public List<Material> getMaterialsByClass(@PathParam("classId") int classId) {
        return materialFacade.findByClassId(classId);
    }

    // POST: Upload file
    @POST
    @Path("/upload")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    public Response uploadFile(
            @FormDataParam("file") InputStream fileInputStream,
            @FormDataParam("file") FormDataContentDisposition fileDetail,
            @FormDataParam("materialName") String materialName,
            @FormDataParam("description") String description,
            @FormDataParam("classId") int classId,
            @FormDataParam("uploadBy") int uploadById) {

        try {
            // === 1. KIỂM TRA CLASS & USER TỒN TẠI ===
            Class classEntity = classFacade.find(classId);
            if (classEntity == null) {
                return Response.status(400)
                        .entity("{\"error\": \"Lớp không tồn tại (classId=" + classId + ")\"}")
                        .build();
            }

            User user = userFacade.find(uploadById);
            if (user == null) {
                return Response.status(400)
                        .entity("{\"error\": \"Người dùng không tồn tại (uploadBy=" + uploadById + ")\"}")
                        .build();
            }

            // === 2. TẠO TÊN FILE & ĐƯỜNG DẪN ===
            String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
            String originalName = fileDetail.getFileName();
            String fileName = timestamp + "_" + originalName;

            // Lưu file vào thư mục vật lý
            String filePath = UploadDirInitializer.UPLOAD_DIR + fileName;

            // Đường dẫn web để truy cập từ Flutter
            String webPath = "/uploads/materials/" + fileName;

            // === 3. LƯU FILE VÀO Ổ ĐĨA ===
            Files.copy(fileInputStream, Paths.get(filePath));

            // === 4. TẠO ENTITY MATERIAL ===
            Material m = new Material();
            m.setMaterialName(materialName);
            m.setDescription(description);
            m.setFilepath(webPath);           // ĐÚNG: /uploads/materials/xxx.pdf
            m.setUploadDate(new Date());
            m.setClassID(classEntity);
            m.setUploadBy(user);

            materialFacade.create(m);

            // === 5. TRẢ KẾT QUẢ ===
            return Response.ok()
                    .entity("{\"message\": \"Upload thành công!\", \"filepath\": \"" + webPath + "\"}")
                    .build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(500)
                    .entity("{\"error\": \"Lỗi server: " + e.getMessage() + "\"}")
                    .build();
        }
    }
 @DELETE
@Path("/delete/{materialId}")
@Produces(MediaType.APPLICATION_JSON)
public Response deleteMaterial(@PathParam("materialId") int materialId) {
    try {
        Material m = materialFacade.find(materialId);
        if (m == null) {
            return Response.status(404)
                    .entity("{\"error\": \"Tài liệu không tồn tại\"}")
                    .build();
        }

        // Lấy tên file từ filepath trong DB
        String webPath = m.getFilepath(); // ví dụ: /uploads/materials/20251108123456_file.jpg
        if (webPath == null || webPath.isEmpty()) {
            return Response.status(400)
                    .entity("{\"error\": \"Đường dẫn file không hợp lệ\"}")
                    .build();
        }

        // Trích xuất tên file
        String fileName = webPath.substring(webPath.lastIndexOf("/") + 1);
        String fullPath = UploadDirInitializer.UPLOAD_DIR + fileName;

        // Xóa file vật lý
        java.nio.file.Path path = Paths.get(fullPath);
        if (Files.exists(path)) {
            Files.delete(path);
        } else {
            System.out.println("File không tồn tại để xóa: " + fullPath);
        }

        // Xóa trong DB
        materialFacade.remove(m);

        return Response.ok()
                .entity("{\"message\": \"Xóa thành công!\"}")
                .build();

    } catch (Exception e) {
        e.printStackTrace();
        return Response.status(500)
                .entity("{\"error\": \"Lỗi server: " + e.getMessage() + "\"}")
                .build();
    }
}
// === TẢI FILE THEO materialId ===
@GET
@Path("/download/{materialId}")
@Produces(MediaType.APPLICATION_OCTET_STREAM)
public Response downloadMaterial(@PathParam("materialId") int materialId) {
    try {
        Material m = materialFacade.find(materialId);
        if (m == null) {
            return Response.status(404)
                    .entity("{\"error\": \"Tài liệu không tồn tại\"}")
                    .build();
        }

        String webPath = m.getFilepath();
        if (webPath == null || webPath.isEmpty()) {
            return Response.status(400)
                    .entity("{\"error\": \"Đường dẫn file không hợp lệ\"}")
                    .build();
        }

        String fileName = webPath.substring(webPath.lastIndexOf("/") + 1);
        String fullPath = UploadDirInitializer.UPLOAD_DIR + fileName;

        java.nio.file.Path filePath = Paths.get(fullPath);
        if (!Files.exists(filePath)) {
            return Response.status(404)
                    .entity("{\"error\": \"File không tồn tại trên server\"}")
                    .build();
        }

        byte[] fileBytes = Files.readAllBytes(filePath);

        return Response.ok(fileBytes)
                .header("Content-Disposition", "attachment; filename=\"" + fileName + "\"")
                .header("Content-Type", getContentType(fileName))
                .build();

    } catch (Exception e) {
        e.printStackTrace();
        return Response.status(500)
                .entity("{\"error\": \"Lỗi tải file: " + e.getMessage() + "\"}")
                .build();
    }
}

private String getContentType(String fileName) {
    if (fileName == null) return "application/octet-stream";
    String ext = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
    
    if ("pdf".equals(ext)) {
        return "application/pdf";
    } else if ("doc".equals(ext) || "docx".equals(ext)) {
        return "application/msword";
    } else if ("jpg".equals(ext) || "jpeg".equals(ext)) {
        return "image/jpeg";
    } else if ("png".equals(ext)) {
        return "image/png";
    } else if ("mp4".equals(ext)) {
        return "video/mp4";
    } else {
        return "application/octet-stream";
    }
}
}