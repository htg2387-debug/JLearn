package com.JLearn.ui;

import com.JLearn.core.Course;
import com.JLearn.core.Platform;
import com.JLearn.core.Student;
import com.JLearn.core.User;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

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
        panel.add(buildLearnerView(), "LEARNER");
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
        this.role.setText("Role:"+role);
        layout.show(panel, role);
        log("Opened " + role + " dashboard for " + username);
    }

    public void onSignOut(Runnable action) {
        soButton.addActionListener(e -> action.run());
    }

    public void log(String message) {
        log.append(message + "\n");
    }

    private JPanel buildAdminView() {
        return buildPanel("Admin Controls",
            button("Create Course", () -> log("Admin: Created Course")),
            button("Delete Course", () -> log("Admin: Deleted Course")),
            button("Manage Users", () -> log("Admin: Managed Users")));
    }

    private JPanel buildInstructorView() {
        return buildPanel("Instructor Controls",
            button("New Course", () -> log("Instructor action: New Course")),
            button("Update Course", () -> log("Instructor action: Update Course")),
            button("Upload Content", () -> log("Instructor action: Upload Content")));
    }

    private JPanel buildLearnerView() {
            JPanel p = buildPanel("Learner Controls", button("Enroll in Course", this::enroll),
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

        welcome.setFont(welcome.getFont().deriveFont(Font.BOLD, 16f));

        Customizable.addComps(info,welcome,role);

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