package com.JLearn.core;
import java.util.EnumSet;


public class Student extends User {
    private final EnumSet<Permissions> permissions = EnumSet.of(Permissions.VIEW_COURSE, Permissions.VIEW_INSTRUCTOR_DETAILS);
    

    public Student(String id, String user, String mail, String pass){
      super(id, user, mail, pass);
    }
    public Student(){
       this("null", "null", "null", "null");
    }

   @Override
    public String showDashBoard() {
        return "STUDENT";
    }

    public EnumSet<Permissions> getPermissions(){
      return EnumSet.copyOf(permissions);
    }
    
}
