// src/main/java/mypack/rest/RegisterCourseResource.java
package mypack.rest;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import mypack.entity.User;
import mypack.sessionbean.RegisterCourseFacadeLocal;
import mypack.sessionbean.ClassFacadeLocal;
import mypack.sessionbean.UserFacadeLocal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mypack.entity.RegisterCourse;

@Path("/registercourse")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RegisterResource {

    @EJB
    private RegisterCourseFacadeLocal registerFacade;

    @EJB
    private ClassFacadeLocal classFacade;

    @EJB
    private UserFacadeLocal userFacade;

     @GET
    @Path("/list")
    @Produces(MediaType.APPLICATION_JSON)
    public List<RegisterCourse> getAllCourses() {
        return registerFacade.findAll();
    }
    @GET
@Path("/byClass/{classId}")
@Produces(MediaType.APPLICATION_JSON)
public Response getByClass(@PathParam("classId") int classId) {
    try {
        List<RegisterCourse> registrations = registerFacade.findByClassId(classId);
        List<Map<String, Object>> result = new ArrayList<>();

        for (RegisterCourse rc : registrations) {
            if (rc.getStatus().equals("completed")) {
                User student = rc.getUserID();
                Map<String, Object> map = new HashMap<>();
                map.put("userId", student.getUserID());
                map.put("name", student.getFullName());
                map.put("email", student.getEmail());
                result.add(map);
            }
        }
        return Response.ok(result).build();
    } catch (Exception e) {
        return Response.status(500).entity("Lỗi: " + e.getMessage()).build();
    }
}
}
