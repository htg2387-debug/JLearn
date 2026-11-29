package com.JLearn.ui;

import com.JLearn.core.Course;
import com.JLearn.core.Platform;
import com.JLearn.core.Student;
import com.JLearn.core.User;
import java.awt.*;

import java.awt.event.MouseEvent;

import javax.swing.JOptionPane;
import javax.swing.Timer;

public class Interactive extends JuiState  implements Customizable{
    private final Platform platform;
    private final Login login = new Login(mainFrame, COLUMNS);
    private final Registration regis = new Registration(mainFrame, COLUMNS);
    private final DashBoard dashBoard = new DashBoard();
    private char[] password;
    protected boolean visible;

    public Interactive(Platform platform){
        super();
        this.platform = platform;

        addButtonListener();
        loginListener();
        registerListener();
        dashboardListener();

        dashBoard.onSignOut(this::showLoginScreen);
    }

    private void addButtonListener() 
    {
        mainButtons[Init.Button.LOGIN.ordinal()].addMouseListener((ButtonListener) this::onLoginClicked);
    }

    protected void loginListener() {
        login.button.addActionListener(e ->{
                    authenticate(login.username.getText(),
                    String.valueOf(login.password.getPassword()));
                });
    }

    protected void registerListener() {
        mainButtons[Init.Button.REGISTER.ordinal()].addMouseListener((ButtonListener) this::onRegisterClicked);
        regis.button.addActionListener(e->
        {                    
            String user = regis.username.getText();
            String pass = String.valueOf(regis.password.getPassword());
            String email = regis.email.getText();
            String name = regis.name.getText();
            boolean filled = !(user.isBlank() || pass.isBlank() || email.isBlank() || name.isBlank());
            boolean passSuccess = pass.length() >= 7;

            if(filled && passSuccess){
                    registerStudent(user,name,email,pass);
                    regis.setText("Registered Successfully", false);
                    Timer t = new Timer(2000, e2->{
                    regis.setVisible(false);});
                    t.setRepeats(false);
                    t.start();
            }
            else{   
                if(!passSuccess && filled){
                      Timer t2 = new Timer(1000, e2->{
                        regis.setText("Password must be minimum 7 characters", true);
                      });
                      t2.setRepeats(false);
                      t2.start();
                     regis.remove(regis.label);
                }
                else{
                      Timer t2 = new Timer(1000, e2->{
                       regis.setText("Field can not be empty", true);
                      });
                      t2.setRepeats(false);
                      t2.start();
                     regis.remove(regis.label);
                    regis.setVisible(true);
                }
            }
        });
    }

     protected void dashboardListener() {
        mainButtons[Init.Button.DASHBOARD.ordinal()].
        addMouseListener((ButtonListener) this::onLoginClicked);
    }
  
    protected String getUsername(){
        return login.username.getText();
    }

    private boolean authenticate(String email, String pass){
        User user = platform.authenticate(email, pass);

        if (user == null){
            JOptionPane.showMessageDialog(login, "Invalid email or password");
            return false;
        }
        login.setVisible(false);
        visible = true;
        showDashboard(user);
        
        return true;
    }

  private void onLoginClicked(MouseEvent e){
    login.setLocationRelativeTo(mainFrame);
    login.setVisible(!visible);
  }

   private void onRegisterClicked(MouseEvent e) {
    if (!visible) {
        regis.setLocationRelativeTo(mainFrame);
        regis.setVisible(true);
     }
   }

   private void registerStudent(String id, String name, String mail, String pass){
       if(platform.getUserList().containsKey(id)){
          regis.setText("UserID aleady taken", true);
       }
        if(!(platform.userByEMailID(mail) == null)){
          regis.setText("Email not available", true);
       }
       else{
         User student = new Student(id, name, mail, String.valueOf(pass));
         platform.addUser(student);
       }
   }

    public void showLoginScreen(){
        visible = false;

        mainPanel.removeAll();
        mainPanel.setLayout(new FlowLayout());

        addComps(mainPanel, getMainButtons());
        addComps(mainPanel, searchField);   
    }


    public void showDashboard(User user) 
    {
        dashBoard.setContext(platform, user);
        dashBoard.showForRole(user.getUsername(), user.showDashBoard());

        mainPanel.removeAll();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.add(dashBoard, BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }


    public void displayCourseDetails(Course course){
        JOptionPane.showMessageDialog(mainFrame, course.displayCourseDetails());
    }
}