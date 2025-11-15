/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package com.mypack.managedbeans;

import mypack.entity.Courses;
import mypack.sessionbean.CoursesFacadeLocal;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.List;

@Named(value = "CoursesMBean")
@SessionScoped
public class CoursesMBeans implements Serializable {

    @jakarta.ejb.EJB
    private CoursesFacadeLocal regionFacade;
    
    private Courses region = new Courses();
    private String message = "";

    public CoursesMBeans() {
    }


    
    public List<Courses> showAllCourses(){
        return regionFacade.findAll();
    }

  

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Courses getRegion() {
        return region;
    }

    public void setRegion(Courses region) {
        this.region = region;
    }
    
}
