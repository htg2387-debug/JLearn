package com.JLearn;
import com.JLearn.core.Admin;
import com.JLearn.core.Course;
import com.JLearn.core.Instructor;
import com.JLearn.core.Platform;
import com.JLearn.core.Student;
import com.JLearn.ui.GuiManager;

import java.awt.Insets;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import java.util.Collections;


import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.themes.FlatMacDarkLaf;

public class Main {
    public static void main(String[] args) {
      SwingUtilities.invokeLater(() -> { 
            FlatLaf.setGlobalExtraDefaults(Collections.singletonMap("@accentColor", "#196313"));
            FlatMacDarkLaf.setup();
            UIManager.put("Component.arc", 14);
            UIManager.put("Button.arc", 14);
            UIManager.put("TextComponent.arc", 14);
            UIManager.put("ScrollBar.thumbArc", 999);
            UIManager.put("ScrollBar.thumbInsets", new Insets(2, 2, 2, 2));  });
     
      Platform platform = new Platform();
        Admin admin = new Admin("A1", "Admin", "admin@jl.com","admin123", platform);
        Student student = new Student("S1", "Student", "std@jl.com","std123");
        Instructor instructor = new Instructor("I1", "Teacher", "ins@jl.com", "ins123");
        Course course = new Course("C1", "Java", "Video", "Not Set",5);
        
        platform.addUser(admin);
        platform.addUser(student);
        platform.addCourse(course);
        platform.addUser(instructor);
        SwingUtilities.invokeLater(() -> {new GuiManager(platform);});
        
    }
}