package com.JLearn.core;

public class InteractiveCourse extends Course {
    private String  type;
    private boolean availabile;

    public InteractiveCourse(String courseID, String name, 
                             String instructorID, int duration,String format, int wordCount, String type, boolean availabile)
    {
            super(courseID, name, "Interactive Course", instructorID, duration);
            this.type = type;
            this.availabile = availabile;
    }

    public boolean getAvailability(){
         return availabile;
    }
    public String getType(){
        return type;
    }

    public void setType(String type){
       this.type = type;
    }

    public void setAvailability(boolean available){
       availabile = available;
    }
    @Override 
    public String displayCourseDetails(){
        String details = super.displayCourseDetails();
        details += "\nInteraction type:"+type+"\nAvailable:"+availabile;
        return details;
    }
}
