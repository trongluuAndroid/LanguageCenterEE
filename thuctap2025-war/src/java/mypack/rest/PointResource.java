/*
 * PointResource.java
 * REST API quản lý chấm điểm học viên theo lớp
 * DÙNG int CHO score (0–10) – Không thập phân
 * Hoạt động với Flutter + EJB + JPA + JSON-B
 */
package mypack.rest;

import mypack.dto.PointDTO;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import mypack.entity.Point;
import mypack.entity.User;
import mypack.entity.Class;
import mypack.sessionbean.PointFacadeLocal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import mypack.entity.Courses;
import mypack.entity.RegisterCourse;
import mypack.sessionbean.ClassFacadeLocal;
import mypack.sessionbean.CoursesFacadeLocal;
import mypack.sessionbean.RegisterCourseFacade;
import mypack.sessionbean.UserFacadeLocal;

@Path("points")
@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class PointResource {

    @EJB
    private PointFacadeLocal pointFacade;
    @EJB
    private UserFacadeLocal userFacade;
      @EJB
    private ClassFacadeLocal classFacade;
        @EJB
    private CoursesFacadeLocal coursesFacade;
//       @EJB
//private RegisterCourseFacade RegisterCourse;

    // ========================================
    // 1. LẤY ĐIỂM THEO LỚP
    // ========================================
    @GET
    @Path("byClass/{classId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPointsByClass(@PathParam("classId") int classId) {
        try {
            List<Point> points = pointFacade.findByClassId(classId);
            List<PointDTO> dtos = new ArrayList<>();

            for (Point p : points) {
                dtos.add(new PointDTO(
                        p.getUserID().getUserID(),
                        p.getClassID().getClassID(),
                        p.getScore(), // ← int
                        p.getNote()
                ));
            }
            return Response.ok(dtos).build();

        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Lỗi server: " + e.getMessage())
                    .build();
        }
    }

    // ========================================
    // 2. GỬI ĐIỂM (TẠO HOẶC CẬP NHẬT) – DÙNG int
    // ========================================
    @POST
@Path("submit")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response submitPoints(List<PointDTO> dtos) {
    if (dtos == null || dtos.isEmpty()) {
        return Response.status(Response.Status.BAD_REQUEST)
                .entity("Danh sách điểm rỗng")
                .build();
    }

    List<String> errors = new ArrayList<>();
    Set<String> processedKeys = new HashSet<>(); // Tránh xử lý trùng trong 1 request

    for (PointDTO dto : dtos) {
        // Validate
        if (dto.getUserID() <= 0 || dto.getClassID() <= 0) {
            errors.add("UserID hoặc ClassID không hợp lệ");
            continue;
        }
        if (dto.getScore() == null || dto.getScore() < 0 || dto.getScore() > 10) {
            errors.add("Điểm của user " + dto.getUserID() + " phải từ 0 đến 10");
            continue;
        }
        if (dto.getNote() == null || dto.getNote().trim().isEmpty()) {
            errors.add("Chủ đề (note) không được để trống");
            continue;
        }

        String note = dto.getNote().trim();
        String uniqueKey = dto.getUserID() + "-" + dto.getClassID() + "-" + note;

        if (processedKeys.contains(uniqueKey)) {
            continue; // Bỏ qua trùng trong cùng request
        }
        processedKeys.add(uniqueKey);

        try {
            // Tìm theo userID + classID + note
            Point point = pointFacade.findByUserClassAndNote(
                    dto.getUserID(), dto.getClassID(), note);

            if (point == null) {
                point = new Point();
                point.setUserID(new User(dto.getUserID()));
                point.setClassID(new Class(dto.getClassID()));
                point.setNote(note);
                point.setScore(dto.getScore());
                pointFacade.create(point);
            } else {
                // Cập nhật điểm nếu đã tồn tại
                point.setScore(dto.getScore());
                pointFacade.edit(point);
            }
        } catch (Exception e) {
            errors.add("Lỗi user " + dto.getUserID() + ": " + e.getMessage());
        }
    }

    if (!errors.isEmpty()) {
        return Response.status(Response.Status.BAD_REQUEST).entity(errors).build();
    }

    return Response.ok("Chấm điểm thành công cho " + dtos.size() + " học viên").build();
}

    // ========================================
    // 3. LẤY ĐIỂM CỦA 1 HỌC VIÊN TRONG LỚP
    // ========================================
    @GET
    @Path("byUserAndClass")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPointByUserAndClass(
            @QueryParam("userId") int userId,
            @QueryParam("classId") int classId) {

        if (userId <= 0 || classId <= 0) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("userId và classId là bắt buộc")
                    .build();
        }

        try {
            Point point = pointFacade.findByUserAndClass(userId, classId);
            if (point == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Chưa chấm điểm")
                        .build();
            }

            PointDTO dto = new PointDTO(
                    point.getUserID().getUserID(),
                    point.getClassID().getClassID(),
                    point.getScore(), // ← int
                    point.getNote()
            );
            return Response.ok(dto).build();

        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Lỗi: " + e.getMessage())
                    .build();
        }
    }
    // src/main/java/mypack/rest/UserResource.java

    @POST
    @Path("/byIds")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public List<Map<String, Object>> getUsersByIds(Map<String, List<Integer>> request) {
        List<Integer> userIds = request.get("userIds");
        return userFacade.findByIds(userIds).stream().map(u -> {
            Map<String, Object> map = new HashMap<>();
            map.put("userID", u.getUserID());
            map.put("fullName", u.getFullName());
            return map;
        }).collect(Collectors.toList());
    }

    @GET
    @Path("byClass/{classId}/with-name")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPointsWithNameByClass(@PathParam("classId") int classId) {
        try {
            List<Object[]> rawResults = pointFacade.findByClassWithStudentName(classId);

            // Danh sách DTO (không nhóm)
            List<PointWithNameDTO> dtos = new ArrayList<>();

            for (Object[] row : rawResults) {
                Integer userId = (Integer) row[0];
                String fullName = (String) row[1];
                Integer score = (Integer) row[2];
                String note = (String) row[3];

                // Chuẩn hóa note để hiển thị
                String displayNote = (note == null || note.trim().isEmpty())
                        ? "Buổi học chưa đặt tên"
                        : note.trim();

                dtos.add(new PointWithNameDTO(userId, fullName, score, displayNote));
            }

            return Response.ok(dtos).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Lỗi server: " + e.getMessage())
                    .build();
        }

    }

    @DELETE
    @Path("{userId}/{classId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response deletePoint(
            @PathParam("userId") int userId,
            @PathParam("classId") int classId) {
        try {
            Point point = pointFacade.findByUserAndClass(userId, classId);
            if (point == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Không tìm thấy bản ghi để xóa")
                        .build();
            }
            pointFacade.remove(point);
            return Response.ok().entity("Đã xóa điểm của học viên " + userId).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Lỗi: " + e.getMessage())
                    .build();
        }
    }
   // PointResource.java  (thêm vào cuối class)

@GET
@Path("new-list/byUser/{userId}")
@Produces(MediaType.APPLICATION_JSON)
public Response getNewGradeListByUser(@PathParam("userId") int userId) {
    try {
        List<Point> points = pointFacade.findByUserId(userId);
        if (points.isEmpty()) return Response.ok(new ArrayList<>()).build();

        // Lấy danh sách lớp + khóa học (có thể cache)
        Map<Integer, String> classMap   = new HashMap<>();   // classID → className
        Map<Integer, String> courseMap  = new HashMap<>();  // courseID → courseName

        // 1. Lấy tất cả class
        List<Class> allClasses = classFacade.findAll();   // cần EJB ClassFacadeLocal
        for (Class c : allClasses) {
            classMap.put(c.getClassID(), c.getClassName());
        }
        // 2. Lấy tất cả course
        List<Courses> allCourses = coursesFacade.findAll(); // cần EJB CourseFacadeLocal
        for (Courses c : allCourses) {
            courseMap.put(c.getCourseID(), c.getCourseName());
        }

        List<Map<String, Object>> result = new ArrayList<>();
        for (Point p : points) {
            Map<String, Object> m = new LinkedHashMap<>();
            int classId = p.getClassID().getClassID();
            m.put("classID", classId);
            m.put("className", classMap.getOrDefault(classId, "Lớp $classId"));
            m.put("courseID", p.getClassID().getCourseID().getCourseID()); // giả sử có quan hệ
            m.put("courseName", courseMap.getOrDefault(p.getClassID().getCourseID().getCourseID(),
                                                    "Khóa học"));
            m.put("note", p.getNote() != null && !p.getNote().trim().isEmpty()
                          ? p.getNote().trim()
                          : "Buổi học");
            m.put("score", p.getScore());
            result.add(m);
        }
        return Response.ok(result).build();
    } catch (Exception e) {
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("Lỗi: " + e.getMessage()).build();
    }
}
//@GET
//@Path("exists")
//public Response checkNoteExists(
//        @QueryParam("classId") int classId,
//        @QueryParam("note") String note) {
//    boolean exists = !pointFacade.findByClassAndNote(classId, note).isEmpty();
//    return Response.ok(Map.of("exists", exists)).build();
//}
//@GET
//@Path("byUser/{userId}")
//@Produces(MediaType.APPLICATION_JSON)
//public Response getByUser(@PathParam("userId") int userId) {
//    List<RegisterCourse> list = registerFacade.findByUserId(userId);
//    List<Map<String, Object>> result = new ArrayList<>();
//    for (RegisterCourse rc : list) {
//        Map<String, Object> map = new HashMap<>();
//        map.put("registerId", rc.getRegisterId());
//        map.put("userID", rc.getUserID().getUserID());
//        map.put("classID", rc.getClassID().getClassID());
//        result.add(map);
//    }
//    return Response.ok(result).build();
//}
    public static class PointWithNameDTO {

        @JsonbProperty("userID")
        private final int userID;

        @JsonbProperty("name")
        private final String name;

        @JsonbProperty("score")
        private final Integer score;

        @JsonbProperty("note")
        private final String note;

        public PointWithNameDTO(int userID, String name, Integer score, String note) {
            this.userID = userID;
            this.name = name;
            this.score = score;
            this.note = note;
        }

        // Getters
        public int getUserID() {
            return userID;
        }

        public String getName() {
            return name;
        }

        public Integer getScore() {
            return score;
        }

        public String getNote() {
            return note;
        }
    }
}
