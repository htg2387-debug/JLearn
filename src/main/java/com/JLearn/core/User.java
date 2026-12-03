package com.JLearn.core;

public abstract class User {
    private String userID;
    private String username;
    private String email;
    private String password;
    
    public User(String id, String user, String mail, String pass){
        userID = id;
        username = user;
        email = mail;
        password = pass;
    }
    
    public User(){
        this("NA", "null", "null", "null");
    }
    
   public boolean login(String email, String password) {
       if(this.email.equals(email) && this.password.equals(password)){
          return true;
       }
       return false;
    }

    public abstract String showDashBoard();

    public String getUsername(){
        return username;
    }

    /*public void setUserID(String ID){
        if(this instanceof Student){
           userID = ID;
        }
        else{
           System.out.print("Only students allowed to change their IDs");
        }
    }*/

    public String getEmail(){
        return email;
    }

    public void setUserEmail(String email){
        this.email = email;
    }

    public String getuserID(){
        return userID;
    }    
}
