package com.JLearn.ui;

import com.JLearn.core.Admin;
import com.JLearn.core.Course;
import com.JLearn.core.Platform;
import com.JLearn.core.Student;
import com.JLearn.core.User;
import com.JLearn.core.Instructor;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.util.Map;


import javax.swing.*;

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
        panel.add(buildStudentView(), "STUDENT");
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
            if(platform.getCourseList().containsKey(courseID) && courseID!= null && !(courseID.isBlank()||courseID.isEmpty()))
            {
                int opt = JOptionPane.showConfirmDialog(this,"Are you sure you want to delete this course?");
                if(opt != JOptionPane.CANCEL_OPTION || opt != JOptionPane.CLOSED_OPTION)
                {
                    if(user instanceof Admin || user instanceof Instructor){
                        platform.removeCourse(courseID);
                    }
                    else{
                        log("User not allowed to delete course");
                        throw new UnsupportedOperationException("Not allowed");
                    }
                }
            }
            else if(courseID == null){
                log("Failed to delete course");
                throw new NullPointerException("Empty object");
            }
            else{
                throw new IllegalArgumentException("Course ID not found");
            }
        }
        catch(NullPointerException e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, e.getMessage());
        }      
        catch(UnsupportedOperationException e){
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
        catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }


    private void manageUsers() {
        Map<String, User> s = platform.getUserList();
        JComboBox<String> c = new JComboBox<>();        

        for (User u : s.values()) {
            String ss = u.getuserID()+" "+u.getUsername();
            c.addItem(ss);
        }

        String[] b = new String[]{new String("Delete"),new String("Cancel")};
        int choice = JOptionPane.showOptionDialog(this, c, "Manage Users", -1, 1, null,b, b[1]);

        if (choice == 0){
            String[]id = c.getSelectedItem().toString().split(" ");

            int opt = JOptionPane.showConfirmDialog(c,"Are you sure you want to delete this user?", "Confirm",JOptionPane.YES_NO_CANCEL_OPTION);
            
            if(this.platform.getUserList().containsKey(id[0]) && opt == JOptionPane.YES_OPTION && id[0] != null){
                try{
                    if(this.user instanceof Admin){
                        platform.removeUser(id[0], user);
                    }
                    else{
                        throw new UnsupportedOperationException();
                    }
                }
            
                catch(UnsupportedOperationException e){
                    JOptionPane.showMessageDialog(this, e);
                }
                log("Removed User:");
            }
            else if(id[0] ==null){
                throw new NullPointerException();
            }
            else{
                throw new IllegalArgumentException();
            }
        }
    
        else{
            log("Aborted");
        }
        

    }

    private void updateCourse(){
        Map<String,Course> c = platform.getCourseList();
        JComboBox<String> s = new JComboBox<>();
        JComboBox<String> i = new JComboBox<>();
        String d;
        for(Course ss: c.values()){
            d = ss.getCourseName()+"/"+ss.getInstructor()+"/"+ss.getLearners()+"/"+ss.getDuration()+"/"+ss.getContentType()+"/"+ss.getCourseId();
            s.addItem(ss.getCourseId()+" "+ss.getCourseName());
            i.addItem(d);   
        }
        String[] b = new String[]{new String("Details"), new String("Cancel")};
        String[] o = new String[]{new String("Delete"), new String("Edit"), new String("Cancel")};
        int choice = JOptionPane.showOptionDialog(this,s, "Update Course", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, b, b[1]);
        
        if(choice == 0){
            String[] id = s.getSelectedItem().toString().split(" ");
            int opt = JOptionPane.showOptionDialog(this, i,"Update Details",-1, 1, null,o, o[2]);
            if(opt == 0){
                try {
                    if(this.user instanceof Admin || this.user instanceof Instructor && id[0] != null && platform.getCourseList().containsKey(id[0])){
                      platform.removeCourse(id[0]);
                      log("Removed course"+id[0]);
                    }

                    else if(id[0] == null){
                        throw new NullPointerException("Empty ID");
                    }
                    else if(!platform.getCourseList().containsKey(id[0])){
                        throw new IllegalArgumentException("Course not found");
                    }
                    else if(!(this.user instanceof Admin || this.user instanceof Instructor)){
                        throw new UnsupportedOperationException("Student Not allowed");
                    }
                }
                catch (NullPointerException e) {
                    JOptionPane.showMessageDialog(this, e.getMessage());
                }
                catch(IllegalArgumentException e){
                    JOptionPane.showMessageDialog(this, e.getMessage());
                }
                catch(UnsupportedOperationException e){
                    JOptionPane.showMessageDialog(this, e.getMessage());
                }
            }

           else if(opt == 1){         
             Course course = platform.getCourseList().get(id[0]);
             boolean exists = platform.getCourseList().containsKey(id[0]);
             boolean condition = user instanceof Instructor || user instanceof Admin;
             try{
                if(exists && course != null && condition){                   
                    String[] field = editCourse();
                    course.setCourseName(field[1]);
                    course.setInstructor(field[2]);
                    course.setContentType(field[3]);
                    course.setDuration(Integer.valueOf(field[4])); 
                    log("Course:"+id[0]+" updated details");         
                   }
                else if(course == null){
                    throw new NullPointerException();
                   }
                else if(!condition){
                    throw new UnsupportedOperationException();
                }
                else{
                    throw new IllegalArgumentException();
                   }
                }
                catch(IllegalArgumentException | NullPointerException e){
                    JOptionPane.showMessageDialog(this, e.getMessage());
                }          
                catch(UnsupportedOperationException e){
                    JOptionPane.showMessageDialog(this, e.getMessage());
                }
            }

        }
    }

    private String[] editCourse(){
        Integer d = 0;
        String id = "", name = "", instID = "", content = "";
        boolean exception = false;
        String fields[] = new String[]{"Name:", "Instructor ID:", "Content Type:", "Duration:"};
        JTextField field[] = new JTextField[fields.length];

        try{
            id = JOptionPane.showInputDialog(this,"Enter new course ID:");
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
            log("Course edited:\nCourse ID: "+id+"\nName:"+name+"\nInstructorID:"+instID);
        }
        else
        {
            log("Failed to add course");
        }
        return new String[]{id,name, instID, content,String.valueOf(d)};
    }

    private JPanel buildAdminView() {
        
        return buildPanel("Admin:",
            button("Create Course", this::addCreatedCourse),
            button("Delete Course", this::deleteCourse),
            button("Manage Users",this::manageUsers));
    }

    private JPanel buildInstructorView() {
        return buildPanel("Instructor:",
            button("Add New Course", this::addCreatedCourse),
            button("Update Course", this::updateCourse),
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

        footer.setBorder(BorderFactory.createTitledBorder("Terminal"));

        log.setEditable(false);

        footer.add(new JScrollPane(log), BorderLayout.CENTER);

        return footer;
    }
}