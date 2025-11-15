 ///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package mypack.rest;
//
//import jakarta.ejb.EJB;
//import jakarta.ws.rs.Consumes;
//import jakarta.ws.rs.GET;
//import jakarta.ws.rs.PUT;
//import jakarta.ws.rs.Path;
//import jakarta.ws.rs.PathParam;
//import jakarta.ws.rs.Produces;
//import jakarta.ws.rs.core.MediaType;
//import jakarta.ws.rs.core.Response;
//import java.util.List;
//import mypack.entity.Schedule;
//import mypack.sessionbean.ScheduleFacadeLocal;
//
///**
// *
// * @author Windows
// */
//@Path("/schedule")
//public class ScheduleResource {
//
//    @EJB
//    private ScheduleFacadeLocal scheduleFacade;
//
//    @GET
//    @Path("/list")
//    @Produces(MediaType.APPLICATION_JSON)
//    public List<Schedule> getAll() {
//        return scheduleFacade.findAll();
//    }
//
//    @GET
//    @Path("/{id}")
//    @Produces(MediaType.APPLICATION_JSON)
//    public Schedule getById(@PathParam("id") int id) {
//        return scheduleFacade.find(id);
//    }
//
//    @GET
//    @Path("/byUser/{userId}")
//    @Produces(MediaType.APPLICATION_JSON)
//    public List<Schedule> getByUser(@PathParam("userId") int userId) {
//        return scheduleFacade.findByUserId(userId);
//    }
//
//    @GET
//    @Path("/byClass/{classId}")
//    @Produces(MediaType.APPLICATION_JSON)
//    public List<Schedule> getByClass(@PathParam("classId") int classId) {
//        return scheduleFacade.findByClassId(classId);
//    }
//
//    @PUT
//    @Path("/{id}")
//    @Consumes(MediaType.APPLICATION_JSON)
//    @Produces(MediaType.APPLICATION_JSON)
//    public Response update(@PathParam("id") int id, Schedule updatedSchedule) {
//        Schedule existing = scheduleFacade.find(id);
//        if (existing == null) {
//            return Response.status(Response.Status.NOT_FOUND).build();
//        }
//
//        // Chỉ cho phép cập nhật các field này
//        existing.setTopic(updatedSchedule.getTopic());
//        existing.setRoomnumber(updatedSchedule.getRoomnumber());
//        existing.setStudyDate(updatedSchedule.getStudyDate());
//        existing.setStartTime(updatedSchedule.getStartTime());
//        existing.setEndTime(updatedSchedule.getEndTime());
//
//        scheduleFacade.edit(existing);
//        return Response.ok(existing).build();
//    }
//}
/*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
package mypack.rest;

import jakarta.ejb.EJB;
import jakarta.json.JsonObject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.text.SimpleDateFormat;
import java.util.*;
import mypack.entity.Schedule;
import mypack.sessionbean.ScheduleFacadeLocal;

@Path("/schedule")
public class ScheduleResource {

    @EJB
    private ScheduleFacadeLocal scheduleFacade;

    // === HÀM HỖ TRỢ: CHUYỂN Schedule → Map (ISO-8601 UTC) ===
    private Map<String, Object> scheduleToMap(Schedule s) {
        Map<String, Object> map = new HashMap<>();
        map.put("scheduleID", s.getScheduleID());
        map.put("classId", s.getClassID().getClassID());
        map.put("topic", s.getTopic());
        map.put("roomnumber", s.getRoomnumber());

        SimpleDateFormat dateFmt = new SimpleDateFormat("yyyy-MM-dd");
        dateFmt.setTimeZone(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
        String studyDateStr = dateFmt.format(s.getStudyDate());
        map.put("studyDate", studyDateStr + "T00:00:00Z"); // ISO-8601

        SimpleDateFormat isoFmt = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        isoFmt.setTimeZone(TimeZone.getTimeZone("UTC"));

        // Kết hợp ngày + giờ → chuyển sang UTC
        Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
        cal.setTime(s.getStudyDate());

        Calendar timeCal = Calendar.getInstance(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));

        // startTime
        timeCal.setTime(s.getStartTime());
        cal.set(Calendar.HOUR_OF_DAY, timeCal.get(Calendar.HOUR_OF_DAY));
        cal.set(Calendar.MINUTE, timeCal.get(Calendar.MINUTE));
        cal.set(Calendar.SECOND, timeCal.get(Calendar.SECOND));
        map.put("startTime", isoFmt.format(cal.getTime()));

        // endTime
        timeCal.setTime(s.getEndTime());
        cal.set(Calendar.HOUR_OF_DAY, timeCal.get(Calendar.HOUR_OF_DAY));
        cal.set(Calendar.MINUTE, timeCal.get(Calendar.MINUTE));
        cal.set(Calendar.SECOND, timeCal.get(Calendar.SECOND));
        map.put("endTime", isoFmt.format(cal.getTime()));

        return map;
    }

    // === GET ALL ===
    @GET
    @Path("/list")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Map<String, Object>> getAll() {
        return scheduleFacade.findAll().stream()
                .map(this::scheduleToMap)
                .toList();
    }

    // === GET BY ID ===
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getById(@PathParam("id") int id) {
        Schedule s = scheduleFacade.find(id);
        if (s == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Không tìm thấy buổi học ID: " + id)
                    .build();
        }
        return Response.ok(scheduleToMap(s)).build();
    }

    // === GET BY USER ===
    @GET
    @Path("/byUser/{userId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Map<String, Object>> getByUser(@PathParam("userId") int userId) {
        return scheduleFacade.findByUserId(userId).stream()
                .map(this::scheduleToMap)
                .toList();
    }

    // === GET BY CLASS ===
    @GET
    @Path("/byClass/{classId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Map<String, Object>> getByClass(@PathParam("classId") int classId) {
        return scheduleFacade.findByClassId(classId).stream()
                .map(this::scheduleToMap)
                .toList();
    }

    // === UPDATE BUỔI HỌC ===
    @PUT
@Path("/{id}")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response update(@PathParam("id") int id, JsonObject json) {
    try {
        Schedule existing = scheduleFacade.find(id);
        if (existing == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Không tìm thấy buổi học với ID: " + id)
                    .build();
        }

        String topic = getJsonString(json, "Topic", existing.getTopic());
        String roomNumber = getJsonString(json, "Room_number", existing.getRoomnumber());
        String studyDateStr = getJsonString(json, "StudyDate", null);
        String startTimeStr = getJsonString(json, "StartTime", null);
        String endTimeStr = getJsonString(json, "EndTime", null);

        if (studyDateStr == null || startTimeStr == null || endTimeStr == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Thiếu StudyDate, StartTime hoặc EndTime")
                    .build();
        }

        // Parse ngày (Asia/Ho_Chi_Minh)
        SimpleDateFormat dateFmt = new SimpleDateFormat("yyyy-MM-dd");
        dateFmt.setTimeZone(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
        java.util.Date studyDateUtil = dateFmt.parse(studyDateStr);

        // Parse giờ → DÙNG java.sql.Time
        SimpleDateFormat timeFmt = new SimpleDateFormat("HH:mm:ss");
        timeFmt.setTimeZone(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
        java.util.Date startTimeUtil = timeFmt.parse(startTimeStr);
        java.util.Date endTimeUtil = timeFmt.parse(endTimeStr);

        // CẬP NHẬT ENTITY ĐÚNG KIỂU
        existing.setTopic(topic);
        existing.setRoomnumber(roomNumber);
        existing.setStudyDate(new java.sql.Date(studyDateUtil.getTime()));
        existing.setStartTime(new java.sql.Time(startTimeUtil.getTime())); // SỬA
        existing.setEndTime(new java.sql.Time(endTimeUtil.getTime()));     // SỬA

        scheduleFacade.edit(existing);

        return Response.ok(scheduleToMap(existing)).build();

    } catch (Exception e) {
        e.printStackTrace();
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("Lỗi server: " + e.getMessage())
                .build();
    }
}

    private String getJsonString(JsonObject json, String key, String defaultValue) {
        try {
            return json.getString(key);
        } catch (Exception e) {
            return defaultValue;
        }
    }
}
