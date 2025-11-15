package mypack.rest;

import jakarta.ejb.EJB;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import mypack.entity.Courses;
import mypack.sessionbean.CoursesFacadeLocal;

@Path("/courses")
public class CoursesResource {

    @EJB
    private CoursesFacadeLocal coursesFacade;

    @GET
    @Path("/list")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Courses> getAllCourses() {
        return coursesFacade.findAll();
    }
        // 🟢 Lấy chi tiết 1 khóa học theo ID (thêm mới)
    @GET
    @Path("/{courseId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Courses getCourseById(@PathParam("courseId") int courseId) {
        return coursesFacade.find(courseId);
    }
}
