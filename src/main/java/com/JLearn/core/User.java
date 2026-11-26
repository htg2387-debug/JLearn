package com.JLearn.core;

public abstract class User {
    private String userID;
    private String username;
    private String email;
    private String password;
    protected Course course;
    
    public User(String id, String user, String mail, String pass){
        userID = id;
        username = user;
        email = mail;
        password = pass;
    }
    public User(){
        
        this("NA", "null", "null", "null");
    }
    
    void login(String email, String password){
    }

    abstract void showDashBoard();

    protected String getUserName(){
        return username;
    }

    protected char[] getPassword(){
        return password.toCharArray();
    }

    protected String getEmail(){
        return email;
    }
    protected String getuserID(){
        return userID;
    }
    
}
