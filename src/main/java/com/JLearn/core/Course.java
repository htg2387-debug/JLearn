package com.JLearn.core;
import java.util.List;

import java.util.ArrayList;


public class Course {
    private String courseID, name, content, instructorID;
    private int duration; 
    private final List<String> learnerIDs = new ArrayList<>();

      public Course(String courseID, String name, String content, 
                     String instructorID, int duration){
        this.courseID = courseID;
        this.instructorID = instructorID;
        this.name = name;
        this.content = content;
        this.duration = duration;

      }

      public Course(){
        this("null", "null", "null", "null", 0);
      }

      public String getCourseId() {
          return courseID;
      }

      public String getCourseName() {
          return name;
      }

      public void setCourseName(String name) {
          this.name = name;
      }

      public String getInstructor() {
          return instructorID;
      }

      public void setInstructor(String instructorID) {
          this.instructorID = instructorID;
      }

      public int getDuration() {
          return duration;
      }

      public void setDuration(int duration) {
          this.duration = duration;
      }

      public String getContentType() {
          return content;
      }

      public void setContentType(String content) {
          this.content = content;
      }

      public List<String> getLearners() {
          return List.copyOf(learnerIDs);
      }
      
      public void addStudent(Student student){
        if(student != null){
          if(!learnerIDs.contains(student.getuserID())){
            learnerIDs.add(student.getuserID());
          }
        }
      }

      public String displayCourseDetails(){
        String details = "\n"+ name+"\n"+learnerIDs.size() + 
        "\n"+duration+"\n"+content+"\n"+instructorID+"\n";

        return details;
      }
}


    
    

