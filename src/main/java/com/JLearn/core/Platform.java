package com.JLearn.core;

import java.util.HashMap;
import java.util.Map;

public class Platform {
    private final HashMap<String, User> users = new HashMap<>();
    private final HashMap<String, Course> courses = new HashMap<>();
    private int ctr = 1;

    public void addUser(User user) {
        users.put(user.getuserID(), user);
    }

    public void addCourse(Course course) {
        courses.put(course.getCourseId(), course);
    }

    public Course getCourse(String id) {
        return courses.get(id);
    }

    public void removeCourse(String id) {
        courses.remove(id);
    }
    
    public void removeUser(String id, User remover){
      try{
        if(remover instanceof Admin){
             users.remove(id);
            }

        else{
            throw new UnsupportedOperationException("Not allowed");
            }
        }

      catch(UnsupportedOperationException e){
            System.out.println(e.getMessage());
        }
    }

    public  Map<String,Course> getCourseList(){    
        return Map.copyOf(this.courses);
    }

    public String nextUserID(String userType){
        String cID = userType + this.ctr;
        if(userType == "Admin"){
           for(int i = 0; i <= users.size(); i++){
             cID = userType + this.ctr;
               if(users.containsKey(cID)){
                 ++this.ctr;
            }   
        } 
    }
        else{
            for(int i = 0; i <= users.size(); i++){
             cID = userType + this.ctr;
                if(users.containsKey(cID)){
                 ++this.ctr;
            }  
        }
     }
        return cID;
    }
    public Map<String,User> getUserList(){
        Map<String, User> users = new HashMap<>();
        for(int i = 1; i<=this.ctr; i++){
            if(this.users.keySet().contains("S"+i))
            {
                users.put("S"+i, this.users.get("S"+i));
            } 
            if(this.users.keySet().contains("I"+i))
                {
                    users.put("I"+i, this.users.get("I"+i));
                }
           } 
        return users;
    }

    public User authenticate(String email, String password) {
        User user = userByEMailID(email);
            if(user != null){
                if( user.login(email, password)){
                    return user;
            }
        }
        else{
            System.out.print("Could not find user");
        }
        return null;
    }

    public User userByEMailID(String email) {
        for(User user: users.values()){
            if (user != null && user.getEmail().equals(email)){
                return user;
           }   
       }
        return null;
    }
}