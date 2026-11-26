package com.JLearn.ui;

import java.awt.*;
import javax.swing.*;

public class RegisterDialog extends JDialog {
    protected final JPanel regPanel = new JPanel(new GridLayout(0, 1, 0, 8));
    protected final JButton regButton = new JButton("Register");
    protected final JTextField regUser = new JTextField(20);
    protected final JPasswordField regPass = new JPasswordField(20);
    protected final JPanel wrapper = new JPanel(new GridBagLayout());
    protected final JTextField email = new JTextField("user@mail.com");
    protected final JTextField name = new JTextField("John Doe");

    public RegisterDialog(JFrame frame, int columns) {
        super(frame, "Register", true);
        Utility.setUpDialogBox(this, wrapper, regPanel, columns, new Dimension(350,500));
        addComponents();
    }
    
    public void addComponents(){
        Utility.addComponents( regPanel,new JLabel("Name"), name,
                              new JLabel("Email"), email,
                              new JLabel("Username"), regUser,
                              new JLabel("Password"), regPass,regButton);
        this.pack();
    }
}
