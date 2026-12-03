package com.JLearn.ui;

import com.JLearn.core.Course;
import com.JLearn.core.Platform;
import com.JLearn.core.Student;
import com.JLearn.core.User;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.Map;
import java.awt.Component;
import java.awt.Dimension;

import javax.swing.*;
import javax.swing.border.BevelBorder;

public class DashBoard extends JPanel implements Customizable{
    private final JLabel welcome = new JLabel("Welcome");
    private final JLabel role = new JLabel("Role: ");
    private final JButton soButton = new JButton("Sign Out");
    private final CardLayout layout = new CardLayout();
    private final JPanel panel = new JPanel(layout);
    private final JTextArea log = new JTextArea(6, 40);

    private Platform platform;
    private User user;

    public DashBoard() {
        styledBtn(soButton, false, true);

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        panel.add(buildAdminView(), "ADMIN");
        panel.add(buildInstructorView(), "INSTRUCTOR");
        panel.add(buildStudentView(), "LEARNER");
        this.add(buildHeader(), BorderLayout.NORTH);
        this.add(panel, BorderLayout.CENTER);
        this.add(buildFooter(), BorderLayout.SOUTH);
    }

    public void setContext(Platform platform, User user) {
        this.platform = platform;
        this.user = user;
    }
    

    public void showForRole(String username, String role) {
        welcome.setText("Welcome, " + username);
        this.role.setText("Status:"+role);
        layout.show(panel, role);
        log("Opened " + role + " portal for " + username);
    }

    public void onSignOut(Runnable action) {
        soButton.addActionListener(e -> action.run());
    }

    public void log(String message) {
        log.append(message + "\n");
    }

    private void addCreatedCourse(){
        Integer d = 0;
        String id = "", name = "", instID = "", content = "";
        boolean exception = false;
        String fields[] = new String[]{"Name:", "Instructor ID:", "Content Type:", "Duration:"};
        JTextField field[] = new JTextField[fields.length];

        try{
            id = JOptionPane.showInputDialog(this,"Course ID:");
            if(id != null && !id.trim().isEmpty() && !platform.getCourseList().containsKey(id))
            {
                for(int i = 0; i < field.length; i++){
                    field[i] = new JTextField(10);
                    field[i].setBorder(BorderFactory.createTitledBorder(fields[i]));
                }

                int opt = JOptionPane.showConfirmDialog(this, field, "Add Course", JOptionPane.OK_CANCEL_OPTION);
               
                if (opt == JOptionPane.CANCEL_OPTION || opt == JOptionPane.CLOSED_OPTION)
                { 
                    throw new IllegalArgumentException("Aborted");
                }

                name = field[0].getText();
                instID = field[1].getText();
                content = field[2].getText();

                if(name.trim().isEmpty() || instID.trim().isEmpty() || content.trim().isEmpty())
                {
                    throw new IllegalArgumentException("All fields required.");
                }

                d = Integer.valueOf(field[3].getText());
                
                if(d <= 0)
                {
                    exception = true;
                    throw new IllegalArgumentException("Invalid duration.");
                }
            }

            else if(platform.getCourseList().containsKey(id))
            {
                throw new IllegalArgumentException("Course already exists");
            }

            else
            {
                throw new IllegalArgumentException("Invalid course ID");
            }
        }

        catch(NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this, "Enter valid number");
            exception = true;
        }
        catch(IllegalArgumentException e)
        {
            JOptionPane.showMessageDialog(this, e.getMessage());
            exception = true;
        }
         if(!exception)
        {
            Course c = new Course(id, name, content, instID, d);
            platform.addCourse(c);
            log("Added to list:\nCourse ID: "+id+"\nName:"+name+"\nInstructorID:"+instID);
        }
        else
        {
            log("Failed to add course");
            return;
        }
    }

    private void deleteCourse(){
        try{
            String courseID = JOptionPane.showInputDialog("Course ID");
            if(platform.getCourseList().containsKey(courseID))
            {
                int opt = JOptionPane.showConfirmDialog(this,"Are you sure you want to delete this course?");
                if(opt != JOptionPane.CANCEL_OPTION || opt != JOptionPane.CLOSED_OPTION)
                {
                    platform.removeCourse(courseID);
                }
            }
            }
        catch(NullPointerException e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, e.getCause());
        }      
    }
    private void manageUsers() {
    Map<String, User> s = platform.getUserList();
    JTextArea a = new JTextArea(15, 30);
    a.setEditable(false);
    for (User u : s.values()) {
        a.append("UserID: " + u.getuserID() + "\n");
        a.append("User Email: " + u.getEmail() + "\n");
        a.append("Username: " + u.getUsername() + "\n");
        a.append("----------------------------\n");
    }

    JScrollPane scrollPane = new JScrollPane(a);
    JOptionPane.showMessageDialog(this, scrollPane, "Admin View: User List", JOptionPane.PLAIN_MESSAGE);
}

    private JPanel buildAdminView() {
        
        return buildPanel("Admin:",
            button("Add Course", this::addCreatedCourse),
            button("Delete Course", this::deleteCourse),
            button("Manage Users",this::manageUsers));
    }

    private JPanel buildInstructorView() {
        return buildPanel("Instructor Controls",
            button("New Course", () -> log("Instructor action: New Course")),
            button("Update Course", () -> log("Instructor action: Update Course")),
            button("Upload Content", () -> log("Instructor action: Upload Content")));
    }

    private JPanel buildStudentView() {
            JPanel p = buildPanel("Student Controls", button("Enroll in Course", this::enroll),
            button("View Course Content", this::viewCourse),
            button("Complete Quiz", () -> log("Learner action: Complete Quiz"))); 
        
        return p;
    }

    private void enroll() {
        Course c = askCourse();
        if (c != null && user instanceof Student) {
            c.addStudent((Student) user);
            log("Enrolled in " + c.getCourseName());
        }
    }

    private void viewCourse() {
        Course c = askCourse();
        if (c != null) {
            log(c.displayCourseDetails());
        }
    }
    
   
    private Course askCourse() {
        String id = JOptionPane.showInputDialog(this, "Course ID:");
        if (id == null) {
            return null;
        }
        Course c = platform.getCourse(id.trim());
        if (c == null){
             log("Course not found: " + id);
        }

        return c;
    }

    private JButton button(String text, Runnable action) {
        JButton b = new JButton(text);
        
        b.addActionListener(e -> action.run());

        return b;
    }

    private JPanel buildPanel(String title, JButton... buttons) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        panel.setBorder(BorderFactory.createTitledBorder(title));

        for (JButton b : buttons) {
            panel.add(b);
        }
        return panel;
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        JPanel info = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

        addComps(info,welcome,role);

        header.add(info, BorderLayout.WEST);

        header.add(soButton, BorderLayout.EAST);

        return header;
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new BorderLayout());

        footer.setBorder(BorderFactory.createTitledBorder("Status / Activity"));

        log.setEditable(false);

        footer.add(new JScrollPane(log), BorderLayout.CENTER);

        return footer;
    }
}