package com.JLearn.core;

public class VideoCourse extends Course {
    private  double length;
    private  String quality;

    public VideoCourse(String courseID, String name, 
                       String instructorID, int duration, double length, String quality){
                        super(courseID, name, "Video", instructorID, duration);
                        this.length = length;
                        this.quality= quality;
                     }
    public String getVideoQuality(){
        return quality;
    }

    public double getVideoLength(){
        return length;
    }
    
    public void setVideoLength(double length){
        this.length = length;
    }
    public void setVideoQuality(String quality){
        this.quality = quality;
    }
    @Override 
    public String displayCourseDetails(){
       String details = super.displayCourseDetails() +"\nLength:"+length+"\n+Quality:"+quality;
       return details;
    }
}
