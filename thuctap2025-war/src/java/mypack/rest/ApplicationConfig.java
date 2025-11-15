package mypack.rest;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import java.util.HashSet;
import java.util.Set;

@ApplicationPath("/api")
public class ApplicationConfig extends Application {
    // Để trống, chỉ cần annotation này
    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> resources = new HashSet<>();
        resources.add(UserResource.class);     // THÊM DÒNG NÀY
        resources.add(OtpResource.class);  
        resources.add(MessagerResource.class);// Nếu có
        resources.add(ClassResource.class);
        resources.add(PaymentResource.class);
   
        resources.add(CoursesResource.class);
        resources.add(RegisterResource.class);
        resources.add(ScheduleResource.class);
        resources.add(RoomClassResource.class);
        resources.add(AttendanceResource.class);
        resources.add(MessagerResource.class);
        resources.add(PointResource.class);
        resources.add(MaterialResource.class);
        return resources;
    }
}
