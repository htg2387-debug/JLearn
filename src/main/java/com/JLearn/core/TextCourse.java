package com.JLearn.core;

public class TextCourse extends Course {
    private String format;
    private int wordCount;

    public TextCourse(String courseID, String name, 
                       String instructorID, int duration,String format, int wordCount){
                        super(courseID, name, "Text", instructorID, duration);
                        this.format = format;
                        this.wordCount = wordCount;
                       }
    public String getTextFormat(){
        return format;
    }

    public int getWordCount(){
        return wordCount;
    }
    public void setWordCount(int count){
        wordCount = count;
    }
    public void setTextFormat(String format){
        this.format = format;
    }

    @Override 
    public String displayCourseDetails(){
       String details = super.displayCourseDetails();
       details.concat("\nFormat:"+format+"\nWord Count:"+wordCount);

       return details;
    }
    
}
