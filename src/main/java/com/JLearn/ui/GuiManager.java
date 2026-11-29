package com.JLearn.ui;

import com.JLearn.core.Course;
import com.JLearn.core.Platform;
import com.JLearn.core.User;

public class GuiManager {
    private final Interactive gui;

    public GuiManager(Platform platform) {
        this.gui = new Interactive(platform);
    }

    public void showLoginScreen() {
        gui.showLoginScreen();
    }

    public void showDashboard(User user) {
        gui.showDashboard(user);
    }

    public void displayCourseDetails(Course course) {
        gui.displayCourseDetails(course);
    }
}