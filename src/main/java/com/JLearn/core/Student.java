package com.JLearn.core;

public class Student extends User {
    private final Permissions[] stdPerms = new Permissions[]
    {
      Permissions.VIEW_COURSE,
      Permissions.VIEW_STUDENT_DETAILS,                               
      Permissions.VIEW_INSTRUCTOR_DETAILS
    };

   @Override
   public void showDashBoard(){
     stdPerms[0] = stdPerms[1];
    }

    
}
