/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.rest;

import mypack.dto.ClassDTO;
import jakarta.ejb.EJB;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import mypack.entity.Class;
import mypack.sessionbean.ClassFacadeLocal;

@Path("/classes")
public class ClassResource {

    @EJB
    private ClassFacadeLocal classFacade;
      @GET
    @Path("/list")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Class> getAllClass() {
        return classFacade.findAll();
    }
   @GET
@Path("/byCourse/{courseId}")
@Produces(MediaType.APPLICATION_JSON)
public List<ClassDTO> getClassesByCourse(@PathParam("courseId") int courseId) {
    return classFacade.findByCourseId(courseId)
            .stream()
            .map(cls -> {
                // Lấy capacity từ RoomClass và chuyển thành String
                String capacity = cls.getRoomClassID() != null
                        ? String.valueOf(cls.getRoomClassID().getCapacity())
                        : "0";

                return new ClassDTO(
                        cls.getClassID(),
                        cls.getClassName(),
                        cls.getCourseID().getCourseID(),
                        cls.getCourseID().getCourseName(),
                        cls.getRoomClassID().getRoomClassID(),
                        cls.getRoomClassID().getRoomClassName(),
                        capacity,               // <-- truyền String
                        cls.getSchedule(),
                        cls.getStatus()
                );
            })
            .toList();
}
@GET
@Path("/byUser/{userId}")
@Produces(MediaType.APPLICATION_JSON)
public List<ClassDTO> getClassesByUser(@PathParam("userId") int userId) {
    return classFacade.findByUserId(userId)  // bạn sẽ tạo method này trong EJB
            .stream()
            .map(cls -> new ClassDTO(
                cls.getClassID(),
                cls.getClassName(),
                cls.getCourseID().getCourseID(),
                cls.getCourseID().getCourseName(),
                cls.getRoomClassID().getRoomClassID(),
                cls.getRoomClassID().getRoomClassName(),
                String.valueOf(cls.getRoomClassID().getCapacity()),
                cls.getSchedule(),
                cls.getStatus()
            ))
            .toList();
}
}

