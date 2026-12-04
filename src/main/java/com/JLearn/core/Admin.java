package com.JLearn.core;
import java.util.EnumSet;

public class Admin extends User {
    private final EnumSet<Permissions> permissions;
    private final Platform platform;

    
    public  Admin(String id, String name, String email, String pass, Platform platform){
        super(id, name, email, pass);
        this.platform = platform;
        permissions = EnumSet.allOf(Permissions.class);
    }

    protected  Admin(){
        super();
        platform = null;
        permissions = EnumSet.noneOf(Permissions.class);
        permissions.removeAll(this.permissions);
    }
    
    @Override
    public String showDashBoard() {
        return "ADMIN";
    }

    public void createCourse(String courseID, String name, String content,String instructorID, int duration){
          Course course = new Course(courseID, name, content, instructorID, duration);
          if(!(platform.getCourseList().containsKey(courseID)) && permissions.contains(Permissions.ADD_COURSE)){
               platform.addCourse(course);
         }
    }

    public void deleteCourse(String courseID){

    }


    public EnumSet<Permissions> getPreviliges(){
       return  EnumSet.copyOf(permissions);
    }

}
