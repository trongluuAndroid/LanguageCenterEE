//package com.mypack.managedbeans;
//
//import jakarta.inject.Named;
//import jakarta.enterprise.context.SessionScoped;
//import jakarta.faces.application.FacesMessage;
//import jakarta.faces.context.FacesContext;
//import java.io.Serializable;
//import java.util.List;
//
//import mypack.entity.ClassRoom;
//import mypack.entity.Courses;        // Entity khóa học (số nhiều)
//import mypack.entity.User;
//
//import mypack.sessionbean.ClassRoomFacadeLocal;
//import mypack.sessionbean.CoursesFacadeLocal;   // Nếu bạn dùng CourseFacadeLocal thì sửa import + field
//import mypack.sessionbean.UserFacadeLocal;
//
//@Named("classRoomMBean")
//@SessionScoped
//public class ClassRoomMBean implements Serializable {
//    private static final long serialVersionUID = 1L;
//
//    @jakarta.ejb.EJB private ClassRoomFacadeLocal classRoomFacade;
//    @jakarta.ejb.EJB private CoursesFacadeLocal courseFacade;   // hoặc CourseFacadeLocal
//    @jakarta.ejb.EJB private UserFacadeLocal userFacade;
//
//    // State cho 1 trang
//    private boolean editing = false;
//
//    // Model + lựa chọn
//    private ClassRoom selected = new ClassRoom();
//    private Integer selectedCourseId;   // map Courses qua ID
//    private Integer selectedTeacherId;  // map User (role TEACHER) qua ID
//
//    // ============================
//    // List
//    // ============================
//    public List<ClassRoom> getItems() {
//        return classRoomFacade.findAll();
//    }
//
//    // ============================
//    // Điều hướng trong 1 trang
//    // ============================
//    public String toCreate() {
//        selected = new ClassRoom();
//        selectedCourseId = null;
//        selectedTeacherId = null;
//        editing = true;        // mở form
//        return null;           // ở lại trang
//    }
//
//    public String toEdit(int classId) {
//        selected = classRoomFacade.find(classId);
//        selectedCourseId  = (selected != null && selected.getCourseID() != null)
//                ? selected.getCourseID().getCourseID() : null;
//        selectedTeacherId = (selected != null && selected.getUserID() != null)
//                ? selected.getUserID().getUserID() : null;
//        editing = true;        // mở form
//        return null;
//    }
//
//    public void cancel() {
//        editing = false;       // đóng form → về list
//        selected = new ClassRoom();
//        selectedCourseId = selectedTeacherId = null;
//    }
//    
//    // Lưu / Xóa
//    public String save() {
//        try {
//            selected.setCourseID(selectedCourseId != null ? courseFacade.find(selectedCourseId) : null);
//            selected.setUserID  (selectedTeacherId != null ? userFacade.find(selectedTeacherId) : null);
//
//            if (selected.getClassID() == null) {
//                classRoomFacade.create(selected);
//                info("Đã tạo lớp mới");
//            } else {
//                classRoomFacade.edit(selected);
//                info("Đã cập nhật lớp");
//            }
//            // Reset về chế độ list
//            cancel();
//            return null;
//        } catch (Exception e) {
//            e.printStackTrace();
//            err("Không lưu được lớp: " + e.getMessage());
//            return null;
//        }
//    }
//
//    public String delete(int classId) {
//        try {
//            ClassRoom c = classRoomFacade.find(classId);
//            if (c != null) {
//                classRoomFacade.remove(c);
//                info("Đã xóa lớp ID=" + classId);
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            err("Không xóa được lớp");
//        }
//        return null;  // ở lại trang
//    }
//
//
//    // Dữ liệu cho dropdown
//    public List<Courses> getAllCourses() {
//        return courseFacade.findAll();
//    }
//
//    public List<User> getAllTeachers() {
//        // Cần method này trong UserFacadeLocal (hoặc dùng findAllTeachers())
//        return userFacade.findByRole("TEACHER");
//    }
//
// 
//    // Helpers
//    private void info(String m){
//        FacesContext.getCurrentInstance().addMessage(null,
//            new FacesMessage(FacesMessage.SEVERITY_INFO, m, null));
//    }
//    private void err(String m){
//        FacesContext.getCurrentInstance().addMessage(null,
//            new FacesMessage(FacesMessage.SEVERITY_ERROR, m, null));
//    }
//
//
//    // Getters / Setters
//    public ClassRoomFacadeLocal getClassRoomFacade() {
//        return classRoomFacade;
//    }
//
//    public void setClassRoomFacade(ClassRoomFacadeLocal classRoomFacade) {
//        this.classRoomFacade = classRoomFacade;
//    }
//
//    public CoursesFacadeLocal getCourseFacade() {
//        return courseFacade;
//    }
//
//    public void setCourseFacade(CoursesFacadeLocal courseFacade) {
//        this.courseFacade = courseFacade;
//    }
//
//    public UserFacadeLocal getUserFacade() {
//        return userFacade;
//    }
//
//    public void setUserFacade(UserFacadeLocal userFacade) {
//        this.userFacade = userFacade;
//    }
//
//    public boolean isEditing() {
//        return editing;
//    }
//
//    public void setEditing(boolean editing) {
//        this.editing = editing;
//    }
//
//    public ClassRoom getSelected() {
//        return selected;
//    }
//
//    public void setSelected(ClassRoom selected) {
//        this.selected = selected;
//    }
//
//    public Integer getSelectedCourseId() {
//        return selectedCourseId;
//    }
//
//    public void setSelectedCourseId(Integer selectedCourseId) {
//        this.selectedCourseId = selectedCourseId;
//    }
//
//    public Integer getSelectedTeacherId() {
//        return selectedTeacherId;
//    }
//
//    public void setSelectedTeacherId(Integer selectedTeacherId) {
//        this.selectedTeacherId = selectedTeacherId;
//    }
//   
//}
