// src/main/java/mypack/rest/AttendanceResource.java
package mypack.rest;

import mypack.dto.AttendanceDTO;
import mypack.entity.Attendance;
import mypack.entity.Class;
import mypack.entity.User;
import mypack.sessionbean.AttendanceFacadeLocal;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Path("/attendance")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AttendanceResource {

    @EJB
    private AttendanceFacadeLocal attendanceFacade;

    @GET
    @Path("/bySchedule/{scheduleId}")
    public List<Attendance> getBySchedule(@PathParam("scheduleId") int scheduleId) {
        return attendanceFacade.findBySchedule(scheduleId);
    }

    @POST
@Path("/submit")
@Consumes(MediaType.APPLICATION_JSON)
public Response submitAttendance(List<AttendanceDTO> dtoList) {
    try {
        for (AttendanceDTO dto : dtoList) {
            Attendance attendance = new Attendance();

            // Gán classID (tạo proxy object)
            Class classRef = new Class();
            classRef.setClassID(dto.getClassID());
            attendance.setClassID(classRef);

            // Gán userID
            User userRef = new User();
            userRef.setUserID(dto.getUserID());
            attendance.setUserID(userRef);

            // Chuyển String → Date
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS");
            attendance.setSessionDate(sdf.parse(dto.getSessionDate()));

            // Gán isPresent
            attendance.setIsPresent(dto.getIsPresent());

            // Lưu
            attendanceFacade.upsert(attendance);
        }
        return Response.ok().entity("{\"message\": \"Điểm danh thành công!\"}").build();
    } catch (Exception e) {
        e.printStackTrace();
        return Response.status(500).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
    }
}
@GET
    @Path("/list/{classId}/{date}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Map<String, Object>> getAttendanceList(
            @PathParam("classId") int classId,
            @PathParam("date") String date) {

        System.out.println("API /list gọi với classId=" + classId + ", date=" + date);

        // GỌI FACADA VỚI NGÀY ĐÚNG ĐỊNH DẠNG
        List<Attendance> list = attendanceFacade.findByClassAndDate(classId, date);

        System.out.println("Tìm thấy " + list.size() + " bản ghi điểm danh.");

        return list.stream().map(a -> {
            Map<String, Object> map = new HashMap<>();
            map.put("userId", a.getUserID().getUserID());
            map.put("name", a.getUserID().getFullName());
            map.put("isPresent", a.getIsPresent());
            map.put("sessionDate", new SimpleDateFormat("yyyy-MM-dd").format(a.getSessionDate()));
            return map;
        }).collect(Collectors.toList());
    }
    @GET
@Path("byStudent/{studentId}")
@Produces(MediaType.APPLICATION_JSON)
public Response getAttendanceByStudent(@PathParam("studentId") int studentId) {
    List<Object[]> results = attendanceFacade.findByStudentId(studentId);
    List<Map<String, Object>> list = new ArrayList<>();
    for (Object[] row : results) {
        Map<String, Object> map = new HashMap<>();
        map.put("scheduleId", row[0]);
        map.put("classId", row[1]);
        map.put("topic", row[2]);
       map.put("roomNumber", row[3]);
        map.put("studyDate", row[4]);
        map.put("startTime", row[5]);
        map.put("endTime", row[6]);
        map.put("isPresent", row[7]);
        list.add(map);
    }
    return Response.ok(list).build();
}

}