package com.JLearn.core;
import java.util.EnumSet;
import java.util.HashMap;

import com.JLearn.ui.Interactive;


public class Admin extends User {
    private final EnumSet<Permissions> permissions;
    protected Interactive interactive;
    Course subject;
   

    public  Admin(String id, String name, String email, String pass, Interactive interactive, Course subject){
        super(id, name, email, pass);
        permissions = EnumSet.allOf(Permissions.class);
        this.interactive = interactive;
        this.subject = subject;
    }

    protected  Admin(){
        super();
        permissions = EnumSet.noneOf(Permissions.class);
        permissions.removeAll(this.permissions);
    }

    @Override 
    public void showDashBoard(){
      
    }
    public EnumSet<Permissions> getPreviliges(){
       return  EnumSet.copyOf(permissions);
    }

    protected HashMap<String,Course> createCourse(String courseID){
        subject.course.putIfAbsent(courseID, subject);

       return subject.course;
    }

    protected void deleteCourse(String courseID){
        subject.course.remove(courseID);
    }
}
