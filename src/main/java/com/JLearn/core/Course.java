package com.JLearn.core;
import java.util.HashMap;
import java.util.EnumSet;


public class Course {
    protected final HashMap<String, Course> course = new HashMap<>();
    protected boolean noPrivs = true;
    protected boolean adminPrivs;

    protected Course(EnumSet<Permissions> permissions, String courseName,String courseID, 
        boolean removeCourse, boolean addCourse){
        noPrivs = permissions.equals(EnumSet.noneOf(Permissions.class));
        adminPrivs = permissions.equals(EnumSet.allOf(Permissions.class));

        for(Permissions p: permissions){
         switch(p){
            case REMOVE_COURSE:
             if(removeCourse){
                  course.remove(courseID);
                  noPrivs = false;
                  adminPrivs = true;
                }
            break;

            case ADD_COURSE:
              if(addCourse)
                {
                }
            break ;
            case REMOVE_STUDENT:
              break;
            case VIEW_INSTRUCTOR_DETAILS:
              break;
            case VIEW_COURSE:
              break;
            case VIEW_STUDENT_DETAILS:
              break;
            
           }
        }
          
      }


    }


    
    

