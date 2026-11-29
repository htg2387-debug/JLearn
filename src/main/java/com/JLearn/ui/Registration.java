package com.JLearn.ui;

import java.awt.*;
import javax.swing.*;

public class Registration extends JDialog implements Customizable{
    private  GridLayout grid = new GridLayout(0, 1, 0, 8);
    private  JPanel panel = new JPanel(grid);
    JButton button = new JButton("Register");
    JTextField username = new JTextField(20);
    JPasswordField password = new JPasswordField(20);
    private  JPanel wrapper = new JPanel(new GridBagLayout());
    JTextField email = new JTextField("user@mail.com");
    JTextField name = new JTextField("John Doe");
    private  Dimension d = new Dimension(350,500);
    private  JLabel u = new JLabel("Username");
    private  JLabel p = new JLabel("Password");
    private  JLabel e = new JLabel("Email");
    private  JLabel n = new JLabel("Name");
    String text = "";
    JLabel label = new JLabel(text);



    public Registration(JFrame frame, int columns) {
        super(frame, "Register", true);
        setUpDialogBox(this, wrapper, panel, columns, d);
        addComps( panel, n, name, e, email, u, username, p,password, button);       
        this.pack();
    }

    public void setText(String text, boolean err){
         this.text = text;
          if(err){
            label.setForeground(Color.RED);
          }
          else{
            label.setForeground(Color.green);
          }
        label.setText(text);
        this.panel.add(label);
        this.revalidate();
      }
    }

