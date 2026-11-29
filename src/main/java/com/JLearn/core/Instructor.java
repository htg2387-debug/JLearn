package com.JLearn.core;

public class Instructor extends User {
    public Instructor(String id, String name, String email, String pass) {
        super(id, name, email, pass);
    }

    @Override
    public String showDashBoard() {
        return "INSTRUCTOR";
    }
}